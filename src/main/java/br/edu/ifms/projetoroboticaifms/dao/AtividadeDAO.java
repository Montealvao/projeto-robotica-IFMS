package br.edu.ifms.projetoroboticaifms.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.sql.Types;
import java.util.ArrayList;
import java.util.List;

import br.edu.ifms.projetoroboticaifms.dao.util.Conexao;
import br.edu.ifms.projetoroboticaifms.model.Atividade;

public class AtividadeDAO {
  private Connection connection;

  private void conectar() throws SQLException {
    try {
      if (connection == null || connection.isClosed()) {
        connection = Conexao.getConnection();
      }
    } catch (Exception e) {
      throw new SQLException("Não foi possível obter uma conexão com o banco de dados", e);
    }
  }

  private void desconectar() throws SQLException {
    if (connection != null && !connection.isClosed()) {
      connection.close();
    }
  }

  private Atividade mapearAtividade(ResultSet resultSet) throws SQLException {
    Atividade atividade = new Atividade();
    atividade.setId(resultSet.getLong("id"));
    atividade.setTitulo(resultSet.getString("titulo"));
    atividade.setTipo(resultSet.getString("tipo"));
    atividade.setDescricao(resultSet.getString("descricao"));
    atividade.setDataInicio(resultSet.getDate("data_inicio"));
    atividade.setDataFim(resultSet.getDate("data_fim"));
    atividade.setSituacao(resultSet.getString("situacao"));

    long coordenadorId = resultSet.getLong("coordenador_id");
    if (!resultSet.wasNull()) {
      atividade.setCoordenadorId(coordenadorId);
    }

    return atividade;
  }

  private void inserirVinculosPeriodos(Connection conn, long atividadeId, List<Long> periodoIds)
      throws SQLException {
    if (periodoIds == null || periodoIds.isEmpty()) {
      return;
    }

    String sqlPeriodo =
        "INSERT INTO atividade_periodo (atividade_id, periodo_id) VALUES (?, ?)";

    try (PreparedStatement stmtPeriodo = conn.prepareStatement(sqlPeriodo)) {
      for (Long periodoId : periodoIds) {
        stmtPeriodo.setLong(1, atividadeId);
        stmtPeriodo.setLong(2, periodoId);
        stmtPeriodo.addBatch();
      }
      stmtPeriodo.executeBatch();
    }
  }

  public Atividade inserirAtividade(Atividade atividade, List<Long> periodoIds)
      throws SQLException {
    String sql =
        "INSERT INTO atividade (titulo, tipo, descricao, data_inicio, data_fim, situacao, coordenador_id) "
            + "VALUES (?, ?, ?, ?, ?, ?, ?)";

    conectar();

    try {
      connection.setAutoCommit(false);

      try (PreparedStatement statement =
          connection.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
        statement.setString(1, atividade.getTitulo());
        statement.setString(2, atividade.getTipo());
        statement.setString(3, atividade.getDescricao());
        statement.setDate(4, atividade.getDataInicio());
        statement.setDate(5, atividade.getDataFim());
        statement.setString(6, atividade.getSituacao());
        statement.setObject(7, atividade.getCoordenadorId(), Types.BIGINT);
        statement.executeUpdate();

        try (ResultSet generatedKeys = statement.getGeneratedKeys()) {
          if (generatedKeys.next()) {
            atividade.setId(generatedKeys.getLong(1));
          }
        }
      }

      inserirVinculosPeriodos(connection, atividade.getId(), periodoIds);

      connection.commit();
      return atividade;

    } catch (SQLException e) {
      if (connection != null) {
        try {
          connection.rollback();
        } catch (SQLException rollbackEx) {
          e.addSuppressed(rollbackEx);
        }
      }
      throw new SQLException("Erro transacional ao inserir atividade e períodos letivos", e);
    } finally {
      if (connection != null && !connection.isClosed()) {
        connection.setAutoCommit(true);
      }
      desconectar();
    }
  }

  public Atividade atualizarAtividade(Atividade atividade, List<Long> periodoIds)
      throws SQLException {
    String sqlUpdate =
        "UPDATE atividade SET titulo = ?, tipo = ?, descricao = ?, data_inicio = ?, data_fim = ?, "
            + "situacao = ?, coordenador_id = ? WHERE id = ?";
    String sqlDeletePeriodos = "DELETE FROM atividade_periodo WHERE atividade_id = ?";

    conectar();

    try {
      connection.setAutoCommit(false);

      try (PreparedStatement statement = connection.prepareStatement(sqlUpdate)) {
        statement.setString(1, atividade.getTitulo());
        statement.setString(2, atividade.getTipo());
        statement.setString(3, atividade.getDescricao());
        statement.setDate(4, atividade.getDataInicio());
        statement.setDate(5, atividade.getDataFim());
        statement.setString(6, atividade.getSituacao());
        statement.setObject(7, atividade.getCoordenadorId(), Types.BIGINT);
        statement.setLong(8, atividade.getId());
        statement.executeUpdate();
      }

      try (PreparedStatement stmtDelete = connection.prepareStatement(sqlDeletePeriodos)) {
        stmtDelete.setLong(1, atividade.getId());
        stmtDelete.executeUpdate();
      }

      inserirVinculosPeriodos(connection, atividade.getId(), periodoIds);

      connection.commit();
      return atividade;

    } catch (SQLException e) {
      if (connection != null) {
        try {
          connection.rollback();
        } catch (SQLException rollbackEx) {
          e.addSuppressed(rollbackEx);
        }
      }
      throw new SQLException(
          "Erro transacional ao atualizar atividade de ID " + atividade.getId(), e);
    } finally {
      if (connection != null && !connection.isClosed()) {
        connection.setAutoCommit(true);
      }
      desconectar();
    }
  }

  public int contarTotal(String busca, String tipo, String situacao, Long periodoId)
      throws SQLException {
    int totalAtividades = 0;
    List<Object> parametros = new ArrayList<>();

    StringBuilder sql = new StringBuilder("SELECT COUNT(*) FROM atividade a WHERE 1=1");

    if (busca != null && !busca.isBlank()) {
      sql.append(" AND a.titulo ILIKE ?");
      parametros.add("%" + busca.trim() + "%");
    }

    if (tipo != null && !tipo.isBlank()) {
      sql.append(" AND a.tipo = ?");
      parametros.add(tipo.trim());
    }

    if (situacao != null && !situacao.isBlank()) {
      sql.append(" AND a.situacao = ?");
      parametros.add(situacao.trim());
    }

    if (periodoId != null && periodoId > 0) {
      sql.append(
          " AND EXISTS (SELECT 1 FROM atividade_periodo ap WHERE ap.atividade_id = a.id AND ap.periodo_id = ?)");
      parametros.add(periodoId);
    }

    conectar();

    try (PreparedStatement statement = connection.prepareStatement(sql.toString())) {
      for (int i = 0; i < parametros.size(); i++) {
        statement.setObject(i + 1, parametros.get(i));
      }

      try (ResultSet resultSet = statement.executeQuery()) {
        if (resultSet.next()) {
          totalAtividades = resultSet.getInt(1);
        }
      }
    } finally {
      desconectar();
    }

    return totalAtividades;
  }

  public List<Atividade> filtrarPaginado(
      String busca, String tipo, String situacao, Long periodoId, int limite, int offset)
      throws SQLException {
    List<Atividade> atividades = new ArrayList<>();
    List<Object> parametros = new ArrayList<>();

    StringBuilder sql =
        new StringBuilder(
            "SELECT a.id, a.titulo, a.tipo, a.descricao, a.data_inicio, a.data_fim, a.situacao, a.coordenador_id "
                + "FROM atividade a WHERE 1=1");

    if (busca != null && !busca.isBlank()) {
      sql.append(" AND a.titulo ILIKE ?");
      parametros.add("%" + busca.trim() + "%");
    }

    if (tipo != null && !tipo.isBlank()) {
      sql.append(" AND a.tipo = ?");
      parametros.add(tipo.trim());
    }

    if (situacao != null && !situacao.isBlank()) {
      sql.append(" AND a.situacao = ?");
      parametros.add(situacao.trim());
    }

    if (periodoId != null && periodoId > 0) {
      sql.append(
          " AND EXISTS (SELECT 1 FROM atividade_periodo ap WHERE ap.atividade_id = a.id AND ap.periodo_id = ?)");
      parametros.add(periodoId);
    }

    sql.append(" ORDER BY a.data_inicio DESC, a.id DESC LIMIT ? OFFSET ?");
    parametros.add(limite);
    parametros.add(offset);

    conectar();

    try (PreparedStatement statement = connection.prepareStatement(sql.toString())) {
      for (int i = 0; i < parametros.size(); i++) {
        statement.setObject(i + 1, parametros.get(i));
      }

      try (ResultSet resultSet = statement.executeQuery()) {
        while (resultSet.next()) {
          atividades.add(mapearAtividade(resultSet));
        }
      }
    } finally {
      desconectar();
    }

    return atividades;
  }

  public List<Atividade> listarTodosAtividades() throws SQLException {
    List<Atividade> atividades = new ArrayList<>();
    String sql =
        "SELECT id, titulo, tipo, descricao, data_inicio, data_fim, situacao, coordenador_id "
            + "FROM atividade ORDER BY titulo ASC";

    conectar();

    try (PreparedStatement statement = connection.prepareStatement(sql);
        ResultSet resultSet = statement.executeQuery()) {
      while (resultSet.next()) {
        atividades.add(mapearAtividade(resultSet));
      }
    } finally {
      desconectar();
    }

    return atividades;
  }

  public Atividade buscarAtividadePorId(Long id) throws SQLException {
    Atividade atividade = null;
    String sql =
        "SELECT id, titulo, tipo, descricao, data_inicio, data_fim, situacao, coordenador_id "
            + "FROM atividade WHERE id = ?";

    conectar();

    try (PreparedStatement statement = connection.prepareStatement(sql)) {
      statement.setLong(1, id);

      try (ResultSet resultSet = statement.executeQuery()) {
        if (resultSet.next()) {
          atividade = mapearAtividade(resultSet);
        }
      }
    } finally {
      desconectar();
    }

    return atividade;
  }

  public boolean excluir(Atividade atividade) throws SQLException {
    String sql = "DELETE FROM atividade WHERE id = ?";

    conectar();

    try (PreparedStatement statement = connection.prepareStatement(sql)) {
      statement.setLong(1, atividade.getId());
      return statement.executeUpdate() > 0;
    } catch (SQLException e) {
      throw new SQLException("Erro ao apagar a atividade de ID " + atividade.getId(), e);
    } finally {
      desconectar();
    }
  }

  public int contarTotal() throws SQLException {
    int total = 0;
    String sql = "SELECT COUNT(*) FROM atividade";

    conectar();

    try (PreparedStatement statement = connection.prepareStatement(sql);
        ResultSet resultSet = statement.executeQuery()) {
      if (resultSet.next()) {
        total = resultSet.getInt(1);
      }
    } finally {
      desconectar();
    }

    return total;
  }
}
package br.edu.ifms.projetoroboticaifms.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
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
    return new Atividade(
        resultSet.getLong("id"),
        resultSet.getString("titulo"),
        resultSet.getString("tipo"),
        resultSet.getString("descricao"),
        resultSet.getDate("data_inicio"),
        resultSet.getDate("data_fim"),
        resultSet.getString("situacao"),
        resultSet.getLong("coordenador_id"));
  }

  public Atividade inserirAtividade(Atividade atividade) throws SQLException {
    String sql = "INSERT INTO atividade "
        + "(titulo, tipo, descricao, data_inicio, data_fim, situacao, coordenador_id) "
        + "VALUES (?, ?, ?, ?, ?, ?, ?)";

    PreparedStatement statement = null;

    try {
      conectar();
      statement = connection.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS);

      statement.setString(1, atividade.getTitulo());
      statement.setString(2, atividade.getTipo());
      statement.setString(3, atividade.getDescricao());
      statement.setDate(4, atividade.getDataInicio());
      statement.setDate(5, atividade.getDataFim());
      statement.setString(6, atividade.getSituacao());
      statement.setLong(7, atividade.getCoordenadorId());
      statement.executeUpdate();

      try (ResultSet generatedKeys = statement.getGeneratedKeys()) {
        if (generatedKeys.next()) {
          atividade.setId(generatedKeys.getLong(1));
        }
      }

      return atividade;

    } finally {
      if (statement != null) {
        statement.close();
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
      sql.append(" AND EXISTS (")
         .append("SELECT 1 FROM atividade_periodo ap ")
         .append("WHERE ap.atividade_id = a.id AND ap.periodo_id = ?")
         .append(")");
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

    StringBuilder sql = new StringBuilder(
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
      sql.append(" AND EXISTS (")
         .append("SELECT 1 FROM atividade_periodo ap ")
         .append("WHERE ap.atividade_id = a.id AND ap.periodo_id = ?")
         .append(")");
      parametros.add(periodoId);
    }

    sql.append(" ORDER BY a.titulo ASC, a.id ASC LIMIT ? OFFSET ?");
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

  public List<Atividade> listarTodosAtividades(int limite, int offset) throws SQLException {
    List<Atividade> atividades = new ArrayList<>();
    String sql = "SELECT id, titulo, tipo, descricao, data_inicio, data_fim, situacao, coordenador_id "
        + "FROM atividade ORDER BY titulo ASC, id ASC LIMIT ? OFFSET ?";

    conectar();

    try (PreparedStatement statement = connection.prepareStatement(sql)) {
      statement.setInt(1, limite);
      statement.setInt(2, offset);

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

  public List<Atividade> listarAtividadesPorCoordenador(long coordenadorId) throws SQLException {
    List<Atividade> atividades = new ArrayList<>();
    String sql = "SELECT id, titulo, tipo, descricao, data_inicio, data_fim, situacao, coordenador_id "
        + "FROM atividade WHERE coordenador_id = ? ORDER BY data_inicio DESC, titulo ASC";

    conectar();

    try (PreparedStatement statement = connection.prepareStatement(sql)) {
      statement.setLong(1, coordenadorId);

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

  public Atividade buscarAtividadePorId(Long id) throws SQLException {
    Atividade atividade = null;
    String sql = "SELECT id, titulo, tipo, descricao, data_inicio, data_fim, situacao, coordenador_id "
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

  public Atividade atualizarAtividade(Atividade atividade) throws SQLException {
    String sql = "UPDATE atividade SET titulo = ?, tipo = ?, descricao = ?, "
        + "data_inicio = ?, data_fim = ?, situacao = ?, coordenador_id = ? WHERE id = ?";

    try {
      conectar();
      try (PreparedStatement statement = connection.prepareStatement(sql)) {
        statement.setString(1, atividade.getTitulo());
        statement.setString(2, atividade.getTipo());
        statement.setString(3, atividade.getDescricao());
        statement.setDate(4, atividade.getDataInicio());
        statement.setDate(5, atividade.getDataFim());
        statement.setString(6, atividade.getSituacao());
        statement.setLong(7, atividade.getCoordenadorId());
        statement.setLong(8, atividade.getId());

        statement.executeUpdate();
      }
      return atividade;
    } catch (SQLException e) {
      throw new SQLException("Erro ao atualizar a atividade de ID " + atividade.getId(), e);
    } finally {
      desconectar();
    }
  }

  public int contarTotal() throws SQLException {
    int totalAtividades = 0;
    String sql = "SELECT COUNT(*) FROM atividade";

    conectar();

    try (PreparedStatement statement = connection.prepareStatement(sql)) {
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
}
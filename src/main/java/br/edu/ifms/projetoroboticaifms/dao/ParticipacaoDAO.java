package br.edu.ifms.projetoroboticaifms.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import br.edu.ifms.projetoroboticaifms.dao.util.Conexao;
import br.edu.ifms.projetoroboticaifms.model.Participacao;

public class ParticipacaoDAO {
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

  private Participacao mapearParticipacao(ResultSet resultSet) throws SQLException {
    Participacao participacao = new Participacao();
    participacao.setEstudanteId(resultSet.getLong("estudante_id"));
    participacao.setAtividadeId(resultSet.getLong("atividade_id"));
    participacao.setFuncao(resultSet.getString("funcao"));
    participacao.setDescricaoContribuicao(resultSet.getString("descricao_contribuicao"));
    participacao.setEstudanteNome(resultSet.getString("estudante_nome"));
    participacao.setEstudanteFoto(resultSet.getString("estudante_foto"));
    participacao.setAtividadeTitulo(resultSet.getString("atividade_titulo"));
    participacao.setAtividadeTipo(resultSet.getString("atividade_tipo"));
    return participacao;
  }

  public Participacao inserir(Participacao participacao) throws SQLException {
    String sql =
        "INSERT INTO participacao (estudante_id, atividade_id, funcao, descricao_contribuicao) "
            + "VALUES (?, ?, ?, ?)";

    conectar();

    try (PreparedStatement statement = connection.prepareStatement(sql)) {
      statement.setLong(1, participacao.getEstudanteId());
      statement.setLong(2, participacao.getAtividadeId());
      statement.setString(3, participacao.getFuncao());
      statement.setString(4, participacao.getDescricaoContribuicao());
      statement.executeUpdate();
      return participacao;
    } finally {
      desconectar();
    }
  }

  public Participacao atualizar(Participacao participacao) throws SQLException {
    String sql =
        "UPDATE participacao SET funcao = ?, descricao_contribuicao = ? "
            + "WHERE estudante_id = ? AND atividade_id = ?";

    conectar();

    try (PreparedStatement statement = connection.prepareStatement(sql)) {
      statement.setString(1, participacao.getFuncao());
      statement.setString(2, participacao.getDescricaoContribuicao());
      statement.setLong(3, participacao.getEstudanteId());
      statement.setLong(4, participacao.getAtividadeId());
      statement.executeUpdate();
      return participacao;
    } catch (SQLException e) {
      throw new SQLException(
          "Erro ao atualizar participação (estudante_id="
              + participacao.getEstudanteId()
              + ", atividade_id="
              + participacao.getAtividadeId()
              + ")",
          e);
    } finally {
      desconectar();
    }
  }

  public boolean excluir(long estudanteId, long atividadeId) throws SQLException {
    String sql = "DELETE FROM participacao WHERE estudante_id = ? AND atividade_id = ?";

    conectar();

    try (PreparedStatement statement = connection.prepareStatement(sql)) {
      statement.setLong(1, estudanteId);
      statement.setLong(2, atividadeId);
      return statement.executeUpdate() > 0;
    } catch (SQLException e) {
      throw new SQLException(
          "Erro ao excluir participação (estudante_id="
              + estudanteId
              + ", atividade_id="
              + atividadeId
              + ")",
          e);
    } finally {
      desconectar();
    }
  }

  public boolean excluir(Participacao participacao) throws SQLException {
    return excluir(participacao.getEstudanteId(), participacao.getAtividadeId());
  }

  public Participacao buscarPorIds(long estudanteId, long atividadeId) throws SQLException {
    Participacao participacao = null;
    String sql =
        "SELECT p.estudante_id, p.atividade_id, p.funcao, p.descricao_contribuicao, "
            + "e.nome AS estudante_nome, e.foto AS estudante_foto, "
            + "a.titulo AS atividade_titulo, a.tipo AS atividade_tipo "
            + "FROM participacao p "
            + "INNER JOIN estudante e ON e.id = p.estudante_id "
            + "INNER JOIN atividade a ON a.id = p.atividade_id "
            + "WHERE p.estudante_id = ? AND p.atividade_id = ?";

    conectar();

    try (PreparedStatement statement = connection.prepareStatement(sql)) {
      statement.setLong(1, estudanteId);
      statement.setLong(2, atividadeId);

      try (ResultSet resultSet = statement.executeQuery()) {
        if (resultSet.next()) {
        	participacao = mapearParticipacao(resultSet);        }
      }
    } finally {
      desconectar();
    }

    return participacao;
  }

  public boolean existeParticipacao(long estudanteId, long atividadeId) throws SQLException {
    String sql =
        "SELECT COUNT(*) FROM participacao WHERE estudante_id = ? AND atividade_id = ?";

    conectar();

    try (PreparedStatement statement = connection.prepareStatement(sql)) {
      statement.setLong(1, estudanteId);
      statement.setLong(2, atividadeId);

      try (ResultSet resultSet = statement.executeQuery()) {
        if (resultSet.next()) {
          return resultSet.getInt(1) > 0;
        }
      }
    } finally {
      desconectar();
    }

    return false;
  }

  public int contarTotal(String busca, Long periodoId) throws SQLException {
    int total = 0;
    List<Object> parametros = new ArrayList<>();

    StringBuilder sql =
        new StringBuilder(
            "SELECT COUNT(*) FROM participacao p "
                + "INNER JOIN estudante e ON e.id = p.estudante_id "
                + "INNER JOIN atividade a ON a.id = p.atividade_id "
                + "WHERE 1=1");

    if (busca != null && !busca.isBlank()) {
      sql.append(" AND (e.nome ILIKE ? OR a.titulo ILIKE ? OR p.funcao ILIKE ?)");
      String termo = "%" + busca.trim() + "%";
      parametros.add(termo);
      parametros.add(termo);
      parametros.add(termo);
    }

    if (periodoId != null && periodoId > 0) {
      sql.append(
          " AND EXISTS (SELECT 1 FROM atividade_periodo ap "
              + "WHERE ap.atividade_id = p.atividade_id AND ap.periodo_id = ?)");
      parametros.add(periodoId);
    }

    conectar();

    try (PreparedStatement statement = connection.prepareStatement(sql.toString())) {
      for (int i = 0; i < parametros.size(); i++) {
        statement.setObject(i + 1, parametros.get(i));
      }

      try (ResultSet resultSet = statement.executeQuery()) {
        if (resultSet.next()) {
          total = resultSet.getInt(1);
        }
      }
    } finally {
      desconectar();
    }

    return total;
  }

  public List<Participacao> filtrarPaginado(
      String busca, Long periodoId, int limite, int offset) throws SQLException {
    List<Participacao> participacoes = new ArrayList<>();
    List<Object> parametros = new ArrayList<>();

    StringBuilder sql =
        new StringBuilder(
            "SELECT p.estudante_id, p.atividade_id, p.funcao, p.descricao_contribuicao, "
                + "e.nome AS estudante_nome, e.foto AS estudante_foto, "
                + "a.titulo AS atividade_titulo, a.tipo AS atividade_tipo "
                + "FROM participacao p "
                + "INNER JOIN estudante e ON e.id = p.estudante_id "
                + "INNER JOIN atividade a ON a.id = p.atividade_id "
                + "WHERE 1=1");

    if (busca != null && !busca.isBlank()) {
      sql.append(" AND (e.nome ILIKE ? OR a.titulo ILIKE ? OR p.funcao ILIKE ?)");
      String termo = "%" + busca.trim() + "%";
      parametros.add(termo);
      parametros.add(termo);
      parametros.add(termo);
    }

    if (periodoId != null && periodoId > 0) {
      sql.append(
          " AND EXISTS (SELECT 1 FROM atividade_periodo ap "
              + "WHERE ap.atividade_id = p.atividade_id AND ap.periodo_id = ?)");
      parametros.add(periodoId);
    }

    sql.append(" ORDER BY a.data_inicio DESC, e.nome ASC LIMIT ? OFFSET ?");
    parametros.add(limite);
    parametros.add(offset);

    conectar();

    try (PreparedStatement statement = connection.prepareStatement(sql.toString())) {
      for (int i = 0; i < parametros.size(); i++) {
        statement.setObject(i + 1, parametros.get(i));
      }

      try (ResultSet resultSet = statement.executeQuery()) {
        while (resultSet.next()) {
          participacoes.add(mapearParticipacao(resultSet));
        }
      }
    } finally {
      desconectar();
    }

    return participacoes;
  }

  public List<Participacao> listarPorAtividade(long atividadeId) throws SQLException {
    List<Participacao> participacoes = new ArrayList<>();
    String sql =
        "SELECT p.estudante_id, p.atividade_id, p.funcao, p.descricao_contribuicao, "
            + "e.nome AS estudante_nome, e.foto AS estudante_foto, "
            + "a.titulo AS atividade_titulo, a.tipo AS atividade_tipo "
            + "FROM participacao p "
            + "INNER JOIN estudante e ON e.id = p.estudante_id "
            + "INNER JOIN atividade a ON a.id = p.atividade_id "
            + "WHERE p.atividade_id = ? "
            + "ORDER BY e.nome ASC";

    conectar();

    try (PreparedStatement statement = connection.prepareStatement(sql)) {
      statement.setLong(1, atividadeId);

      try (ResultSet resultSet = statement.executeQuery()) {
        while (resultSet.next()) {
          participacoes.add(mapearParticipacao(resultSet));
        }
      }
    } finally {
      desconectar();
    }

    return participacoes;
  }

  public List<Participacao> listarPorEstudante(long estudanteId) throws SQLException {
    List<Participacao> participacoes = new ArrayList<>();
    String sql =
        "SELECT p.estudante_id, p.atividade_id, p.funcao, p.descricao_contribuicao, "
            + "e.nome AS estudante_nome, e.foto AS estudante_foto, "
            + "a.titulo AS atividade_titulo, a.tipo AS atividade_tipo, "
            + "STRING_AGG(pl.ano || '/' || pl.semestre, ' · ' ORDER BY pl.ano ASC, pl.semestre ASC) AS periodos_descricao "
            + "FROM participacao p "
            + "INNER JOIN estudante e ON e.id = p.estudante_id "
            + "INNER JOIN atividade a ON a.id = p.atividade_id "
            + "LEFT JOIN atividade_periodo ap ON ap.atividade_id = a.id "
            + "LEFT JOIN periodo_letivo pl ON pl.id = ap.periodo_id "
            + "WHERE p.estudante_id = ? "
            + "GROUP BY p.estudante_id, p.atividade_id, p.funcao, p.descricao_contribuicao, "
            + "e.nome, e.foto, a.titulo, a.tipo, a.data_inicio "
            + "ORDER BY a.data_inicio DESC, a.titulo ASC";

    conectar();

    try (PreparedStatement statement = connection.prepareStatement(sql)) {
      statement.setLong(1, estudanteId);

      try (ResultSet resultSet = statement.executeQuery()) {
        while (resultSet.next()) {
          Participacao participacao = mapearParticipacao(resultSet);
          participacao.setPeriodosDescricao(resultSet.getString("periodos_descricao"));
          participacoes.add(participacao);
        }
      }
    } finally {
      desconectar();
    }

    return participacoes;
  }

  public int contarPorEstudante(long estudanteId) throws SQLException {
    int total = 0;
    String sql = "SELECT COUNT(*) FROM participacao WHERE estudante_id = ?";

    conectar();

    try (PreparedStatement statement = connection.prepareStatement(sql)) {
      statement.setLong(1, estudanteId);

      try (ResultSet resultSet = statement.executeQuery()) {
        if (resultSet.next()) {
          total = resultSet.getInt(1);
        }
      }
    } finally {
      desconectar();
    }

    return total;
  }
}
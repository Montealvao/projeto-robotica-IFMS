package br.edu.ifms.projetoroboticaifms.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

import br.edu.ifms.projetoroboticaifms.dao.util.Conexao;
import br.edu.ifms.projetoroboticaifms.model.PeriodoLetivo;

public class PeriodoLetivoDAO {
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

  private PeriodoLetivo mapearPeriodo(ResultSet resultSet) throws SQLException {
    PeriodoLetivo periodo = new PeriodoLetivo();
    periodo.setId(resultSet.getLong("id"));
    periodo.setAno(resultSet.getShort("ano"));
    periodo.setSemestre(resultSet.getShort("semestre"));
    return periodo;
  }

  public PeriodoLetivo inserir(PeriodoLetivo periodo) throws SQLException {
    String sql = "INSERT INTO periodo_letivo (ano, semestre) VALUES (?, ?)";

    PreparedStatement statement = null;

    try {
      conectar();
      statement = connection.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS);
      statement.setShort(1, periodo.getAno());
      statement.setShort(2, periodo.getSemestre());
      statement.executeUpdate();

      try (ResultSet generatedKeys = statement.getGeneratedKeys()) {
        if (generatedKeys.next()) {
          periodo.setId(generatedKeys.getLong(1));
        }
      }

      return periodo;
    } finally {
      if (statement != null) {
        statement.close();
      }
      desconectar();
    }
  }

  public PeriodoLetivo atualizar(PeriodoLetivo periodo) throws SQLException {
    String sql = "UPDATE periodo_letivo SET ano = ?, semestre = ? WHERE id = ?";

    try {
      conectar();
      try (PreparedStatement statement = connection.prepareStatement(sql)) {
        statement.setShort(1, periodo.getAno());
        statement.setShort(2, periodo.getSemestre());
        statement.setLong(3, periodo.getId());
        statement.executeUpdate();
      }
      return periodo;
    } catch (SQLException e) {
      throw new SQLException("Erro ao atualizar o período letivo de ID " + periodo.getId(), e);
    } finally {
      desconectar();
    }
  }

  public boolean excluir(PeriodoLetivo periodo) throws SQLException {
    String sql = "DELETE FROM periodo_letivo WHERE id = ?";

    conectar();

    try (PreparedStatement statement = connection.prepareStatement(sql)) {
      statement.setLong(1, periodo.getId());
      return statement.executeUpdate() > 0;
    } catch (SQLException e) {
      throw new SQLException("Erro ao apagar o período letivo de ID " + periodo.getId(), e);
    } finally {
      desconectar();
    }
  }

  public PeriodoLetivo buscarPorId(Long id) throws SQLException {
    PeriodoLetivo periodo = null;
    String sql = "SELECT id, ano, semestre FROM periodo_letivo WHERE id = ?";

    conectar();

    try (PreparedStatement statement = connection.prepareStatement(sql)) {
      statement.setLong(1, id);

      try (ResultSet resultSet = statement.executeQuery()) {
        if (resultSet.next()) {
          periodo = mapearPeriodo(resultSet);
        }
      }
    } finally {
      desconectar();
    }

    return periodo;
  }

  public List<PeriodoLetivo> listarTodos() throws SQLException {
    List<PeriodoLetivo> periodos = new ArrayList<>();
    String sql = "SELECT id, ano, semestre FROM periodo_letivo ORDER BY ano DESC, semestre DESC";

    conectar();

    try (PreparedStatement statement = connection.prepareStatement(sql);
        ResultSet resultSet = statement.executeQuery()) {
      while (resultSet.next()) {
        periodos.add(mapearPeriodo(resultSet));
      }
    } finally {
      desconectar();
    }

    return periodos;
  }

  public int contarTotal(String busca) throws SQLException {
    int total = 0;
    List<Object> parametros = new ArrayList<>();

    StringBuilder sql = new StringBuilder("SELECT COUNT(*) FROM periodo_letivo WHERE 1=1");

    if (busca != null && !busca.isBlank()) {
      sql.append(" AND (CAST(ano AS TEXT) || '/' || CAST(semestre AS TEXT)) ILIKE ?");
      parametros.add("%" + busca.trim() + "%");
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

  public List<PeriodoLetivo> filtrarPaginado(String busca, int limite, int offset)
      throws SQLException {
    List<PeriodoLetivo> periodos = new ArrayList<>();
    List<Object> parametros = new ArrayList<>();

    StringBuilder sql =
        new StringBuilder("SELECT id, ano, semestre FROM periodo_letivo WHERE 1=1");

    if (busca != null && !busca.isBlank()) {
      sql.append(" AND (CAST(ano AS TEXT) || '/' || CAST(semestre AS TEXT)) ILIKE ?");
      parametros.add("%" + busca.trim() + "%");
    }

    sql.append(" ORDER BY ano DESC, semestre DESC LIMIT ? OFFSET ?");
    parametros.add(limite);
    parametros.add(offset);

    conectar();

    try (PreparedStatement statement = connection.prepareStatement(sql.toString())) {
      for (int i = 0; i < parametros.size(); i++) {
        statement.setObject(i + 1, parametros.get(i));
      }

      try (ResultSet resultSet = statement.executeQuery()) {
        while (resultSet.next()) {
          periodos.add(mapearPeriodo(resultSet));
        }
      }
    } finally {
      desconectar();
    }

    return periodos;
  }

  public boolean existeAnoSemestre(short ano, short semestre, Long idIgnorado)
      throws SQLException {
    StringBuilder sql =
        new StringBuilder(
            "SELECT COUNT(*) FROM periodo_letivo WHERE ano = ? AND semestre = ?");

    if (idIgnorado != null && idIgnorado > 0) {
      sql.append(" AND id <> ?");
    }

    conectar();

    try (PreparedStatement statement = connection.prepareStatement(sql.toString())) {
      statement.setShort(1, ano);
      statement.setShort(2, semestre);
      if (idIgnorado != null && idIgnorado > 0) {
        statement.setLong(3, idIgnorado);
      }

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

  public List<PeriodoLetivo> listarPorAtividade(long atividadeId) throws SQLException {
    List<PeriodoLetivo> periodos = new ArrayList<>();
    String sql =
        "SELECT p.id, p.ano, p.semestre "
            + "FROM periodo_letivo p "
            + "INNER JOIN atividade_periodo ap ON ap.periodo_id = p.id "
            + "WHERE ap.atividade_id = ? "
            + "ORDER BY p.ano ASC, p.semestre ASC";

    conectar();

    try (PreparedStatement statement = connection.prepareStatement(sql)) {
      statement.setLong(1, atividadeId);

      try (ResultSet resultSet = statement.executeQuery()) {
        while (resultSet.next()) {
          periodos.add(mapearPeriodo(resultSet));
        }
      }
    } finally {
      desconectar();
    }

    return periodos;
  }

  public List<Long> listarIdsPorAtividade(long atividadeId) throws SQLException {
    List<Long> ids = new ArrayList<>();
    String sql = "SELECT periodo_id FROM atividade_periodo WHERE atividade_id = ?";

    conectar();

    try (PreparedStatement statement = connection.prepareStatement(sql)) {
      statement.setLong(1, atividadeId);

      try (ResultSet resultSet = statement.executeQuery()) {
        while (resultSet.next()) {
          ids.add(resultSet.getLong("periodo_id"));
        }
      }
    } finally {
      desconectar();
    }

    return ids;
  }
}
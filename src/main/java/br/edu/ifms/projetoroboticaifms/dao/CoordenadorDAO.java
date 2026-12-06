package br.edu.ifms.projetoroboticaifms.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

import br.edu.ifms.projetoroboticaifms.dao.util.Conexao;
import br.edu.ifms.projetoroboticaifms.model.Coordenador;

public class CoordenadorDAO {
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

  public Coordenador inserirCoordenador(Coordenador coordenador) throws SQLException {
    String sql = "INSERT INTO coordenador " + "(nome, minibio, foto) " + "VALUES (?, ?, ?)";

    PreparedStatement statement = null;

    try {
      conectar();
      statement = connection.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS);

      statement.setString(1, coordenador.getNome());
      statement.setString(2, coordenador.getMinibio());
      statement.setString(3, coordenador.getFoto());
      statement.executeUpdate();

      try (ResultSet generatedKeys = statement.getGeneratedKeys()) {

        if (generatedKeys.next()) {
          coordenador.setId(generatedKeys.getLong(1));
        }
      }

      return coordenador;

    } finally {

      if (statement != null) {
        statement.close();
      }

      desconectar();
    }
  }
  
  public int contarTotal(String busca, Long periodoId) throws SQLException {
	    int totalCoordenadores = 0;
	    List<Object> parametros = new ArrayList<>();

	    StringBuilder sql = new StringBuilder("SELECT COUNT(*) FROM coordenador e WHERE 1=1");

	    if (busca != null && !busca.isBlank()) {
	        sql.append(" AND e.nome ILIKE ?");
	        parametros.add("%" + busca.trim() + "%");
	    }

	    if (periodoId != null && periodoId > 0) {
	        sql.append(" AND EXISTS (")
	           .append("SELECT 1 FROM participacao p ")
	           .append("INNER JOIN atividade_periodo ap ON ap.atividade_id = p.atividade_id ")
	           .append("WHERE p.coordenador_id = e.id AND ap.periodo_id = ?")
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
	                totalCoordenadores = resultSet.getInt(1);
	            }
	        }
	    } finally {
	        desconectar();
	    }

	    return totalCoordenadores;
	}

  public List<Coordenador> filtrarPaginado(String busca, Long periodoId, int limite, int offset)
	        throws SQLException {
	    List<Coordenador> coordenadores = new ArrayList<>();
	    List<Object> parametros = new ArrayList<>();

	    StringBuilder sql = new StringBuilder(
	        "SELECT e.id, e.nome, e.minibio, e.foto, "
	            + "(SELECT COUNT(*) FROM atividade a WHERE a.coordenador_id = e.id) AS total_atividades "
	            + "FROM coordenador e WHERE 1=1");

	    if (busca != null && !busca.isBlank()) {
	        sql.append(" AND e.nome ILIKE ?");
	        parametros.add("%" + busca.trim() + "%");
	    }

	    if (periodoId != null && periodoId > 0) {
	        sql.append(" AND EXISTS (")
	           .append("SELECT 1 FROM atividade a ")
	           .append("INNER JOIN atividade_periodo ap ON ap.atividade_id = a.id ")
	           .append("WHERE a.coordenador_id = e.id AND ap.periodo_id = ?")
	           .append(")");
	        parametros.add(periodoId);
	    }

	    sql.append(" ORDER BY e.nome ASC, e.id ASC LIMIT ? OFFSET ?");
	    parametros.add(limite);
	    parametros.add(offset);

	    conectar();

	    try (PreparedStatement statement = connection.prepareStatement(sql.toString())) {
	        for (int i = 0; i < parametros.size(); i++) {
	            statement.setObject(i + 1, parametros.get(i));
	        }

	        try (ResultSet resultSet = statement.executeQuery()) {
	            while (resultSet.next()) {
	                Coordenador coordenador = new Coordenador();
	                coordenador.setId(resultSet.getLong("id"));
	                coordenador.setNome(resultSet.getString("nome"));
	                coordenador.setMinibio(resultSet.getString("minibio"));
	                coordenador.setFoto(resultSet.getString("foto"));
	                coordenador.setTotalAtividades(resultSet.getInt("total_atividades"));

	                coordenadores.add(coordenador);
	            }
	        }
	    } finally {
	        desconectar();
	    }

	    return coordenadores;
	}
  
  public List<Coordenador> listarTodosCoordenadores(int limite, int offset) throws SQLException {
	    List<Coordenador> coordenadores = new ArrayList<>();
	    String sql = "SELECT id, nome, minibio, foto FROM coordenador ORDER BY nome ASC, id ASC LIMIT ? OFFSET ?";

	    conectar();

	    try (PreparedStatement statement = connection.prepareStatement(sql)) {
	        statement.setInt(1, limite);
	        statement.setInt(2, offset);

	        try (ResultSet resultSet = statement.executeQuery()) {
	            while (resultSet.next()) {
	                Coordenador coordenador = new Coordenador();
	                coordenador.setId(resultSet.getLong("id"));
	                coordenador.setNome(resultSet.getString("nome"));
	                coordenador.setMinibio(resultSet.getString("minibio"));
	                coordenador.setFoto(resultSet.getString("foto"));

	                coordenadores.add(coordenador);
	            }
	        }
	    } finally {
	        desconectar();
	    }

	    return coordenadores;
	}

  public boolean excluir(Coordenador coordenador) throws SQLException {

    String sql = "DELETE FROM coordenador WHERE id = ?";

    conectar();

    try (PreparedStatement statement = connection.prepareStatement(sql)) {
      statement.setLong(1, coordenador.getId());

      return statement.executeUpdate() > 0;

    } catch (SQLException e) {
      throw new SQLException("Erro ao apagar o coordenador de ID " + coordenador.getId(), e);

    } finally {
      desconectar();
    }
  }

  public Coordenador buscarCoordenadorPorId(Long id) throws SQLException {
    Coordenador coordenador = null;
    String sql = "SELECT id, nome, minibio, foto FROM coordenador WHERE id = ?";

    conectar();

    try (PreparedStatement statement = connection.prepareStatement(sql)) {
      statement.setLong(1, id);

      try (ResultSet resultSet = statement.executeQuery()) {
        if (resultSet.next()) {
          coordenador = new Coordenador();
          coordenador.setId(resultSet.getLong("id"));
          coordenador.setNome(resultSet.getString("nome"));
          coordenador.setMinibio(resultSet.getString("minibio"));
          coordenador.setFoto(resultSet.getString("foto"));
        }
      }
    }finally {desconectar();}
  
    return coordenador;
  }

  public Coordenador atualizarCoordenador(Coordenador coordenador) throws SQLException {
    String sql = "UPDATE coordenador SET nome = ?, minibio = ?, foto = ? WHERE id = ?";

    try {
      conectar();
      try (PreparedStatement statement = connection.prepareStatement(sql)) {
        statement.setString(1, coordenador.getNome());
        statement.setString(2, coordenador.getMinibio());
        statement.setString(3, coordenador.getFoto());
        statement.setLong(4, coordenador.getId());

        statement.executeUpdate();
      }
      return coordenador;
    } catch (SQLException e) {
      throw new SQLException("Erro ao atualizar o coordenador de ID " + coordenador.getId(), e);
    } finally {
      desconectar();
    }
  }
  
  public int contarTotal() throws SQLException {
	    int totalCoordenadores = 0;
	    String sql = "SELECT COUNT(*) FROM coordenador";

	    conectar();

	    try (PreparedStatement statement = connection.prepareStatement(sql)) {
	        try (ResultSet resultSet = statement.executeQuery()) {
	            if (resultSet.next()) {
	                totalCoordenadores = resultSet.getInt(1);
	            }
	        }
	    } finally {
	        desconectar();
	    }

	    return totalCoordenadores;
	}
}

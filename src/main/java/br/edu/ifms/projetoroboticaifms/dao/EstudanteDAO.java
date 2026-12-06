package br.edu.ifms.projetoroboticaifms.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

import br.edu.ifms.projetoroboticaifms.dao.util.Conexao;
import br.edu.ifms.projetoroboticaifms.model.Estudante;

public class EstudanteDAO {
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

  public Estudante inserirEstudante(Estudante estudante) throws SQLException {
    String sql = "INSERT INTO estudante " + "(nome, minibio, foto) " + "VALUES (?, ?, ?)";

    PreparedStatement statement = null;

    try {
      conectar();
      statement = connection.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS);

      statement.setString(1, estudante.getNome());
      statement.setString(2, estudante.getMinibio());
      statement.setString(3, estudante.getFoto());
      statement.executeUpdate();

      try (ResultSet generatedKeys = statement.getGeneratedKeys()) {

        if (generatedKeys.next()) {
          estudante.setId(generatedKeys.getLong(1));
        }
      }

      return estudante;

    } finally {

      if (statement != null) {
        statement.close();
      }

      desconectar();
    }
  }
  
  public int contarTotal(String busca, Long periodoId) throws SQLException {
	    int totalEstudantes = 0;
	    List<Object> parametros = new ArrayList<>();

	    StringBuilder sql = new StringBuilder("SELECT COUNT(*) FROM estudante e WHERE 1=1");

	    if (busca != null && !busca.isBlank()) {
	        sql.append(" AND e.nome ILIKE ?");
	        parametros.add("%" + busca.trim() + "%");
	    }

	    if (periodoId != null && periodoId > 0) {
	        sql.append(" AND EXISTS (")
	           .append("SELECT 1 FROM participacao p ")
	           .append("INNER JOIN atividade_periodo ap ON ap.atividade_id = p.atividade_id ")
	           .append("WHERE p.estudante_id = e.id AND ap.periodo_id = ?")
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
	                totalEstudantes = resultSet.getInt(1);
	            }
	        }
	    } finally {
	        desconectar();
	    }

	    return totalEstudantes;
	}

  public List<Estudante> filtrarPaginado(String busca, Long periodoId, int limite, int offset)
	        throws SQLException {
	    List<Estudante> estudantes = new ArrayList<>();
	    List<Object> parametros = new ArrayList<>();

	    StringBuilder sql = new StringBuilder(
	        "SELECT e.id, e.nome, e.minibio, e.foto, "
	            + "(SELECT COUNT(*) FROM participacao p WHERE p.estudante_id = e.id) AS total_participacoes "
	            + "FROM estudante e WHERE 1=1");

	    if (busca != null && !busca.isBlank()) {
	        sql.append(" AND e.nome ILIKE ?");
	        parametros.add("%" + busca.trim() + "%");
	    }

	    if (periodoId != null && periodoId > 0) {
	        sql.append(" AND EXISTS (")
	           .append("SELECT 1 FROM participacao p ")
	           .append("INNER JOIN atividade_periodo ap ON ap.atividade_id = p.atividade_id ")
	           .append("WHERE p.estudante_id = e.id AND ap.periodo_id = ?")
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
	                Estudante estudante = new Estudante();
	                estudante.setId(resultSet.getLong("id"));
	                estudante.setNome(resultSet.getString("nome"));
	                estudante.setMinibio(resultSet.getString("minibio"));
	                estudante.setFoto(resultSet.getString("foto"));
	                estudante.setTotalParticipacoes(resultSet.getInt("total_participacoes"));

	                estudantes.add(estudante);
	            }
	        }
	    } finally {
	        desconectar();
	    }

	    return estudantes;
	}
  
  public List<Estudante> listarTodosEstudantes(int limite, int offset) throws SQLException {
	    List<Estudante> estudantes = new ArrayList<>();
	    String sql = "SELECT id, nome, minibio, foto FROM estudante ORDER BY nome ASC, id ASC LIMIT ? OFFSET ?";

	    conectar();

	    try (PreparedStatement statement = connection.prepareStatement(sql)) {
	        statement.setInt(1, limite);
	        statement.setInt(2, offset);

	        try (ResultSet resultSet = statement.executeQuery()) {
	            while (resultSet.next()) {
	                Estudante estudante = new Estudante();
	                estudante.setId(resultSet.getLong("id"));
	                estudante.setNome(resultSet.getString("nome"));
	                estudante.setMinibio(resultSet.getString("minibio"));
	                estudante.setFoto(resultSet.getString("foto"));

	                estudantes.add(estudante);
	            }
	        }
	    } finally {
	        desconectar();
	    }

	    return estudantes;
	}

  public boolean excluir(Estudante estudante) throws SQLException {

    String sql = "DELETE FROM estudante WHERE id = ?";

    conectar();

    try (PreparedStatement statement = connection.prepareStatement(sql)) {
      statement.setLong(1, estudante.getId());

      return statement.executeUpdate() > 0;

    } catch (SQLException e) {
      throw new SQLException("Erro ao apagar o estudante de ID " + estudante.getId(), e);

    } finally {
      desconectar();
    }
  }

  public Estudante buscarEstudantePorId(Long id) throws SQLException {
    Estudante estudante = null;
    String sql = "SELECT id, nome, minibio, foto FROM estudante WHERE id = ?";

    conectar();

    try (PreparedStatement statement = connection.prepareStatement(sql)) {
      statement.setLong(1, id);

      try (ResultSet resultSet = statement.executeQuery()) {
        if (resultSet.next()) {
          estudante = new Estudante();
          estudante.setId(resultSet.getLong("id"));
          estudante.setNome(resultSet.getString("nome"));
          estudante.setMinibio(resultSet.getString("minibio"));
          estudante.setFoto(resultSet.getString("foto"));
        }
      }
    }finally {desconectar();}
  
    return estudante;
  }

  public Estudante atualizarEstudante(Estudante estudante) throws SQLException {
    String sql = "UPDATE estudante SET nome = ?, minibio = ?, foto = ? WHERE id = ?";

    try {
      conectar();
      try (PreparedStatement statement = connection.prepareStatement(sql)) {
        statement.setString(1, estudante.getNome());
        statement.setString(2, estudante.getMinibio());
        statement.setString(3, estudante.getFoto());
        statement.setLong(4, estudante.getId());

        statement.executeUpdate();
      }
      return estudante;
    } catch (SQLException e) {
      throw new SQLException("Erro ao atualizar o estudante de ID " + estudante.getId(), e);
    } finally {
      desconectar();
    }
  }
  
  public int contarTotal() throws SQLException {
	    int totalEstudantes = 0;
	    String sql = "SELECT COUNT(*) FROM estudante";

	    conectar();

	    try (PreparedStatement statement = connection.prepareStatement(sql)) {
	        try (ResultSet resultSet = statement.executeQuery()) {
	            if (resultSet.next()) {
	                totalEstudantes = resultSet.getInt(1);
	            }
	        }
	    } finally {
	        desconectar();
	    }

	    return totalEstudantes;
	}
}

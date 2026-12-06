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
import br.edu.ifms.projetoroboticaifms.model.Conquista;

public class ConquistaDAO {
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

	public Conquista buscarMaisRecente() throws SQLException {
	    String sql =
	        "SELECT id, titulo, descricao, data, atividade_id "
	            + "FROM conquista "
	            + "ORDER BY data DESC NULLS LAST, id DESC "
	            + "LIMIT 1";

	    conectar();

	    try (PreparedStatement statement = connection.prepareStatement(sql);
	        ResultSet resultSet = statement.executeQuery()) {
	      if (resultSet.next()) {
	        Conquista conquista = new Conquista();
	        conquista.setId(resultSet.getLong("id"));
	        conquista.setTitulo(resultSet.getString("titulo"));
	        conquista.setDescricao(resultSet.getString("descricao"));
	        conquista.setData(resultSet.getDate("data"));
	        conquista.setAtividadeId(resultSet.getLong("atividade_id"));
	        return conquista;
	      }
	    } finally {
	      desconectar();
	    }

	    return null;
	  }

	private Conquista mapearConquista(ResultSet resultSet) throws SQLException {
		Conquista conquista = new Conquista();
		conquista.setId(resultSet.getLong("id"));
		conquista.setTitulo(resultSet.getString("titulo"));
		conquista.setDescricao(resultSet.getString("descricao"));
		conquista.setData(resultSet.getDate("data"));

		long atividadeId = resultSet.getLong("atividade_id");
		if (!resultSet.wasNull()) {
			conquista.setAtividadeId(atividadeId);
		}

		return conquista;
	}

	public Conquista inserirConquista(Conquista conquista) throws SQLException {
		String sql = "INSERT INTO conquista (titulo, descricao, data, atividade_id) VALUES (?, ?, ?, ?)";

		PreparedStatement statement = null;

		try {
			conectar();
			statement = connection.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS);

			statement.setString(1, conquista.getTitulo());
			statement.setString(2, conquista.getDescricao());
			statement.setDate(3, conquista.getData());
			statement.setObject(4, conquista.getAtividadeId(), Types.BIGINT);
			statement.executeUpdate();

			try (ResultSet generatedKeys = statement.getGeneratedKeys()) {
				if (generatedKeys.next()) {
					conquista.setId(generatedKeys.getLong(1));
				}
			}

			return conquista;

		} finally {
			if (statement != null) {
				statement.close();
			}
			desconectar();
		}
	}

	public int contarTotal(String busca, Long periodoId) throws SQLException {
		int totalConquistas = 0;
		List<Object> parametros = new ArrayList<>();

		StringBuilder sql = new StringBuilder("SELECT COUNT(*) FROM conquista c WHERE 1=1");

		if (busca != null && !busca.isBlank()) {
			sql.append(" AND c.titulo ILIKE ?");
			parametros.add("%" + busca.trim() + "%");
		}

		if (periodoId != null && periodoId > 0) {
			sql.append(" AND EXISTS (").append("SELECT 1 FROM atividade_periodo ap ")
					.append("WHERE ap.atividade_id = c.atividade_id AND ap.periodo_id = ?").append(")");
			parametros.add(periodoId);
		}

		conectar();

		try (PreparedStatement statement = connection.prepareStatement(sql.toString())) {
			for (int i = 0; i < parametros.size(); i++) {
				statement.setObject(i + 1, parametros.get(i));
			}

			try (ResultSet resultSet = statement.executeQuery()) {
				if (resultSet.next()) {
					totalConquistas = resultSet.getInt(1);
				}
			}
		} finally {
			desconectar();
		}

		return totalConquistas;
	}

	public List<Conquista> filtrarPaginado(String busca, Long periodoId, int limite, int offset) throws SQLException {
		List<Conquista> conquistas = new ArrayList<>();
		List<Object> parametros = new ArrayList<>();

		StringBuilder sql = new StringBuilder(
				"SELECT c.id, c.titulo, c.descricao, c.data, c.atividade_id FROM conquista c WHERE 1=1");

		if (busca != null && !busca.isBlank()) {
			sql.append(" AND c.titulo ILIKE ?");
			parametros.add("%" + busca.trim() + "%");
		}

		if (periodoId != null && periodoId > 0) {
			sql.append(" AND EXISTS (").append("SELECT 1 FROM atividade_periodo ap ")
					.append("WHERE ap.atividade_id = c.atividade_id AND ap.periodo_id = ?").append(")");
			parametros.add(periodoId);
		}

		sql.append(" ORDER BY c.data DESC NULLS LAST, c.titulo ASC, c.id ASC LIMIT ? OFFSET ?");
		parametros.add(limite);
		parametros.add(offset);

		conectar();

		try (PreparedStatement statement = connection.prepareStatement(sql.toString())) {
			for (int i = 0; i < parametros.size(); i++) {
				statement.setObject(i + 1, parametros.get(i));
			}

			try (ResultSet resultSet = statement.executeQuery()) {
				while (resultSet.next()) {
					conquistas.add(mapearConquista(resultSet));
				}
			}
		} finally {
			desconectar();
		}

		return conquistas;
	}

	public List<Conquista> listarTodosConquistas(int limite, int offset) throws SQLException {
		List<Conquista> conquistas = new ArrayList<>();
		String sql = "SELECT id, titulo, descricao, data, atividade_id FROM conquista ORDER BY data DESC NULLS LAST, titulo ASC, id ASC LIMIT ? OFFSET ?";

		conectar();

		try (PreparedStatement statement = connection.prepareStatement(sql)) {
			statement.setInt(1, limite);
			statement.setInt(2, offset);

			try (ResultSet resultSet = statement.executeQuery()) {
				while (resultSet.next()) {
					conquistas.add(mapearConquista(resultSet));
				}
			}
		} finally {
			desconectar();
		}

		return conquistas;
	}

	public List<Conquista> listarPorAtividade(long atividadeId) throws SQLException {
		List<Conquista> conquistas = new ArrayList<>();
		String sql = "SELECT id, titulo, descricao, data, atividade_id FROM conquista WHERE atividade_id = ? ORDER BY data DESC NULLS LAST, id ASC";

		conectar();

		try (PreparedStatement statement = connection.prepareStatement(sql)) {
			statement.setLong(1, atividadeId);

			try (ResultSet resultSet = statement.executeQuery()) {
				while (resultSet.next()) {
					conquistas.add(mapearConquista(resultSet));
				}
			}
		} finally {
			desconectar();
		}

		return conquistas;
	}

	public boolean excluir(Conquista conquista) throws SQLException {
		String sql = "DELETE FROM conquista WHERE id = ?";

		conectar();

		try (PreparedStatement statement = connection.prepareStatement(sql)) {
			statement.setLong(1, conquista.getId());
			return statement.executeUpdate() > 0;
		} catch (SQLException e) {
			throw new SQLException("Erro ao apagar a conquista de ID " + conquista.getId(), e);
		} finally {
			desconectar();
		}
	}

	public Conquista buscarConquistaPorId(Long id) throws SQLException {
		Conquista conquista = null;
		String sql = "SELECT id, titulo, descricao, data, atividade_id FROM conquista WHERE id = ?";

		conectar();

		try (PreparedStatement statement = connection.prepareStatement(sql)) {
			statement.setLong(1, id);

			try (ResultSet resultSet = statement.executeQuery()) {
				if (resultSet.next()) {
					conquista = mapearConquista(resultSet);
				}
			}
		} finally {
			desconectar();
		}

		return conquista;
	}

	public Conquista atualizarConquista(Conquista conquista) throws SQLException {
		String sql = "UPDATE conquista SET titulo = ?, descricao = ?, data = ?, atividade_id = ? WHERE id = ?";

		try {
			conectar();
			try (PreparedStatement statement = connection.prepareStatement(sql)) {
				statement.setString(1, conquista.getTitulo());
				statement.setString(2, conquista.getDescricao());
				statement.setDate(3, conquista.getData());
				statement.setObject(4, conquista.getAtividadeId(), Types.BIGINT);
				statement.setLong(5, conquista.getId());

				statement.executeUpdate();
			}
			return conquista;
		} catch (SQLException e) {
			throw new SQLException("Erro ao atualizar a conquista de ID " + conquista.getId(), e);
		} finally {
			desconectar();
		}
	}

	public int contarTotal() throws SQLException {
		int totalConquistas = 0;
		String sql = "SELECT COUNT(*) FROM conquista";

		conectar();

		try (PreparedStatement statement = connection.prepareStatement(sql)) {
			try (ResultSet resultSet = statement.executeQuery()) {
				if (resultSet.next()) {
					totalConquistas = resultSet.getInt(1);
				}
			}
		} finally {
			desconectar();
		}

		return totalConquistas;
	}
}
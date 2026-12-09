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

	private Estudante mapearEstudante(ResultSet rs) throws SQLException {
		Estudante estudante = new Estudante();
		estudante.setId(rs.getLong("id"));
		estudante.setNome(rs.getString("nome"));
		estudante.setMinibio(rs.getString("minibio"));
		estudante.setFoto(rs.getString("foto"));
		estudante.setEmail(rs.getString("email"));
		estudante.setAtivo(rs.getBoolean("ativo"));
		return estudante;
	}

	public void atualizarSenha(long id, String novoSenhaHash) throws SQLException {
		String sql = "UPDATE estudante SET senha_hash = ? WHERE id = ?";
		conectar();
		try (PreparedStatement stmt = connection.prepareStatement(sql)) {
			stmt.setString(1, novoSenhaHash);
			stmt.setLong(2, id);
			stmt.executeUpdate();
		} finally {
			desconectar();
		}
	}

	public Estudante inserirEstudante(Estudante estudante) throws SQLException {
		String sql = "INSERT INTO estudante (nome, minibio, foto, email, senha_hash, ativo) "
				+ "VALUES (?, ?, ?, ?, ?, ?)";

		conectar();

		try (PreparedStatement statement = connection.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
			statement.setString(1, estudante.getNome());
			statement.setString(2, estudante.getMinibio());
			statement.setString(3, estudante.getFoto());
			statement.setString(4, estudante.getEmail() != null ? estudante.getEmail().trim().toLowerCase() : null);
			statement.setString(5, estudante.getSenhaHash());
			statement.setBoolean(6, estudante.isAtivo());
			statement.executeUpdate();

			try (ResultSet generatedKeys = statement.getGeneratedKeys()) {
				if (generatedKeys.next()) {
					estudante.setId(generatedKeys.getLong(1));
				}
			}

			return estudante;
		} finally {
			desconectar();
		}
	}

	public Estudante buscarPorEmail(String email) throws SQLException {
		String sql = "SELECT id, nome, minibio, foto, email, senha_hash, ativo "
				+ "FROM estudante WHERE LOWER(email) = LOWER(?)";
		Estudante estudante = null;

		conectar();

		try (PreparedStatement st = connection.prepareStatement(sql)) {
			st.setString(1, email.trim());
			try (ResultSet rs = st.executeQuery()) {
				if (rs.next()) {
					estudante = mapearEstudante(rs);
					estudante.setSenhaHash(rs.getString("senha_hash"));
				}
			}
		} finally {
			desconectar();
		}

		return estudante;
	}

	public List<Estudante> listarAtivos() throws SQLException {
		List<Estudante> lista = new ArrayList<>();
		String sql = "SELECT id, nome, minibio, foto, email, ativo "
				+ "FROM estudante WHERE ativo = TRUE ORDER BY nome ASC";

		conectar();

		try (PreparedStatement st = connection.prepareStatement(sql); ResultSet rs = st.executeQuery()) {
			while (rs.next()) {
				lista.add(mapearEstudante(rs));
			}
		} finally {
			desconectar();
		}

		return lista;
	}

	public boolean existeEmail(String email, Long ignorarId) throws SQLException {
		String sql = ignorarId == null ? "SELECT 1 FROM estudante WHERE LOWER(email) = LOWER(?)"
				: "SELECT 1 FROM estudante WHERE LOWER(email) = LOWER(?) AND id <> ?";

		conectar();

		try (PreparedStatement st = connection.prepareStatement(sql)) {
			st.setString(1, email.trim());
			if (ignorarId != null) {
				st.setLong(2, ignorarId);
			}
			try (ResultSet rs = st.executeQuery()) {
				return rs.next();
			}
		} finally {
			desconectar();
		}
	}

	public boolean alterarStatus(long id, boolean ativo) throws SQLException {
		String sql = "UPDATE estudante SET ativo = ? WHERE id = ?";

		conectar();

		try (PreparedStatement st = connection.prepareStatement(sql)) {
			st.setBoolean(1, ativo);
			st.setLong(2, id);
			return st.executeUpdate() == 1;
		} finally {
			desconectar();
		}
	}

	public boolean alterarSenha(long id, String hashAtual, String novoHash) throws SQLException {
		String sql = "UPDATE estudante SET senha_hash = ? " + "WHERE id = ? AND senha_hash = ? AND ativo = TRUE";

		conectar();

		try (PreparedStatement st = connection.prepareStatement(sql)) {
			st.setString(1, novoHash);
			st.setLong(2, id);
			st.setString(3, hashAtual);
			return st.executeUpdate() == 1;
		} finally {
			desconectar();
		}
	}

	public boolean redefinirSenha(Connection conn, long id, String novoHash) throws SQLException {
		String sql = "UPDATE estudante SET senha_hash = ? WHERE id = ? AND ativo = TRUE";

		try (PreparedStatement st = conn.prepareStatement(sql)) {
			st.setString(1, novoHash);
			st.setLong(2, id);
			return st.executeUpdate() == 1;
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
			sql.append(" AND EXISTS (").append("SELECT 1 FROM participacao p ")
					.append("INNER JOIN atividade_periodo ap ON ap.atividade_id = p.atividade_id ")
					.append("WHERE p.estudante_id = e.id AND ap.periodo_id = ?").append(")");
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

	public List<Estudante> filtrarPaginado(String busca, Long periodoId, int limite, int offset) throws SQLException {
		List<Estudante> estudantes = new ArrayList<>();
		List<Object> parametros = new ArrayList<>();

		StringBuilder sql = new StringBuilder("SELECT e.id, e.nome, e.minibio, e.foto, e.email, e.ativo, "
				+ "(SELECT COUNT(*) FROM participacao p WHERE p.estudante_id = e.id) AS total_participacoes "
				+ "FROM estudante e WHERE 1=1");

		if (busca != null && !busca.isBlank()) {
			sql.append(" AND e.nome ILIKE ?");
			parametros.add("%" + busca.trim() + "%");
		}

		if (periodoId != null && periodoId > 0) {
			sql.append(" AND EXISTS (").append("SELECT 1 FROM participacao p ")
					.append("INNER JOIN atividade_periodo ap ON ap.atividade_id = p.atividade_id ")
					.append("WHERE p.estudante_id = e.id AND ap.periodo_id = ?").append(")");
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
					Estudante estudante = mapearEstudante(resultSet);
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
		String sql = "SELECT id, nome, minibio, foto, email, ativo "
				+ "FROM estudante ORDER BY nome ASC, id ASC LIMIT ? OFFSET ?";

		conectar();

		try (PreparedStatement statement = connection.prepareStatement(sql)) {
			statement.setInt(1, limite);
			statement.setInt(2, offset);

			try (ResultSet resultSet = statement.executeQuery()) {
				while (resultSet.next()) {
					estudantes.add(mapearEstudante(resultSet));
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
		String sql = "SELECT id, nome, minibio, foto, email, ativo FROM estudante WHERE id = ?";

		conectar();

		try (PreparedStatement statement = connection.prepareStatement(sql)) {
			statement.setLong(1, id);

			try (ResultSet resultSet = statement.executeQuery()) {
				if (resultSet.next()) {
					estudante = mapearEstudante(resultSet);
				}
			}
		} finally {
			desconectar();
		}

		return estudante;
	}

	public Estudante atualizarEstudante(Estudante estudante) throws SQLException {
		String sql = "UPDATE estudante SET nome = ?, minibio = ?, foto = ?, email = ?, ativo = ? WHERE id = ?";

		conectar();

		try (PreparedStatement statement = connection.prepareStatement(sql)) {
			statement.setString(1, estudante.getNome());
			statement.setString(2, estudante.getMinibio());
			statement.setString(3, estudante.getFoto());
			statement.setString(4, estudante.getEmail() != null ? estudante.getEmail().trim().toLowerCase() : null);
			statement.setBoolean(5, estudante.isAtivo());
			statement.setLong(6, estudante.getId());

			statement.executeUpdate();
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

		try (PreparedStatement statement = connection.prepareStatement(sql);
				ResultSet resultSet = statement.executeQuery()) {
			if (resultSet.next()) {
				totalEstudantes = resultSet.getInt(1);
			}
		} finally {
			desconectar();
		}

		return totalEstudantes;
	}
}
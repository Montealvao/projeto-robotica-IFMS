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

	private Coordenador mapearCoordenador(ResultSet rs) throws SQLException {
		Coordenador coordenador = new Coordenador();
		coordenador.setId(rs.getLong("id"));
		coordenador.setNome(rs.getString("nome"));
		coordenador.setMinibio(rs.getString("minibio"));
		coordenador.setFoto(rs.getString("foto"));
		coordenador.setEmail(rs.getString("email"));
		coordenador.setAtivo(rs.getBoolean("ativo"));
		return coordenador;
	}

	public void atualizarSenha(long id, String novoSenhaHash) throws SQLException {
		String sql = "UPDATE coordenador SET senha_hash = ? WHERE id = ?";
		conectar();
		try (PreparedStatement stmt = connection.prepareStatement(sql)) {
			stmt.setString(1, novoSenhaHash);
			stmt.setLong(2, id);
			stmt.executeUpdate();
		} finally {
			desconectar();
		}
	}

	public Coordenador inserirCoordenador(Coordenador coordenador) throws SQLException {
		String sql = "INSERT INTO coordenador (nome, minibio, foto, email, senha_hash, ativo) "
				+ "VALUES (?, ?, ?, ?, ?, ?)";

		conectar();

		try (PreparedStatement statement = connection.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
			statement.setString(1, coordenador.getNome());
			statement.setString(2, coordenador.getMinibio());
			statement.setString(3, coordenador.getFoto());
			statement.setString(4, coordenador.getEmail() != null ? coordenador.getEmail().trim().toLowerCase() : null);
			statement.setString(5, coordenador.getSenhaHash());
			statement.setBoolean(6, coordenador.isAtivo());
			statement.executeUpdate();

			try (ResultSet generatedKeys = statement.getGeneratedKeys()) {
				if (generatedKeys.next()) {
					coordenador.setId(generatedKeys.getLong(1));
				}
			}

			return coordenador;
		} finally {
			desconectar();
		}
	}

	public Coordenador buscarPorEmail(String email) throws SQLException {
		String sql = "SELECT id, nome, minibio, foto, email, senha_hash, ativo "
				+ "FROM coordenador WHERE LOWER(email) = LOWER(?)";
		Coordenador coordenador = null;

		conectar();

		try (PreparedStatement st = connection.prepareStatement(sql)) {
			st.setString(1, email.trim());
			try (ResultSet rs = st.executeQuery()) {
				if (rs.next()) {
					coordenador = mapearCoordenador(rs);
					coordenador.setSenhaHash(rs.getString("senha_hash"));
				}
			}
		} finally {
			desconectar();
		}

		return coordenador;
	}

	public List<Coordenador> listarAtivos() throws SQLException {
		List<Coordenador> lista = new ArrayList<>();
		String sql = "SELECT id, nome, minibio, foto, email, ativo "
				+ "FROM coordenador WHERE ativo = TRUE ORDER BY nome ASC";

		conectar();

		try (PreparedStatement st = connection.prepareStatement(sql); ResultSet rs = st.executeQuery()) {
			while (rs.next()) {
				lista.add(mapearCoordenador(rs));
			}
		} finally {
			desconectar();
		}

		return lista;
	}

	public boolean existeEmail(String email, Long ignorarId) throws SQLException {
		String sql = ignorarId == null ? "SELECT 1 FROM coordenador WHERE LOWER(email) = LOWER(?)"
				: "SELECT 1 FROM coordenador WHERE LOWER(email) = LOWER(?) AND id <> ?";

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
		String sql = "UPDATE coordenador SET ativo = ? WHERE id = ?";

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
		String sql = "UPDATE coordenador SET senha_hash = ? " + "WHERE id = ? AND senha_hash = ? AND ativo = TRUE";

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
		String sql = "UPDATE coordenador SET senha_hash = ? WHERE id = ? AND ativo = TRUE";

		try (PreparedStatement st = conn.prepareStatement(sql)) {
			st.setString(1, novoHash);
			st.setLong(2, id);
			return st.executeUpdate() == 1;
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
			sql.append(" AND EXISTS (").append("SELECT 1 FROM atividade a ")
					.append("INNER JOIN atividade_periodo ap ON ap.atividade_id = a.id ")
					.append("WHERE a.coordenador_id = e.id AND ap.periodo_id = ?").append(")");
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

	public List<Coordenador> filtrarPaginado(String busca, Long periodoId, int limite, int offset) throws SQLException {
		List<Coordenador> coordenadores = new ArrayList<>();
		List<Object> parametros = new ArrayList<>();

		StringBuilder sql = new StringBuilder("SELECT e.id, e.nome, e.minibio, e.foto, e.email, e.ativo, "
				+ "(SELECT COUNT(*) FROM atividade a WHERE a.coordenador_id = e.id) AS total_atividades "
				+ "FROM coordenador e WHERE 1=1");

		if (busca != null && !busca.isBlank()) {
			sql.append(" AND e.nome ILIKE ?");
			parametros.add("%" + busca.trim() + "%");
		}

		if (periodoId != null && periodoId > 0) {
			sql.append(" AND EXISTS (").append("SELECT 1 FROM atividade a ")
					.append("INNER JOIN atividade_periodo ap ON ap.atividade_id = a.id ")
					.append("WHERE a.coordenador_id = e.id AND ap.periodo_id = ?").append(")");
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
					Coordenador coordenador = mapearCoordenador(resultSet);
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
		String sql = "SELECT id, nome, minibio, foto, email, ativo "
				+ "FROM coordenador ORDER BY nome ASC, id ASC LIMIT ? OFFSET ?";

		conectar();

		try (PreparedStatement statement = connection.prepareStatement(sql)) {
			statement.setInt(1, limite);
			statement.setInt(2, offset);

			try (ResultSet resultSet = statement.executeQuery()) {
				while (resultSet.next()) {
					coordenadores.add(mapearCoordenador(resultSet));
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
		String sql = "SELECT id, nome, minibio, foto, email, ativo FROM coordenador WHERE id = ?";

		conectar();

		try (PreparedStatement statement = connection.prepareStatement(sql)) {
			statement.setLong(1, id);

			try (ResultSet resultSet = statement.executeQuery()) {
				if (resultSet.next()) {
					coordenador = mapearCoordenador(resultSet);
				}
			}
		} finally {
			desconectar();
		}

		return coordenador;
	}

	public Coordenador atualizarCoordenador(Coordenador coordenador) throws SQLException {
		String sql = "UPDATE coordenador SET nome = ?, minibio = ?, foto = ?, email = ?, ativo = ? WHERE id = ?";

		conectar();

		try (PreparedStatement statement = connection.prepareStatement(sql)) {
			statement.setString(1, coordenador.getNome());
			statement.setString(2, coordenador.getMinibio());
			statement.setString(3, coordenador.getFoto());
			statement.setString(4, coordenador.getEmail() != null ? coordenador.getEmail().trim().toLowerCase() : null);
			statement.setBoolean(5, coordenador.isAtivo());
			statement.setLong(6, coordenador.getId());

			statement.executeUpdate();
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

		try (PreparedStatement statement = connection.prepareStatement(sql);
				ResultSet resultSet = statement.executeQuery()) {
			if (resultSet.next()) {
				totalCoordenadores = resultSet.getInt(1);
			}
		} finally {
			desconectar();
		}

		return totalCoordenadores;
	}
}
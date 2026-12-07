package br.edu.ifms.projetoroboticaifms.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import br.edu.ifms.projetoroboticaifms.dao.util.Conexao;
import br.edu.ifms.projetoroboticaifms.model.TokenRedefinicao;

public class TokenRedefinicaoDAO {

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

  public void invalidarTokensAnteriores(String email) throws SQLException {
    String sql =
        "UPDATE token_redefinicao_senha SET usado = TRUE "
            + "WHERE LOWER(email) = LOWER(?) AND usado = FALSE";
    conectar();
    try (PreparedStatement stmt = connection.prepareStatement(sql)) {
      stmt.setString(1, email.trim());
      stmt.executeUpdate();
    } finally {
      desconectar();
    }
  }

  public void inserir(TokenRedefinicao token) throws SQLException {
    String sql =
        "INSERT INTO token_redefinicao_senha (email, tipo_usuario, token, expira_em, usado) "
            + "VALUES (?, ?, ?, ?, FALSE)";
    conectar();
    try (PreparedStatement stmt = connection.prepareStatement(sql)) {
      stmt.setString(1, token.getEmail().trim().toLowerCase());
      stmt.setString(2, token.getTipoUsuario());
      stmt.setString(3, token.getToken());
      stmt.setTimestamp(4, token.getExpiraEm());
      stmt.executeUpdate();
    } finally {
      desconectar();
    }
  }

  public TokenRedefinicao buscarValidoPorToken(String token) throws SQLException {
    if (token == null || token.isBlank()) {
      return null;
    }
    String sql =
        "SELECT id, email, tipo_usuario, token, expira_em, usado "
            + "FROM token_redefinicao_senha "
            + "WHERE token = ? AND usado = FALSE AND expira_em > CURRENT_TIMESTAMP";
    conectar();
    try (PreparedStatement stmt = connection.prepareStatement(sql)) {
      stmt.setString(1, token.trim());
      try (ResultSet rs = stmt.executeQuery()) {
        if (rs.next()) {
          TokenRedefinicao t = new TokenRedefinicao();
          t.setId(rs.getLong("id"));
          t.setEmail(rs.getString("email"));
          t.setTipoUsuario(rs.getString("tipo_usuario"));
          t.setToken(rs.getString("token"));
          t.setExpiraEm(rs.getTimestamp("expira_em"));
          t.setUsado(rs.getBoolean("usado"));
          return t;
        }
      }
    } finally {
      desconectar();
    }
    return null;
  }

  public void marcarComoUsado(long id) throws SQLException {
    String sql = "UPDATE token_redefinicao_senha SET usado = TRUE WHERE id = ?";
    conectar();
    try (PreparedStatement stmt = connection.prepareStatement(sql)) {
      stmt.setLong(1, id);
      stmt.executeUpdate();
    } finally {
      desconectar();
    }
  }
}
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

  public List<Coordenador> listarTodosCoordenadores() throws SQLException {
    List<Coordenador> listaCoordenadores = new ArrayList<Coordenador>();

    String sql = "SELECT * FROM coordenador";

    conectar();

    Statement statement = connection.createStatement();
    ResultSet resultSet = statement.executeQuery(sql);

    while (resultSet.next()) {
      Coordenador coordenador = new Coordenador();
      coordenador.setId(resultSet.getLong("id"));
      coordenador.setNome(resultSet.getString("nome"));
      coordenador.setMinibio(resultSet.getString("minibio"));
      coordenador.setFoto(resultSet.getString("foto"));

      listaCoordenadores.add(coordenador);
    }

    resultSet.close();
    statement.close();

    desconectar();

	return listaCoordenadores;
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
}

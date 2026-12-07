package br.edu.ifms.projetoroboticaifms.model;

import java.sql.Timestamp;

public class TokenRedefinicao {
  private Long id;
  private String email;
  private String tipoUsuario;
  private String token;
  private Timestamp expiraEm;
  private boolean usado;

  public Long getId() {
    return id;
  }

  public void setId(Long id) {
    this.id = id;
  }

  public String getEmail() {
    return email;
  }

  public void setEmail(String email) {
    this.email = email;
  }

  public String getTipoUsuario() {
    return tipoUsuario;
  }

  public void setTipoUsuario(String tipoUsuario) {
    this.tipoUsuario = tipoUsuario;
  }

  public String getToken() {
    return token;
  }

  public void setToken(String token) {
    this.token = token;
  }

  public Timestamp getExpiraEm() {
    return expiraEm;
  }

  public void setExpiraEm(Timestamp expiraEm) {
    this.expiraEm = expiraEm;
  }

  public boolean isUsado() {
    return usado;
  }

  public void setUsado(boolean usado) {
    this.usado = usado;
  }
}
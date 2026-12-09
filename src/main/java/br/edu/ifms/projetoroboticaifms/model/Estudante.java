package br.edu.ifms.projetoroboticaifms.model;

public class Estudante {

private Long id;
  private String nome;
  private String minibio;
  private String foto;
  private String email;
  private String senhaHash;
  private boolean ativo = true;
  
  private int totalParticipacoes;

  public Estudante(){super();}

public Estudante(String nome, String minibio, String foto) {
    this.nome = nome;
    this.minibio = minibio;
    this.foto = foto;
  }

public String getEmail() {
    return email;
  }

  public void setEmail(String email) {
    this.email = email;
  }

  public String getSenhaHash() {
    return senhaHash;
  }

  public void setSenhaHash(String senhaHash) {
    this.senhaHash = senhaHash;
  }

  public boolean isAtivo() {
    return ativo;
  }

  public void setAtivo(boolean ativo) {
    this.ativo = ativo;
  }
  
  public Long getId() {
    return id;
  }

  public void setId(Long id) {
    this.id = id;
  }

  public String getNome() {
    return nome;
  }

  public void setNome(String nome) {
    this.nome = nome;
  }

  public String getMinibio() {
    return minibio;
  }

  public void setMinibio(String minibio) {
    this.minibio = minibio;
  }

  public String getFoto() {
    return foto;
  }

  public void setFoto(String foto) {
    this.foto = foto;
  }
  
  public int getTotalParticipacoes() {
    return totalParticipacoes;
  }

  public void setTotalParticipacoes(int totalParticipacoes) {
    this.totalParticipacoes = totalParticipacoes;
  }
  
  @Override
  public String toString() {
    return "Estudante [id="
        + id
        + ", nome="
        + nome
        + ", minibio="
        + minibio
        + ", foto="
        + foto
        + "]";
  }

}

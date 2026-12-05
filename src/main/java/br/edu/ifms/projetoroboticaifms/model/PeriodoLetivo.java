package br.edu.ifms.projetoroboticaifms.model;

public class PeriodoLetivo {
  private Long id;
  private Short ano;
  private Short semestre;

  public PeriodoLetivo() {}

  public PeriodoLetivo(Long id, Short ano, Short semestre) {
    this.id = id;
    this.ano = ano;
    this.semestre = semestre;
  }

  public Long getId() {
    return id;
  }

  public void setId(Long id) {
    this.id = id;
  }

  public Short getAno() {
    return ano;
  }

  public void setAno(Short ano) {
    this.ano = ano;
  }

  public Short getSemestre() {
    return semestre;
  }

  public void setSemestre(Short semestre) {
    this.semestre = semestre;
  }

  public String getDescricao() {
    if (ano == null || semestre == null) {
      return "";
    }
    return ano + "/" + semestre;
  }
}
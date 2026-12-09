package br.edu.ifms.projetoroboticaifms.model;

import java.sql.Date;

public class Conquista {

	private Long id;
	private String titulo;
	private Date data;
	private String descricao;
	private Long atividadeId;
	private String foto;

	public Conquista() {
		super();
	}

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}
	
	public String getFoto() {
	    return foto;
	}

	public void setFoto(String foto) {
	    this.foto = foto;
	}

	public String getTitulo() {
		return titulo;
	}

	public void setTitulo(String titulo) {
		this.titulo = titulo;
	}

	public Date getData() {
		return data;
	}

	public void setData(Date data) {
		this.data = data;
	}

	public String getDescricao() {
		return descricao;
	}

	public void setDescricao(String descricao) {
		this.descricao = descricao;
	}

	public Long getAtividadeId() {
		return atividadeId;
	}

	public void setAtividadeId(Long atividadeId) {
		this.atividadeId = atividadeId;
	}
}

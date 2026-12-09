package br.edu.ifms.projetoroboticaifms.model;

import java.util.ArrayList;
import java.util.List;

public class Coordenador {

	private Long id;
	private String nome;
	private String minibio;
	private String foto;
	private String email;
	private String senhaHash;
	private boolean ativo = true;

	private int totalAtividades;

	private List<Atividade> atividades = new ArrayList<>();

	public Coordenador() {
		super();
	}

	public Coordenador(String nome, String minibio, String foto) {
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

	public int getTotalAtividades() {
		return totalAtividades;
	}

	public void setTotalAtividades(int totalAtividades) {
		this.totalAtividades = totalAtividades;
	}

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public List<Atividade> getAtividades() {
		return atividades;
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

	@Override
	public String toString() {
		return "Coordenador [id=" + id + ", nome=" + nome + ", minibio=" + minibio + ", foto=" + foto + ", atividades="
				+ atividades + "]";
	}
}

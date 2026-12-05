package br.edu.ifms.projetoroboticaifms.model;

public class Participacao {
	private Long estudanteId;
	private Long atividadeId;
	private String funcao;
	private String descricaoContribuicao;

	// campos auxiliares... associação via join
	private String estudanteNome;
	private String estudanteFoto;
	private String atividadeTitulo;
	private String atividadeTipo;
	private String periodosDescricao;

	public Participacao() {
	}

	public Participacao(Long estudanteId, Long atividadeId, String funcao, String descricaoContribuicao) {
		super();
		this.estudanteId = estudanteId;
		this.atividadeId = atividadeId;
		this.funcao = funcao;
		this.descricaoContribuicao = descricaoContribuicao;
	}

	public Long getEstudanteId() {
		return estudanteId;
	}

	public void setEstudanteId(Long estudanteId) {
		this.estudanteId = estudanteId;
	}

	public Long getAtividadeId() {
		return atividadeId;
	}

	public void setAtividadeId(Long atividadeId) {
		this.atividadeId = atividadeId;
	}

	public String getFuncao() {
		return funcao;
	}

	public void setFuncao(String funcao) {
		this.funcao = funcao;
	}

	public String getDescricaoContribuicao() {
		return descricaoContribuicao;
	}

	public void setDescricaoContribuicao(String descricaoContribuicao) {
		this.descricaoContribuicao = descricaoContribuicao;
	}

	public String getEstudanteNome() {
		return estudanteNome;
	}

	public void setEstudanteNome(String estudanteNome) {
		this.estudanteNome = estudanteNome;
	}

	public String getEstudanteFoto() {
		return estudanteFoto;
	}

	public void setEstudanteFoto(String estudanteFoto) {
		this.estudanteFoto = estudanteFoto;
	}

	public String getAtividadeTitulo() {
		return atividadeTitulo;
	}

	public void setAtividadeTitulo(String atividadeTitulo) {
		this.atividadeTitulo = atividadeTitulo;
	}

	public String getAtividadeTipo() {
		return atividadeTipo;
	}

	public void setAtividadeTipo(String atividadeTipo) {
		this.atividadeTipo = atividadeTipo;
	}

	public String getPeriodosDescricao() {
		return periodosDescricao;
	}

	public void setPeriodosDescricao(String periodosDescricao) {
		this.periodosDescricao = periodosDescricao;
	}
}
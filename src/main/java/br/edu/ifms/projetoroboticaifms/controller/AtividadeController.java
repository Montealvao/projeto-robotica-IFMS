package br.edu.ifms.projetoroboticaifms.controller;

import java.io.File;
import java.io.IOException;
import java.nio.file.Paths;
import java.sql.Date;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.MultipartConfig;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.Part;

import br.edu.ifms.projetoroboticaifms.dao.AtividadeDAO;
import br.edu.ifms.projetoroboticaifms.dao.ConquistaDAO;
import br.edu.ifms.projetoroboticaifms.dao.CoordenadorDAO;
import br.edu.ifms.projetoroboticaifms.dao.ParticipacaoDAO;
import br.edu.ifms.projetoroboticaifms.dao.PeriodoLetivoDAO;
import br.edu.ifms.projetoroboticaifms.model.Atividade;
import br.edu.ifms.projetoroboticaifms.model.Conquista;
import br.edu.ifms.projetoroboticaifms.model.Coordenador;
import br.edu.ifms.projetoroboticaifms.model.Participacao;
import br.edu.ifms.projetoroboticaifms.model.PeriodoLetivo;

@WebServlet("/atividade")
@MultipartConfig
public class AtividadeController extends HttpServlet {
	private static final long serialVersionUID = 1L;

	private AtividadeDAO atividadeDAO;
	private CoordenadorDAO coordenadorDAO;
	private ConquistaDAO conquistaDAO;
	private PeriodoLetivoDAO periodoLetivoDAO;
	private ParticipacaoDAO participacaoDAO;

	@Override
	public void init() throws ServletException {
		atividadeDAO = new AtividadeDAO();
		coordenadorDAO = new CoordenadorDAO();
		conquistaDAO = new ConquistaDAO();
		periodoLetivoDAO = new PeriodoLetivoDAO();
		participacaoDAO = new ParticipacaoDAO();
	}

	@Override
	protected void doGet(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {
		processarRequisicao(request, response);
	}

	@Override
	protected void doPost(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {
		request.setCharacterEncoding("UTF-8");
		response.setCharacterEncoding("UTF-8");
		response.setContentType("text/html; charset=UTF-8");
		processarRequisicao(request, response);
	}

	private void processarRequisicao(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {

		String acao = request.getParameter("acao");

		String homeUrl = request.getContextPath() + "/";
		if (acao == null) {
			response.sendRedirect(homeUrl);
			return;
		}

		try {
			switch (acao) {
			case "atividade":
				listarAtividades(request, response);
				break;
			case "excluir":
				apagarAtividade(request, response);
				break;
			case "admin-atividade":
				manutencaoAtividade(request, response);
				break;
			case "criar":
				criarAtividade(request, response);
				break;
			case "salvar":
				gravarAtividade(request, response);
				break;
			case "editar":
				editarAtividade(request, response);
				break;
			case "detalhar":
				detalharAtividade(request, response);
				break;
			case "relatorio-atividades":
				relatorioAtividades(request, response);
				break;
			default:
				response.sendRedirect(homeUrl);
				break;
			}
		} catch (Exception ex) {
			throw new ServletException(ex);
		}
	}

	private void manutencaoAtividade(HttpServletRequest request, HttpServletResponse response)
			throws SQLException, ServletException, IOException {

		carregarPaginaAtividades(request, "admin-atividade", 10);

		String path = "/WEB-INF/admin/atividade/manutencao-atividade.jsp";
		request.getRequestDispatcher(path).forward(request, response);
	}

	private void listarAtividades(HttpServletRequest request, HttpServletResponse response)
			throws SQLException, ServletException, IOException {

		carregarPaginaAtividades(request, "atividade", 6);

		String path = "/atividade/index.jsp";
		RequestDispatcher dispatcher = request.getRequestDispatcher(path);
		dispatcher.forward(request, response);
	}

	private void apagarAtividade(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {
		long id = Long.parseLong(request.getParameter("id"));

		Atividade atividade = new Atividade();
		atividade.setId(id);

		try {
			atividadeDAO.excluir(atividade);
			request.getSession().setAttribute("mensagem", "atividade.msg.excluida");
		} catch (SQLException e) {
			if (isErroIntegridade(e)) {
				request.getSession().setAttribute("erro", "atividade.msg.erro.integridade");
			} else {
				throw new ServletException("Não foi possível apagar a atividade.", e);
			}
		}

		response.sendRedirect(request.getContextPath() + "/atividade?acao=admin-atividade");
	}

	private void relatorioAtividades(HttpServletRequest request, HttpServletResponse response)
			throws SQLException, ServletException, IOException {
		List<PeriodoLetivo> periodos = periodoLetivoDAO.listarTodos();

		Long periodoId = null;
		String periodoParam = request.getParameter("periodoId");

		if (periodoParam == null) {
			if (!periodos.isEmpty()) {
				periodoId = periodos.get(0).getId();
			}
		} else if (!periodoParam.isBlank()) {
			try {
				periodoId = Long.parseLong(periodoParam);
			} catch (NumberFormatException e) {
				periodoId = null;
			}
		}

		PeriodoLetivo periodoSelecionadoObj = null;
		if (periodoId != null) {
			for (PeriodoLetivo p : periodos) {
				if (periodoId.equals(p.getId())) {
					periodoSelecionadoObj = p;
					break;
				}
			}
		}

		List<Atividade> atividades = atividadeDAO.listarRelatorioPorPeriodo(periodoId);
		for (Atividade ativ : atividades) {
			ativ.setPeriodos(periodoLetivoDAO.listarPorAtividade(ativ.getId()));
			ativ.setParticipacoes(participacaoDAO.listarPorAtividade(ativ.getId()));
			ativ.setConquistas(conquistaDAO.listarPorAtividade(ativ.getId()));
		}

		request.setAttribute("listaPeriodos", periodos);
		request.setAttribute("periodoId", periodoId);
		request.setAttribute("periodoSelecionadoObj", periodoSelecionadoObj);
		request.setAttribute("listaAtividades", atividades);

		RequestDispatcher dispatcher =
				request.getRequestDispatcher("/WEB-INF/admin/atividade/relatorio-atividade.jsp");
		dispatcher.forward(request, response);
	}

	private boolean isErroIntegridade(Throwable throwable) {
		Throwable atual = throwable;
		while (atual != null) {
			if (atual instanceof SQLException) {
				String sqlState = ((SQLException) atual).getSQLState();
				if (sqlState != null && sqlState.startsWith("23")) {
					return true;
				}
			}
			String msg = atual.getMessage();
			if (msg != null) {
				String msgLower = msg.toLowerCase();
				if (msgLower.contains("foreign key constraint") || msgLower.contains("violates restrict")
						|| msgLower.contains("fk_conquista_atividade")) {
					return true;
				}
			}
			atual = atual.getCause();
		}
		return false;
	}

	private void criarAtividade(HttpServletRequest request, HttpServletResponse response)
			throws SQLException, ServletException, IOException {

		carregarDadosFormulario(request);

		RequestDispatcher dispatcher =
				request.getRequestDispatcher("/WEB-INF/admin/atividade/formulario-atividade.jsp");
		dispatcher.forward(request, response);
	}

	private String salvarFotoUpload(HttpServletRequest request) throws IOException, ServletException {
		Part filePart = request.getPart("foto");
		if (filePart == null || filePart.getSize() == 0) {
			return null;
		}

		String submittedFileName = filePart.getSubmittedFileName();
		if (submittedFileName == null || submittedFileName.isBlank()) {
			return null;
		}

		String fileName = Paths.get(submittedFileName).getFileName().toString();
		File uploadDir = new File(getServletContext().getRealPath("/"), "uploads");
		if (!uploadDir.exists()) {
			uploadDir.mkdirs();
		}

		File arquivoDestino = new File(uploadDir, fileName);
		filePart.write(arquivoDestino.getAbsolutePath());

		return "uploads/" + fileName;
	}

	private void gravarAtividade(HttpServletRequest request, HttpServletResponse response)
			throws SQLException, ServletException, IOException {
		String idStr = request.getParameter("id");
		String titulo = request.getParameter("titulo");
		String tipo = request.getParameter("tipo");
		String descricao = request.getParameter("descricao");
		String dataInicioStr = request.getParameter("dataInicio");
		String dataFimStr = request.getParameter("dataFim");
		String situacao = request.getParameter("situacao");
		String coordenadorIdStr = request.getParameter("coordenadorId");
		String[] periodoIdsParam = request.getParameterValues("periodoIds");

		Date dataInicio = (dataInicioStr != null && !dataInicioStr.isBlank()) ? Date.valueOf(dataInicioStr) : null;
		Date dataFim = (dataFimStr != null && !dataFimStr.isBlank()) ? Date.valueOf(dataFimStr) : null;
		long coordenadorId = (coordenadorIdStr != null && !coordenadorIdStr.isBlank())
				? Long.parseLong(coordenadorIdStr)
				: 0L;

		List<Long> periodoIds = new ArrayList<>();
		if (periodoIdsParam != null) {
			for (String pid : periodoIdsParam) {
				if (pid != null && !pid.isBlank()) {
					periodoIds.add(Long.parseLong(pid));
				}
			}
		}

		Atividade atividade = new Atividade(titulo, tipo, descricao, dataInicio, dataFim, situacao, coordenadorId);

		boolean isEdicao = idStr != null && !idStr.trim().isEmpty();
		Long id = isEdicao ? Long.parseLong(idStr) : null;
		if (isEdicao) {
			atividade.setId(id);
			atividade.setFoto(request.getParameter("fotoAtual"));
		}

		if (dataInicio != null && dataFim != null && dataFim.before(dataInicio)) {
			request.setAttribute("erro", "atividade.msg.datas.invalidas");
			request.setAttribute("atividade", atividade);
			request.setAttribute("periodosSelecionados", periodoIds);
			carregarDadosFormulario(request);
			request.getRequestDispatcher("/WEB-INF/admin/atividade/formulario-atividade.jsp")
					.forward(request, response);
			return;
		}

		if (periodoIds.isEmpty()) {
			request.setAttribute("erro", "atividade.msg.periodo.obrigatorio");
			request.setAttribute("atividade", atividade);
			request.setAttribute("periodosSelecionados", periodoIds);
			carregarDadosFormulario(request);
			request.getRequestDispatcher("/WEB-INF/admin/atividade/formulario-atividade.jsp")
					.forward(request, response);
			return;
		}

		String caminhoParaBanco = salvarFotoUpload(request);

		String chaveMensagem;
		String chaveRedirecionamento;

		if (!isEdicao) {
			atividade.setFoto(caminhoParaBanco);
			try {
				Atividade atividadeGravada = atividadeDAO.inserirAtividade(atividade, periodoIds);
				System.out.println("Atividade gravada com sucesso! ID: " + atividadeGravada.getId());
				chaveMensagem = "atividade.mensagem.cadastroSucesso";
				chaveRedirecionamento = "/atividade?acao=criar";
			} catch (SQLException e) {
				throw new ServletException("Não foi possível gravar a atividade.", e);
			}
		} else {
			try {
				Atividade atividadeAntiga = atividadeDAO.buscarAtividadePorId(id);
				String fotoAntiga =
						atividadeAntiga != null ? atividadeAntiga.getFoto() : request.getParameter("fotoAtual");
				atividade.setFoto(caminhoParaBanco != null ? caminhoParaBanco : fotoAntiga);

				atividadeDAO.atualizarAtividade(atividade, periodoIds);
				chaveMensagem = "atividade.msg.atualizado";
				chaveRedirecionamento = "/atividade?acao=admin-atividade";
			} catch (SQLException e) {
				throw new ServletException("Não foi possível atualizar a atividade.", e);
			}
		}

		request.getSession().setAttribute("mensagem", chaveMensagem);
		response.sendRedirect(request.getContextPath() + chaveRedirecionamento);
	}

	private void editarAtividade(HttpServletRequest request, HttpServletResponse response)
			throws SQLException, ServletException, IOException {
		long id = Long.parseLong(request.getParameter("id"));
		Atividade atividade = atividadeDAO.buscarAtividadePorId(id);

		request.setAttribute("atividade", atividade);
		request.setAttribute("periodosSelecionados", periodoLetivoDAO.listarIdsPorAtividade(id));
		carregarDadosFormulario(request);

		RequestDispatcher dispatcher =
				request.getRequestDispatcher("/WEB-INF/admin/atividade/formulario-atividade.jsp");
		dispatcher.forward(request, response);
	}

	private void detalharAtividade(HttpServletRequest request, HttpServletResponse response)
			throws SQLException, ServletException, IOException {
		long id = Long.parseLong(request.getParameter("id"));

		Atividade atividade = atividadeDAO.buscarAtividadePorId(id);
		Coordenador coordenador = null;
		List<Conquista> conquistas = new ArrayList<>();
		List<PeriodoLetivo> periodos = new ArrayList<>();
		List<Participacao> participacoes = new ArrayList<>();

		if (atividade != null) {
			if (atividade.getCoordenadorId() > 0) {
				coordenador = coordenadorDAO.buscarCoordenadorPorId(atividade.getCoordenadorId());
			}
			conquistas = conquistaDAO.listarPorAtividade(id);
			periodos = periodoLetivoDAO.listarPorAtividade(id);
			participacoes = participacaoDAO.listarPorAtividade(id);
		}

		request.setAttribute("atividade", atividade);
		request.setAttribute("coordenador", coordenador);
		request.setAttribute("listaConquistas", conquistas);
		request.setAttribute("listaPeriodos", periodos);
		request.setAttribute("listaParticipacoes", participacoes);

		RequestDispatcher dispatcher = request.getRequestDispatcher("/atividade/atividade-detalhe.jsp");
		dispatcher.forward(request, response);
	}

	private void carregarDadosFormulario(HttpServletRequest request) throws SQLException {
		List<Coordenador> coordenadores = coordenadorDAO.listarTodosCoordenadores(100, 0);
		List<PeriodoLetivo> periodos = periodoLetivoDAO.listarTodos();
		request.setAttribute("listaCoordenadores", coordenadores);
		request.setAttribute("listaPeriodos", periodos);
	}

	private void carregarPaginaAtividades(HttpServletRequest request, String acaoAtual, int itensPorPagina)
			throws SQLException {
		int paginaAtual = 1;
		String paginaParam = request.getParameter("pagina");
		if (paginaParam != null && !paginaParam.isBlank()) {
			try {
				paginaAtual = Integer.parseInt(paginaParam);
			} catch (NumberFormatException e) {
				paginaAtual = 1;
			}
		}

		String busca = request.getParameter("busca");
		if (busca != null) {
			busca = busca.trim();
		}

		String tipo = request.getParameter("tipo");
		if (tipo != null) {
			tipo = tipo.trim();
		}

		String situacao = request.getParameter("situacao");
		if (situacao != null) {
			situacao = situacao.trim();
		}

		Long periodoId = null;
		String periodoParam = request.getParameter("periodoId");
		if (periodoParam != null && !periodoParam.isBlank()) {
			try {
				periodoId = Long.parseLong(periodoParam);
			} catch (NumberFormatException e) {
				periodoId = null;
			}
		}

		int totalRegistros = atividadeDAO.contarTotal(busca, tipo, situacao, periodoId);
		int totalPaginas = (int) Math.ceil((double) totalRegistros / itensPorPagina);

		if (paginaAtual < 1) {
			paginaAtual = 1;
		} else if (totalPaginas > 0 && paginaAtual > totalPaginas) {
			paginaAtual = totalPaginas;
		}

		int offset = (paginaAtual - 1) * itensPorPagina;
		List<Atividade> atividades = atividadeDAO.filtrarPaginado(busca, tipo, situacao, periodoId, itensPorPagina,
				offset);

		StringBuilder urlPaginacao = new StringBuilder("/atividade?acao=").append(acaoAtual);
		if (busca != null && !busca.isEmpty()) {
			urlPaginacao.append("&busca=")
					.append(java.net.URLEncoder.encode(busca, java.nio.charset.StandardCharsets.UTF_8));
		}
		if (tipo != null && !tipo.isEmpty()) {
			urlPaginacao.append("&tipo=")
					.append(java.net.URLEncoder.encode(tipo, java.nio.charset.StandardCharsets.UTF_8));
		}
		if (situacao != null && !situacao.isEmpty()) {
			urlPaginacao.append("&situacao=")
					.append(java.net.URLEncoder.encode(situacao, java.nio.charset.StandardCharsets.UTF_8));
		}
		if (periodoId != null && periodoId > 0) {
			urlPaginacao.append("&periodoId=").append(periodoId);
		}

		request.setAttribute("listaAtividades", atividades);
		request.setAttribute("listaPeriodos", periodoLetivoDAO.listarTodos());
		request.setAttribute("busca", busca);
		request.setAttribute("tipo", tipo);
		request.setAttribute("situacao", situacao);
		request.setAttribute("periodoId", periodoId);
		request.setAttribute("paginaAtual", paginaAtual);
		request.setAttribute("totalPaginas", totalPaginas);
		request.setAttribute("urlPaginacao", urlPaginacao.toString());
	}
}
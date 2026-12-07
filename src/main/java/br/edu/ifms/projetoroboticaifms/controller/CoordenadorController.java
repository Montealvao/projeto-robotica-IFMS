package br.edu.ifms.projetoroboticaifms.controller;

import java.io.IOException;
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
import javax.servlet.http.HttpSession;
import javax.servlet.http.Part;

import br.edu.ifms.projetoroboticaifms.dao.AtividadeDAO;
import br.edu.ifms.projetoroboticaifms.dao.CoordenadorDAO;
import br.edu.ifms.projetoroboticaifms.model.Atividade;
import br.edu.ifms.projetoroboticaifms.model.Coordenador;
import br.edu.ifms.projetoroboticaifms.util.SenhaUtil;

@WebServlet("/coordenador")
@MultipartConfig
public class CoordenadorController extends HttpServlet {
	private static final long serialVersionUID = 1L;

	private CoordenadorDAO coordenadorDAO;
	private AtividadeDAO atividadeDAO;

	@Override
	public void init() throws ServletException {
		coordenadorDAO = new CoordenadorDAO();
		atividadeDAO = new AtividadeDAO();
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
			case "coordenador":
				listarCoordenadores(request, response);
				break;
			case "excluir":
				apagarCoordenador(request, response);
				break;
			case "inativar":
				alterarStatusCoordenador(request, response, false);
				break;
			case "reativar":
				alterarStatusCoordenador(request, response, true);
				break;
			case "admin-coordenador":
				manutencaoCoordenador(request, response);
				break;
			case "criar":
				criarCoordenador(request, response);
				break;
			case "salvar":
				gravarCoordenador(request, response);
				break;
			case "editar":
				editarCoordenador(request, response);
				break;
			case "detalhar":
				detalharCoordenador(request, response);
				break;
			case "painel":
				carregarPainelAdm(request, response);
				break;
			default:
				response.sendRedirect(homeUrl);
				break;
			}
		} catch (Exception ex) {
			throw new ServletException(ex);
		}
	}

	private void manutencaoCoordenador(HttpServletRequest request, HttpServletResponse response)
			throws SQLException, ServletException, IOException {

		carregarPaginaCoordenadores(request, "admin-coordenador", 10);

		RequestDispatcher dispatcher = request
				.getRequestDispatcher("/WEB-INF/admin/coordenador/manutencao-coordenador.jsp");
		dispatcher.forward(request, response);
	}

	private void carregarPainelAdm(HttpServletRequest request, HttpServletResponse response)
			throws SQLException, ServletException, IOException {
		request.getRequestDispatcher("/WEB-INF/admin/gerenciamento.jsp").forward(request, response);
	}

	private void listarCoordenadores(HttpServletRequest request, HttpServletResponse response)
			throws SQLException, ServletException, IOException {
		carregarPaginaCoordenadores(request, "coordenador", 6);

		RequestDispatcher dispatcher = request.getRequestDispatcher("/coordenador/index.jsp");
		dispatcher.forward(request, response);
	}

	private void alterarStatusCoordenador(HttpServletRequest request, HttpServletResponse response, boolean ativo)
			throws SQLException, IOException {
		long id = Long.parseLong(request.getParameter("id"));
		HttpSession sessao = request.getSession(false);
		Long coordenadorLogadoId = (sessao != null && sessao.getAttribute("coordenadorId") instanceof Long)
				? (Long) sessao.getAttribute("coordenadorId")
				: null;

		if (!ativo && coordenadorLogadoId != null && coordenadorLogadoId.equals(id)) {
			request.getSession().setAttribute("erro", "coordenador.msg.erro.autoInativacao");
			response.sendRedirect(request.getContextPath() + "/coordenador?acao=admin-coordenador");
			return;
		}

		coordenadorDAO.alterarStatus(id, ativo);
		request.getSession().setAttribute("mensagem",
				ativo ? "coordenador.msg.reativado" : "coordenador.msg.inativado");
		response.sendRedirect(request.getContextPath() + "/coordenador?acao=admin-coordenador");
	}

	private void apagarCoordenador(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {
		long id = Long.parseLong(request.getParameter("id"));

		Coordenador coordenador = new Coordenador();
		coordenador.setId(id);

		try {
			coordenadorDAO.excluir(coordenador);
			request.getSession().setAttribute("mensagem", "coordenador.msg.excluido");
		} catch (SQLException e) {
			if (isErroIntegridade(e)) {
				request.getSession().setAttribute("erro", "coordenador.msg.erro.integridade");
			} else {
				throw new ServletException("Não foi possível apagar o coordenador.", e);
			}
		}

		response.sendRedirect(request.getContextPath() + "/coordenador?acao=admin-coordenador");
	}

	private void criarCoordenador(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {

		RequestDispatcher dispatcher = request
				.getRequestDispatcher("/WEB-INF/admin/coordenador/formulario-coordenador.jsp");
		dispatcher.forward(request, response);
	}

	private void gravarCoordenador(HttpServletRequest request, HttpServletResponse response)
			throws SQLException, ServletException, IOException {
		String idStr = request.getParameter("id");
		String nome = request.getParameter("nome");
		String minibio = request.getParameter("minibio");
		String email = request.getParameter("email");
		String senhaInicial = request.getParameter("senha");
		String ativoParam = request.getParameter("ativo");

		boolean isEdicao = idStr != null && !idStr.trim().isEmpty();
		Long id = isEdicao ? Long.parseLong(idStr) : null;

		Coordenador novoCoordenador = new Coordenador();
		novoCoordenador.setId(id);
		novoCoordenador.setNome(nome != null ? nome.trim() : null);
		novoCoordenador.setMinibio(minibio);
		novoCoordenador.setEmail(email != null ? email.trim().toLowerCase() : null);
		novoCoordenador.setAtivo(ativoParam == null || "true".equalsIgnoreCase(ativoParam));

		if (novoCoordenador.getNome() == null || novoCoordenador.getNome().isBlank()) {
			voltarFormularioComErro(request, response, novoCoordenador, "coordenador.msg.nome.obrigatorio");
			return;
		}

		if (novoCoordenador.getEmail() == null || novoCoordenador.getEmail().isBlank()) {
			voltarFormularioComErro(request, response, novoCoordenador, "coordenador.msg.email.obrigatorio");
			return;
		}

		if (coordenadorDAO.existeEmail(novoCoordenador.getEmail(), id)) {
			voltarFormularioComErro(request, response, novoCoordenador, "coordenador.msg.email.duplicado");
			return;
		}

		if (!isEdicao) {
			if (!SenhaUtil.isSenhaValida(senhaInicial)) {
				voltarFormularioComErro(request, response, novoCoordenador, "coordenador.msg.senha.invalida");
				return;
			}
			novoCoordenador.setSenhaHash(SenhaUtil.gerarHash(senhaInicial));
		}

		Part filePart = request.getPart("foto");
		String caminhoParaBanco = null;

		if (filePart != null && filePart.getSize() > 0) {
			String fileName = java.nio.file.Paths.get(filePart.getSubmittedFileName()).getFileName().toString();

			java.io.File uploadDir = new java.io.File(getServletContext().getRealPath("/"), "uploads");
			if (!uploadDir.exists()) {
				uploadDir.mkdirs();
			}

			java.io.File arquivoDestino = new java.io.File(uploadDir, fileName);
			filePart.write(arquivoDestino.getAbsolutePath());

			caminhoParaBanco = "uploads/" + fileName;
		}

		String chaveMensagem;
		String chaveRedirecionamento;

		if (!isEdicao) {
			novoCoordenador.setFoto(caminhoParaBanco);
			try {
				coordenadorDAO.inserirCoordenador(novoCoordenador);
				chaveMensagem = "coordenador.msg.cadastrado";
				chaveRedirecionamento = "/coordenador?acao=criar";
			} catch (SQLException e) {
				throw new ServletException("Não foi possível gravar o coordenador.", e);
			}
		} else {
			try {
				Coordenador coordenadorAntigo = coordenadorDAO.buscarCoordenadorPorId(id);
				novoCoordenador.setFoto(caminhoParaBanco != null ? caminhoParaBanco : coordenadorAntigo.getFoto());
				if (ativoParam == null) {
					novoCoordenador.setAtivo(coordenadorAntigo.isAtivo());
				}

				HttpSession sessao = request.getSession(false);
				Long coordenadorLogadoId = (sessao != null && sessao.getAttribute("coordenadorId") instanceof Long)
						? (Long) sessao.getAttribute("coordenadorId")
						: null;
				if (!novoCoordenador.isAtivo() && coordenadorLogadoId != null && coordenadorLogadoId.equals(id)) {
					voltarFormularioComErro(request, response, novoCoordenador, "coordenador.msg.erro.autoInativacao");
					return;
				}

				coordenadorDAO.atualizarCoordenador(novoCoordenador);
				chaveMensagem = "coordenador.msg.atualizado";
				chaveRedirecionamento = "/coordenador?acao=admin-coordenador";
			} catch (SQLException e) {
				throw new ServletException("Não foi possível atualizar o coordenador.", e);
			}
		}

		request.getSession().setAttribute("mensagem", chaveMensagem);
		response.sendRedirect(request.getContextPath() + chaveRedirecionamento);
	}

	private void voltarFormularioComErro(HttpServletRequest request, HttpServletResponse response,
			Coordenador coordenador, String chaveErro) throws ServletException, IOException {
		request.setAttribute("erro", chaveErro);
		request.setAttribute("coordenador", coordenador);
		request.getRequestDispatcher("/WEB-INF/admin/coordenador/formulario-coordenador.jsp").forward(request,
				response);
	}

	private void editarCoordenador(HttpServletRequest request, HttpServletResponse response)
			throws SQLException, ServletException, IOException {
		long id = Long.parseLong(request.getParameter("id"));
		Coordenador coordenador = coordenadorDAO.buscarCoordenadorPorId(id);
		request.setAttribute("coordenador", coordenador);
		RequestDispatcher dispatcher = request
				.getRequestDispatcher("/WEB-INF/admin/coordenador/formulario-coordenador.jsp");
		dispatcher.forward(request, response);
	}

	private void detalharCoordenador(HttpServletRequest request, HttpServletResponse response)
			throws SQLException, ServletException, IOException {
		long id = Long.parseLong(request.getParameter("id"));

		Coordenador coordenador = coordenadorDAO.buscarCoordenadorPorId(id);
		List<Atividade> atividades = (coordenador != null) ? atividadeDAO.listarPorCoordenador(id) : new ArrayList<>();

		request.setAttribute("coordenador", coordenador);
		request.setAttribute("listaAtividades", atividades);

		RequestDispatcher dispatcher = request.getRequestDispatcher("/coordenador/coordenador-detalhe.jsp");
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
						|| msgLower.contains("fk_atividade_coordenador")) {
					return true;
				}
			}
			atual = atual.getCause();
		}
		return false;
	}

	private void carregarPaginaCoordenadores(HttpServletRequest request, String acaoAtual, int itensPorPagina)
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

		Long periodoId = null;
		String periodoParam = request.getParameter("periodoId");
		if (periodoParam != null && !periodoParam.isBlank()) {
			try {
				periodoId = Long.parseLong(periodoParam);
			} catch (NumberFormatException e) {
				periodoId = null;
			}
		}

		int totalRegistros = coordenadorDAO.contarTotal(busca, periodoId);
		int totalPaginas = (int) Math.ceil((double) totalRegistros / itensPorPagina);

		if (paginaAtual < 1) {
			paginaAtual = 1;
		} else if (totalPaginas > 0 && paginaAtual > totalPaginas) {
			paginaAtual = totalPaginas;
		}

		int offset = (paginaAtual - 1) * itensPorPagina;
		List<Coordenador> coordenadores = coordenadorDAO.filtrarPaginado(busca, periodoId, itensPorPagina, offset);

		StringBuilder urlPaginacao = new StringBuilder("/coordenador?acao=").append(acaoAtual);
		if (busca != null && !busca.isEmpty()) {
			urlPaginacao.append("&busca=")
					.append(java.net.URLEncoder.encode(busca, java.nio.charset.StandardCharsets.UTF_8));
		}
		if (periodoId != null && periodoId > 0) {
			urlPaginacao.append("&periodoId=").append(periodoId);
		}

		request.setAttribute("listaCoordenadores", coordenadores);
		request.setAttribute("busca", busca);
		request.setAttribute("periodoId", periodoId);
		request.setAttribute("paginaAtual", paginaAtual);
		request.setAttribute("totalPaginas", totalPaginas);
		request.setAttribute("urlPaginacao", urlPaginacao.toString());
	}
}
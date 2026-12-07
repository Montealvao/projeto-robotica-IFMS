package br.edu.ifms.projetoroboticaifms.controller;

import br.edu.ifms.projetoroboticaifms.dao.CoordenadorDAO;
import br.edu.ifms.projetoroboticaifms.dao.EstudanteDAO;
import br.edu.ifms.projetoroboticaifms.dao.TokenRedefinicaoDAO;
import br.edu.ifms.projetoroboticaifms.model.Coordenador;
import br.edu.ifms.projetoroboticaifms.model.Estudante;
import br.edu.ifms.projetoroboticaifms.model.TokenRedefinicao;
import br.edu.ifms.projetoroboticaifms.util.EmailUtil;
import br.edu.ifms.projetoroboticaifms.util.SenhaUtil;
import java.io.IOException;
import java.security.SecureRandom;
import java.sql.SQLException;
import java.sql.Timestamp;
import java.time.Instant;
import java.time.temporal.ChronoUnit;
import java.util.Base64;
import javax.mail.MessagingException;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

@WebServlet("/alterar-senha")
public class AlterarSenhaController extends HttpServlet {
	private static final long serialVersionUID = 1L;
	private static final SecureRandom SECURE_RANDOM = new SecureRandom();

	private CoordenadorDAO coordenadorDAO;
	private EstudanteDAO estudanteDAO;
	private TokenRedefinicaoDAO tokenDAO;

	@Override
	public void init() {
		coordenadorDAO = new CoordenadorDAO();
		estudanteDAO = new EstudanteDAO();
		tokenDAO = new TokenRedefinicaoDAO();
	}

	@Override
	protected void doGet(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {
		response.setHeader("Cache-Control", "no-store");

		String tokenParam = request.getParameter("token");
		if (tokenParam != null && !tokenParam.isBlank()) {
			try {
				TokenRedefinicao tokenValido = tokenDAO.buscarValidoPorToken(tokenParam);
				if (tokenValido != null) {
					request.setAttribute("modoRedefinicao", true);
					request.setAttribute("tokenValidado", tokenValido.getToken());
				} else {
					request.setAttribute("erroSenha", "senha.msg.token.invalido");
					request.setAttribute("abaAtiva", "esqueci");
				}
			} catch (SQLException e) {
				throw new ServletException("Erro ao validar token de redefinição.", e);
			}
		}

		request.getRequestDispatcher("/publico/alterar-senha.jsp").forward(request, response);
	}

	@Override
	protected void doPost(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {
		request.setCharacterEncoding("UTF-8");
		response.setHeader("Cache-Control", "no-store");

		String acao = request.getParameter("acao");
		if (acao == null) {
			response.sendRedirect(request.getContextPath() + "/alterar-senha");
			return;
		}

		try {
			switch (acao) {
			case "alterar":
				processarAlteracaoDireta(request, response);
				break;
			case "esqueci":
				processarSolicitacaoLink(request, response);
				break;
			case "redefinir":
				processarRedefinicaoComToken(request, response);
				break;
			default:
				response.sendRedirect(request.getContextPath() + "/alterar-senha");
				break;
			}
		} catch (SQLException e) {
			throw new ServletException("Erro ao processar gerenciamento de senha.", e);
		}
	}

	private void processarAlteracaoDireta(HttpServletRequest request, HttpServletResponse response)
			throws SQLException, ServletException, IOException {
		String email = request.getParameter("email");
		String senhaAtual = request.getParameter("senhaAtual");
		String novaSenha = request.getParameter("novaSenha");
		String confirmarSenha = request.getParameter("confirmarSenha");

		request.setAttribute("abaAtiva", "alterar");
		request.setAttribute("emailInformado", email != null ? email.trim() : "");

		if (email == null || email.isBlank() || senhaAtual == null || senhaAtual.isEmpty() || novaSenha == null
				|| confirmarSenha == null) {
			encaminharErro(request, response, "senha.msg.campos.obrigatorios");
			return;
		}

		if (!novaSenha.equals(confirmarSenha)) {
			encaminharErro(request, response, "senha.msg.confirmacao.diferente");
			return;
		}

		if (!isNovaSenhaValida(novaSenha)) {
			encaminharErro(request, response, "senha.msg.requisitos");
			return;
		}

		Coordenador coord = coordenadorDAO.buscarPorEmail(email);
		if (coord != null && coord.isAtivo() && SenhaUtil.verificar(senhaAtual, coord.getSenhaHash())) {
			if (SenhaUtil.verificar(novaSenha, coord.getSenhaHash())) {
				encaminharErro(request, response, "senha.msg.igual.anterior");
				return;
			}
			coordenadorDAO.atualizarSenha(coord.getId(), SenhaUtil.gerarHash(novaSenha));
			request.setAttribute("sucessoSenha", "senha.msg.alterada.sucesso");
			request.getRequestDispatcher("/publico/alterar-senha.jsp").forward(request, response);
			return;
		}

		Estudante est = estudanteDAO.buscarPorEmail(email);
		if (est != null && est.isAtivo() && SenhaUtil.verificar(senhaAtual, est.getSenhaHash())) {
			if (SenhaUtil.verificar(novaSenha, est.getSenhaHash())) {
				encaminharErro(request, response, "senha.msg.igual.anterior");
				return;
			}
			estudanteDAO.atualizarSenha(est.getId(), SenhaUtil.gerarHash(novaSenha));
			request.setAttribute("sucessoSenha", "senha.msg.alterada.sucesso");
			request.getRequestDispatcher("/publico/alterar-senha.jsp").forward(request, response);
			return;
		}

		encaminharErro(request, response, "senha.msg.atual.invalida");
	}

	private void processarSolicitacaoLink(HttpServletRequest request, HttpServletResponse response)
			throws SQLException, ServletException, IOException {
		String email = request.getParameter("email");
		request.setAttribute("abaAtiva", "esqueci");

		if (email == null || email.isBlank()) {
			encaminharErro(request, response, "senha.msg.email.obrigatorio");
			return;
		}

		String emailNormalizado = email.trim().toLowerCase();
		String tipoUsuario = null;
		String nomeDestinatario = null;

		Coordenador coord = coordenadorDAO.buscarPorEmail(emailNormalizado);
		if (coord != null && coord.isAtivo()) {
			tipoUsuario = "COORDENADOR";
			nomeDestinatario = coord.getNome();
		} else {
			Estudante est = estudanteDAO.buscarPorEmail(emailNormalizado);
			if (est != null && est.isAtivo()) {
				tipoUsuario = "ESTUDANTE";
				nomeDestinatario = est.getNome();
			}
		}

		if (tipoUsuario != null) {
			tokenDAO.invalidarTokensAnteriores(emailNormalizado);

			String tokenGerado = gerarTokenSeguro();
			TokenRedefinicao novoToken = new TokenRedefinicao();
			novoToken.setEmail(emailNormalizado);
			novoToken.setTipoUsuario(tipoUsuario);
			novoToken.setToken(tokenGerado);
			novoToken.setExpiraEm(Timestamp.from(Instant.now().plus(30, ChronoUnit.MINUTES)));
			tokenDAO.inserir(novoToken);

			String urlBase = request.getScheme() + "://" + request.getServerName() + ":" + request.getServerPort()
					+ request.getContextPath();
			String link = urlBase + "/alterar-senha?token=" + tokenGerado;

			try {
				EmailUtil.enviarLinkRedefinicao(emailNormalizado, nomeDestinatario, link);
			} catch (MessagingException e) {
				System.out.println("====================================================================");
				System.out.println("[AVISO SMTP] Servidor de e-mail indisponível (" + e.getMessage() + ").");
				System.out.println("Destinatário: " + nomeDestinatario + " <" + emailNormalizado + ">");
				System.out.println("Link de redefinição (uso único): " + link);
				System.out.println("====================================================================");
			}
		}

		// Mensagem genérica por segurança: não revela se o e-mail existe ou não no banco
		request.setAttribute("sucessoSenha", "senha.msg.link.enviado");
		request.getRequestDispatcher("/publico/alterar-senha.jsp").forward(request, response);
	}

	private void processarRedefinicaoComToken(HttpServletRequest request, HttpServletResponse response)
			throws SQLException, ServletException, IOException {
		String tokenParam = request.getParameter("token");
		String novaSenha = request.getParameter("novaSenha");
		String confirmarSenha = request.getParameter("confirmarSenha");

		TokenRedefinicao tokenObj = tokenDAO.buscarValidoPorToken(tokenParam);
		if (tokenObj == null) {
			request.setAttribute("abaAtiva", "esqueci");
			encaminharErro(request, response, "senha.msg.token.invalido");
			return;
		}

		request.setAttribute("modoRedefinicao", true);
		request.setAttribute("tokenValidado", tokenObj.getToken());

		if (novaSenha == null || confirmarSenha == null || !novaSenha.equals(confirmarSenha)) {
			encaminharErro(request, response, "senha.msg.confirmacao.diferente");
			return;
		}

		if (!isNovaSenhaValida(novaSenha)) {
			encaminharErro(request, response, "senha.msg.requisitos");
			return;
		}

		String novoHash = SenhaUtil.gerarHash(novaSenha);
		boolean atualizado = false;

		if ("COORDENADOR".equals(tokenObj.getTipoUsuario())) {
			Coordenador coord = coordenadorDAO.buscarPorEmail(tokenObj.getEmail());
			if (coord != null && coord.isAtivo()) {
				if (SenhaUtil.verificar(novaSenha, coord.getSenhaHash())) {
					encaminharErro(request, response, "senha.msg.igual.anterior");
					return;
				}
				coordenadorDAO.atualizarSenha(coord.getId(), novoHash);
				atualizado = true;
			}
		} else if ("ESTUDANTE".equals(tokenObj.getTipoUsuario())) {
			Estudante est = estudanteDAO.buscarPorEmail(tokenObj.getEmail());
			if (est != null && est.isAtivo()) {
				if (SenhaUtil.verificar(novaSenha, est.getSenhaHash())) {
					encaminharErro(request, response, "senha.msg.igual.anterior");
					return;
				}
				estudanteDAO.atualizarSenha(est.getId(), novoHash);
				atualizado = true;
			}
		}

		if (!atualizado) {
			request.setAttribute("modoRedefinicao", false);
			request.setAttribute("abaAtiva", "esqueci");
			encaminharErro(request, response, "senha.msg.conta.inativa");
			return;
		}

		tokenDAO.marcarComoUsado(tokenObj.getId());

		request.removeAttribute("modoRedefinicao");
		request.setAttribute("sucessoSenha", "senha.msg.redefinida.sucesso");
		request.getRequestDispatcher("/publico/alterar-senha.jsp").forward(request, response);
	}

	private boolean isNovaSenhaValida(String senha) {
		return SenhaUtil.isSenhaValida(senha);
	}

	private String gerarTokenSeguro() {
		byte[] bytes = new byte[32];
		SECURE_RANDOM.nextBytes(bytes);
		return Base64.getUrlEncoder().withoutPadding().encodeToString(bytes);
	}

	private void encaminharErro(HttpServletRequest request, HttpServletResponse response, String chaveErro)
			throws ServletException, IOException {
		request.setAttribute("erroSenha", chaveErro);
		request.getRequestDispatcher("/publico/alterar-senha.jsp").forward(request, response);
	}
}
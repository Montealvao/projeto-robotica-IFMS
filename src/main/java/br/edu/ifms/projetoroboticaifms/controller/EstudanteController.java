package br.edu.ifms.projetoroboticaifms.controller;

import java.io.IOException;
import java.sql.SQLException;
import java.util.List;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.MultipartConfig;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.Part;

import br.edu.ifms.projetoroboticaifms.dao.EstudanteDAO;
import br.edu.ifms.projetoroboticaifms.dao.ParticipacaoDAO;
import br.edu.ifms.projetoroboticaifms.dao.PeriodoLetivoDAO;
import br.edu.ifms.projetoroboticaifms.model.Estudante;
import br.edu.ifms.projetoroboticaifms.model.Participacao;
import br.edu.ifms.projetoroboticaifms.model.PeriodoLetivo;
import br.edu.ifms.projetoroboticaifms.util.SenhaUtil;

@WebServlet("/estudante")
@MultipartConfig
public class EstudanteController extends HttpServlet {
  private static final long serialVersionUID = 1L;

  private EstudanteDAO estudanteDAO;
  private ParticipacaoDAO participacaoDAO;
  private PeriodoLetivoDAO periodoLetivoDAO;

  @Override
  public void init() throws ServletException {
    estudanteDAO = new EstudanteDAO();
    participacaoDAO = new ParticipacaoDAO();
    periodoLetivoDAO = new PeriodoLetivoDAO();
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
        case "estudante":
          listarEstudantes(request, response);
          break;
        case "excluir":
          apagarEstudante(request, response);
          break;
        case "inativar":
          alterarStatusEstudante(request, response, false);
          break;
        case "reativar":
          alterarStatusEstudante(request, response, true);
          break;
        case "admin-estudante":
          manutencaoEstudante(request, response);
          break;
        case "criar":
          criarEstudante(request, response);
          break;
        case "salvar":
          gravarEstudante(request, response);
          break;
        case "editar":
          editarEstudante(request, response);
          break;
        case "detalhar":
          detalharEstudante(request, response);
          break;
        default:
          response.sendRedirect(homeUrl);
          break;
      }
    } catch (Exception ex) {
      throw new ServletException(ex);
    }
  }

  private void manutencaoEstudante(HttpServletRequest request, HttpServletResponse response)
      throws SQLException, ServletException, IOException {

    carregarPaginaEstudantes(request, "admin-estudante", 10);

    RequestDispatcher dispatcher =
        request.getRequestDispatcher("/WEB-INF/admin/estudante/manutencao-estudante.jsp");
    dispatcher.forward(request, response);
  }

  private void listarEstudantes(HttpServletRequest request, HttpServletResponse response)
      throws SQLException, ServletException, IOException {

    carregarPaginaEstudantes(request, "estudante", 6);

    RequestDispatcher dispatcher = request.getRequestDispatcher("/estudante/index.jsp");
    dispatcher.forward(request, response);
  }

  private void alterarStatusEstudante(
      HttpServletRequest request, HttpServletResponse response, boolean ativo)
      throws SQLException, IOException {
    long id = Long.parseLong(request.getParameter("id"));
    estudanteDAO.alterarStatus(id, ativo);

    request
        .getSession()
        .setAttribute(
            "mensagem", ativo ? "estudante.msg.reativado" : "estudante.msg.inativado");
    response.sendRedirect(request.getContextPath() + "/estudante?acao=admin-estudante");
  }

  private void apagarEstudante(HttpServletRequest request, HttpServletResponse response)
      throws IOException {

    try {
      long id = Long.parseLong(request.getParameter("id"));

      Estudante estudante = new Estudante();
      estudante.setId(id);

      estudanteDAO.excluir(estudante);

      request.getSession().setAttribute("mensagem", "estudante.msg.excluido");

      String pathListagem = request.getContextPath() + "/estudante?acao=admin-estudante";
      response.sendRedirect(pathListagem);

    } catch (SQLException e) {
      getServletContext().log("Erro ao apagar estudante", e);

      response.sendError(
          HttpServletResponse.SC_INTERNAL_SERVER_ERROR, "Não foi possível apagar o estudante.");
    }
  }

  private void criarEstudante(HttpServletRequest request, HttpServletResponse response)
      throws ServletException, IOException {

    RequestDispatcher dispatcher =
        request.getRequestDispatcher("/WEB-INF/admin/estudante/formulario-estudante.jsp");

    dispatcher.forward(request, response);
  }

  private void gravarEstudante(HttpServletRequest request, HttpServletResponse response)
      throws SQLException, ServletException, IOException {
    String idStr = request.getParameter("id");
    String nome = request.getParameter("nome");
    String minibio = request.getParameter("minibio");
    String email = request.getParameter("email");
    String senhaInicial = request.getParameter("senha");
    String ativoParam = request.getParameter("ativo");

    boolean isEdicao = idStr != null && !idStr.trim().isEmpty();
    Long id = isEdicao ? Long.parseLong(idStr) : null;

    Estudante novoEstudante = new Estudante();
    novoEstudante.setId(id);
    novoEstudante.setNome(nome != null ? nome.trim() : null);
    novoEstudante.setMinibio(minibio);
    novoEstudante.setEmail(email != null ? email.trim().toLowerCase() : null);
    novoEstudante.setAtivo(ativoParam == null || "true".equalsIgnoreCase(ativoParam));

    // Validação de e-mail obrigatório e único
    if (novoEstudante.getEmail() == null || novoEstudante.getEmail().isBlank()) {
      voltarFormularioComErro(request, response, novoEstudante, "estudante.msg.email.obrigatorio");
      return;
    }

    if (estudanteDAO.existeEmail(novoEstudante.getEmail(), id)) {
      voltarFormularioComErro(request, response, novoEstudante, "estudante.msg.email.duplicado");
      return;
    }

    if (!isEdicao) {
    	  if (!SenhaUtil.isSenhaValida(senhaInicial)) {
    	    voltarFormularioComErro(request, response, novoEstudante, "estudante.msg.senha.invalida");
    	    return;
    	  }
    	  novoEstudante.setSenhaHash(SenhaUtil.gerarHash(senhaInicial));
    	}

    Part filePart = request.getPart("foto");
    String caminhoParaBanco = null;

    if (filePart != null && filePart.getSize() > 0) {
      String fileName =
          java.nio.file.Paths.get(filePart.getSubmittedFileName()).getFileName().toString();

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
      novoEstudante.setFoto(caminhoParaBanco);
      try {
        estudanteDAO.inserirEstudante(novoEstudante);
        chaveMensagem = "estudante.msg.cadastrado";
        chaveRedirecionamento = "/estudante?acao=criar";
      } catch (SQLException e) {
        throw new ServletException("Não foi possível gravar o estudante.", e);
      }
    } else {
      try {
        Estudante estudanteAntigo = estudanteDAO.buscarEstudantePorId(id);
        novoEstudante.setFoto(
            caminhoParaBanco != null ? caminhoParaBanco : estudanteAntigo.getFoto());
        if (ativoParam == null) {
          novoEstudante.setAtivo(estudanteAntigo.isAtivo());
        }

        estudanteDAO.atualizarEstudante(novoEstudante);
        chaveMensagem = "estudante.msg.atualizado";
        chaveRedirecionamento = "/estudante?acao=admin-estudante";
      } catch (SQLException e) {
        throw new ServletException("Não foi possível atualizar o estudante.", e);
      }
    }

    request.getSession().setAttribute("mensagem", chaveMensagem);
    response.sendRedirect(request.getContextPath() + chaveRedirecionamento);
  }

  private void voltarFormularioComErro(
      HttpServletRequest request,
      HttpServletResponse response,
      Estudante estudante,
      String chaveErro)
      throws ServletException, IOException {
    request.setAttribute("erro", chaveErro);
    request.setAttribute("estudante", estudante);
    request
        .getRequestDispatcher("/WEB-INF/admin/estudante/formulario-estudante.jsp")
        .forward(request, response);
  }

  private void editarEstudante(HttpServletRequest request, HttpServletResponse response)
      throws SQLException, ServletException, IOException {
    long id = Long.parseLong(request.getParameter("id"));
    Estudante estudante = estudanteDAO.buscarEstudantePorId(id);
    request.setAttribute("estudante", estudante);
    RequestDispatcher dispatcher =
        request.getRequestDispatcher("/WEB-INF/admin/estudante/formulario-estudante.jsp");
    dispatcher.forward(request, response);
  }

  private void detalharEstudante(HttpServletRequest request, HttpServletResponse response)
      throws SQLException, ServletException, IOException {
    long id = Long.parseLong(request.getParameter("id"));

    Estudante estudante = estudanteDAO.buscarEstudantePorId(id);
    List<Participacao> participacoes =
        (estudante != null) ? participacaoDAO.listarPorEstudante(id) : List.of();

    request.setAttribute("estudante", estudante);
    request.setAttribute("listaParticipacoes", participacoes);

    RequestDispatcher dispatcher =
        request.getRequestDispatcher("/estudante/estudante-detalhe.jsp");
    dispatcher.forward(request, response);
  }

  private void carregarPaginaEstudantes(
      HttpServletRequest request, String acaoAtual, int itensPorPagina) throws SQLException {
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

    int totalRegistros = estudanteDAO.contarTotal(busca, periodoId);
    int totalPaginas = (int) Math.ceil((double) totalRegistros / itensPorPagina);

    if (paginaAtual < 1) {
      paginaAtual = 1;
    } else if (totalPaginas > 0 && paginaAtual > totalPaginas) {
      paginaAtual = totalPaginas;
    }

    int offset = (paginaAtual - 1) * itensPorPagina;
    List<Estudante> estudantes =
        estudanteDAO.filtrarPaginado(busca, periodoId, itensPorPagina, offset);

    StringBuilder urlPaginacao = new StringBuilder("/estudante?acao=").append(acaoAtual);
    if (busca != null && !busca.isEmpty()) {
      urlPaginacao
          .append("&busca=")
          .append(java.net.URLEncoder.encode(busca, java.nio.charset.StandardCharsets.UTF_8));
    }
    if (periodoId != null && periodoId > 0) {
      urlPaginacao.append("&periodoId=").append(periodoId);
    }

    List<PeriodoLetivo> periodos = periodoLetivoDAO.listarTodos();

    request.setAttribute("listaEstudantes", estudantes);
    request.setAttribute("listaPeriodos", periodos);
    request.setAttribute("busca", busca);
    request.setAttribute("periodoId", periodoId);
    request.setAttribute("paginaAtual", paginaAtual);
    request.setAttribute("totalPaginas", totalPaginas);
    request.setAttribute("urlPaginacao", urlPaginacao.toString());
  }
}
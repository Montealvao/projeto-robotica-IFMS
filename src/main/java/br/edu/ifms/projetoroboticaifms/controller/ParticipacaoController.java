package br.edu.ifms.projetoroboticaifms.controller;

import java.io.IOException;
import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;
import java.sql.SQLException;
import java.util.List;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import br.edu.ifms.projetoroboticaifms.dao.AtividadeDAO;
import br.edu.ifms.projetoroboticaifms.dao.EstudanteDAO;
import br.edu.ifms.projetoroboticaifms.dao.ParticipacaoDAO;
import br.edu.ifms.projetoroboticaifms.dao.PeriodoLetivoDAO;
import br.edu.ifms.projetoroboticaifms.model.Participacao;

@WebServlet("/participacao")
public class ParticipacaoController extends HttpServlet {
  private static final long serialVersionUID = 1L;

  private ParticipacaoDAO participacaoDAO;
  private EstudanteDAO estudanteDAO;
  private AtividadeDAO atividadeDAO;
  private PeriodoLetivoDAO periodoLetivoDAO;

  @Override
  public void init() throws ServletException {
    participacaoDAO = new ParticipacaoDAO();
    estudanteDAO = new EstudanteDAO();
    atividadeDAO = new AtividadeDAO();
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
        case "participacao":
          listarParticipacoes(request, response);
          break;
        case "excluir":
          apagarParticipacao(request, response);
          break;
        case "admin-participacao":
          manutencaoParticipacao(request, response);
          break;
        case "criar":
          criarParticipacao(request, response);
          break;
        case "salvar":
          gravarParticipacao(request, response);
          break;
        case "editar":
          editarParticipacao(request, response);
          break;
        default:
          response.sendRedirect(homeUrl);
          break;
      }
    } catch (Exception ex) {
      throw new ServletException(ex);
    }
  }

  private void listarParticipacoes(HttpServletRequest request, HttpServletResponse response)
      throws SQLException, ServletException, IOException {
    carregarPaginaParticipacoes(request, "participacao", 6);

    RequestDispatcher dispatcher =
        request.getRequestDispatcher("/participacao/index.jsp");
    dispatcher.forward(request, response);
  }

  private void manutencaoParticipacao(HttpServletRequest request, HttpServletResponse response)
      throws SQLException, ServletException, IOException {
    carregarPaginaParticipacoes(request, "admin-participacao", 10);

    RequestDispatcher dispatcher =
        request.getRequestDispatcher("/WEB-INF/admin/participacao/manutencao-participacao.jsp");
    dispatcher.forward(request, response);
  }

  private void criarParticipacao(HttpServletRequest request, HttpServletResponse response)
      throws SQLException, ServletException, IOException {
    Participacao participacao = new Participacao();

    String atividadeIdParam = request.getParameter("atividadeId");
    if (atividadeIdParam != null && !atividadeIdParam.isBlank()) {
      try {
        participacao.setAtividadeId(Long.parseLong(atividadeIdParam));
      } catch (NumberFormatException ignored) {
      }
    }

    String estudanteIdParam = request.getParameter("estudanteId");
    if (estudanteIdParam != null && !estudanteIdParam.isBlank()) {
      try {
        participacao.setEstudanteId(Long.parseLong(estudanteIdParam));
      } catch (NumberFormatException ignored) {
      }
    }

    request.setAttribute("participacao", participacao);
    request.setAttribute("modoEdicao", false);
    carregarDadosFormulario(request);

    RequestDispatcher dispatcher =
        request.getRequestDispatcher("/WEB-INF/admin/participacao/formulario-participacao.jsp");
    dispatcher.forward(request, response);
  }

  private void editarParticipacao(HttpServletRequest request, HttpServletResponse response)
      throws SQLException, ServletException, IOException {
    long estudanteId = Long.parseLong(request.getParameter("estudanteId"));
    long atividadeId = Long.parseLong(request.getParameter("atividadeId"));

    Participacao participacao = participacaoDAO.buscarPorIds(estudanteId, atividadeId);

    request.setAttribute("participacao", participacao);
    request.setAttribute("modoEdicao", true);
    carregarDadosFormulario(request);

    RequestDispatcher dispatcher =
        request.getRequestDispatcher("/WEB-INF/admin/participacao/formulario-participacao.jsp");
    dispatcher.forward(request, response);
  }

  private void gravarParticipacao(HttpServletRequest request, HttpServletResponse response)
      throws SQLException, ServletException, IOException {
    String estudanteIdStr = request.getParameter("estudanteId");
    String atividadeIdStr = request.getParameter("atividadeId");
    String funcao = request.getParameter("funcao");
    String descricaoContribuicao = request.getParameter("descricaoContribuicao");
    boolean modoEdicao = "true".equals(request.getParameter("edicao"));

    Long estudanteId =
        (estudanteIdStr != null && !estudanteIdStr.isBlank())
            ? Long.parseLong(estudanteIdStr)
            : null;
    Long atividadeId =
        (atividadeIdStr != null && !atividadeIdStr.isBlank())
            ? Long.parseLong(atividadeIdStr)
            : null;

    Participacao participacao =
        new Participacao(estudanteId, atividadeId, funcao, descricaoContribuicao);

    if (estudanteId == null || estudanteId <= 0 || atividadeId == null || atividadeId <= 0) {
      request.setAttribute("erro", "participacao.msg.campos.obrigatorios");
      request.setAttribute("participacao", participacao);
      request.setAttribute("modoEdicao", modoEdicao);
      carregarDadosFormulario(request);
      request
          .getRequestDispatcher("/WEB-INF/admin/participacao/formulario-participacao.jsp")
          .forward(request, response);
      return;
    }

    if (!modoEdicao && participacaoDAO.existeParticipacao(estudanteId, atividadeId)) {
      request.setAttribute("erro", "participacao.msg.duplicada");
      request.setAttribute("participacao", participacao);
      request.setAttribute("modoEdicao", false);
      carregarDadosFormulario(request);
      request
          .getRequestDispatcher("/WEB-INF/admin/participacao/formulario-participacao.jsp")
          .forward(request, response);
      return;
    }

    String chaveMensagem;
    String chaveRedirecionamento;

    if (!modoEdicao) {
      participacaoDAO.inserir(participacao);
      chaveMensagem = "participacao.msg.cadastrada";
      chaveRedirecionamento = "/participacao?acao=criar";
    } else {
      participacaoDAO.atualizar(participacao);
      chaveMensagem = "participacao.msg.atualizada";
      chaveRedirecionamento = "/participacao?acao=admin-participacao";
    }

    request.getSession().setAttribute("mensagem", chaveMensagem);
    response.sendRedirect(request.getContextPath() + chaveRedirecionamento);
  }

  private void apagarParticipacao(HttpServletRequest request, HttpServletResponse response)
      throws SQLException, IOException {
    long estudanteId = Long.parseLong(request.getParameter("estudanteId"));
    long atividadeId = Long.parseLong(request.getParameter("atividadeId"));

    participacaoDAO.excluir(estudanteId, atividadeId);

    request.getSession().setAttribute("mensagem", "participacao.msg.excluida");
    response.sendRedirect(request.getContextPath() + "/participacao?acao=admin-participacao");
  }

  private void carregarDadosFormulario(HttpServletRequest request) throws SQLException {
    request.setAttribute("listaEstudantes", estudanteDAO.filtrarPaginado(null, null, 1000, 0));
    request.setAttribute("listaAtividades", atividadeDAO.listarTodosAtividades());
  }

  private void carregarPaginaParticipacoes(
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

    int totalRegistros = participacaoDAO.contarTotal(busca, periodoId);
    int totalPaginas = (int) Math.ceil((double) totalRegistros / itensPorPagina);

    if (paginaAtual < 1) {
      paginaAtual = 1;
    } else if (totalPaginas > 0 && paginaAtual > totalPaginas) {
      paginaAtual = totalPaginas;
    }

    int offset = (paginaAtual - 1) * itensPorPagina;
    List<Participacao> participacoes =
        participacaoDAO.filtrarPaginado(busca, periodoId, itensPorPagina, offset);

    StringBuilder urlPaginacao = new StringBuilder("/participacao?acao=").append(acaoAtual);
    if (busca != null && !busca.isEmpty()) {
      urlPaginacao
          .append("&busca=")
          .append(URLEncoder.encode(busca, StandardCharsets.UTF_8));
    }
    if (periodoId != null && periodoId > 0) {
      urlPaginacao.append("&periodoId=").append(periodoId);
    }

    request.setAttribute("listaParticipacoes", participacoes);
    request.setAttribute("listaPeriodos", periodoLetivoDAO.listarTodos());
    request.setAttribute("busca", busca);
    request.setAttribute("periodoId", periodoId);
    request.setAttribute("paginaAtual", paginaAtual);
    request.setAttribute("totalPaginas", totalPaginas);
    request.setAttribute("urlPaginacao", urlPaginacao.toString());
  }
}
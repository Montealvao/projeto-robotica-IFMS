package br.edu.ifms.projetoroboticaifms.controller;

import java.io.IOException;
import java.sql.Date;
import java.sql.SQLException;
import java.util.List;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.MultipartConfig;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import br.edu.ifms.projetoroboticaifms.dao.AtividadeDAO;
import br.edu.ifms.projetoroboticaifms.dao.CoordenadorDAO;
import br.edu.ifms.projetoroboticaifms.model.Atividade;
import br.edu.ifms.projetoroboticaifms.model.Coordenador;

@WebServlet("/atividade")
@MultipartConfig
public class AtividadeController extends HttpServlet {
  private static final long serialVersionUID = 1L;

  private AtividadeDAO atividadeDAO;
  private CoordenadorDAO coordenadorDAO;

  @Override
  public void init() throws ServletException {
    atividadeDAO = new AtividadeDAO();
    coordenadorDAO = new CoordenadorDAO();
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

    // Carrega 10 por página e monta os links da paginação com acao=admin-atividade
    carregarPaginaAtividades(request, "admin-atividade", 10);

    String path = request.getServletPath() + "/manutencao-atividade.jsp";
    RequestDispatcher dispatcher = request.getRequestDispatcher(path);
    dispatcher.forward(request, response);
  }

  private void listarAtividades(HttpServletRequest request, HttpServletResponse response)
      throws SQLException, ServletException, IOException {

	  System.out.println("CHEGUEI NO listarAtividades()");
    // Carrega 6 por página e monta os links da paginação com acao=atividade
    carregarPaginaAtividades(request, "atividade", 6);

    String path = request.getServletPath() + "/index.jsp";
    RequestDispatcher dispatcher = request.getRequestDispatcher(path);
    dispatcher.forward(request, response);
  }

  private void apagarAtividade(HttpServletRequest request, HttpServletResponse response)
      throws IOException {

    try {
      long id = Long.parseLong(request.getParameter("id"));

      Atividade atividade = new Atividade();
      atividade.setId(id);

      atividadeDAO.excluir(atividade);

      request.getSession().setAttribute("mensagemSucesso", "Atividade excluída com sucesso!");

      String pathListagem = request.getContextPath() + "/atividade?acao=admin-atividade";
      response.sendRedirect(pathListagem);

    } catch (SQLException e) {
      getServletContext().log("Erro ao apagar atividade", e);

      response.sendError(
          HttpServletResponse.SC_INTERNAL_SERVER_ERROR, "Não foi possível apagar a atividade.");
    }
  }

  private void criarAtividade(HttpServletRequest request, HttpServletResponse response)
      throws SQLException, ServletException, IOException {

    carregarCoordenadores(request);

    RequestDispatcher dispatcher =
        request.getRequestDispatcher("/atividade/formulario-atividade.jsp");
    dispatcher.forward(request, response);
  }

  private void gravarAtividade(HttpServletRequest request, HttpServletResponse response)
      throws ServletException, IOException {
    String idStr = request.getParameter("id");
    String titulo = request.getParameter("titulo");
    String tipo = request.getParameter("tipo");
    String descricao = request.getParameter("descricao");
    String dataInicioStr = request.getParameter("dataInicio");
    String dataFimStr = request.getParameter("dataFim");
    String situacao = request.getParameter("situacao");
    String coordenadorIdStr = request.getParameter("coordenadorId");

    Date dataInicio =
        (dataInicioStr != null && !dataInicioStr.isBlank()) ? Date.valueOf(dataInicioStr) : null;
    Date dataFim =
        (dataFimStr != null && !dataFimStr.isBlank()) ? Date.valueOf(dataFimStr) : null;
    long coordenadorId =
        (coordenadorIdStr != null && !coordenadorIdStr.isBlank())
            ? Long.parseLong(coordenadorIdStr)
            : 0L;

    Atividade atividade =
        new Atividade(titulo, tipo, descricao, dataInicio, dataFim, situacao, coordenadorId);

    String chaveMensagem;
    String chaveRedirecionamento;

    if (idStr == null || idStr.trim().isEmpty()) {
      try {
        Atividade atividadeGravada = atividadeDAO.inserirAtividade(atividade);
        System.out.println("Atividade gravada com sucesso! ID: " + atividadeGravada.getId());
        chaveMensagem = "atividade.mensagem.cadastroSucesso";
        chaveRedirecionamento = "/atividade?acao=criar";
      } catch (SQLException e) {
        throw new ServletException("Não foi possível gravar a atividade.", e);
      }
    } else {
      long id = Long.parseLong(idStr);
      atividade.setId(id);
      try {
        atividadeDAO.atualizarAtividade(atividade);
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
    carregarCoordenadores(request);

    RequestDispatcher dispatcher =
        request.getRequestDispatcher("/atividade/formulario-atividade.jsp");
    dispatcher.forward(request, response);
  }

  private void detalharAtividade(HttpServletRequest request, HttpServletResponse response)
      throws SQLException, ServletException, IOException {
    long id = Long.parseLong(request.getParameter("id"));

    Atividade atividade = atividadeDAO.buscarAtividadePorId(id);
    Coordenador coordenador = null;
    if (atividade != null && atividade.getCoordenadorId() > 0) {
      coordenador = coordenadorDAO.buscarCoordenadorPorId(atividade.getCoordenadorId());
    }

    request.setAttribute("atividade", atividade);
    request.setAttribute("coordenador", coordenador);
    RequestDispatcher dispatcher =
        request.getRequestDispatcher("/atividade/atividade-detalhe.jsp");
    dispatcher.forward(request, response);
  }

  private void carregarCoordenadores(HttpServletRequest request) throws SQLException {
    List<Coordenador> coordenadores = coordenadorDAO.listarTodosCoordenadores(100, 0);
    request.setAttribute("listaCoordenadores", coordenadores);
  }

  private void carregarPaginaAtividades(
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
    List<Atividade> atividades =
        atividadeDAO.filtrarPaginado(busca, tipo, situacao, periodoId, itensPorPagina, offset);

    // Monta a URL base preservando os filtros ativos para o <t:paginacao>
    StringBuilder urlPaginacao = new StringBuilder("/atividade?acao=").append(acaoAtual);
    if (busca != null && !busca.isEmpty()) {
      urlPaginacao
          .append("&busca=")
          .append(java.net.URLEncoder.encode(busca, java.nio.charset.StandardCharsets.UTF_8));
    }
    if (tipo != null && !tipo.isEmpty()) {
      urlPaginacao
          .append("&tipo=")
          .append(java.net.URLEncoder.encode(tipo, java.nio.charset.StandardCharsets.UTF_8));
    }
    if (situacao != null && !situacao.isEmpty()) {
      urlPaginacao
          .append("&situacao=")
          .append(java.net.URLEncoder.encode(situacao, java.nio.charset.StandardCharsets.UTF_8));
    }
    if (periodoId != null && periodoId > 0) {
      urlPaginacao.append("&periodoId=").append(periodoId);
    }

    request.setAttribute("listaAtividades", atividades);
    request.setAttribute("busca", busca);
    request.setAttribute("tipo", tipo);
    request.setAttribute("situacao", situacao);
    request.setAttribute("periodoId", periodoId);
    request.setAttribute("paginaAtual", paginaAtual);
    request.setAttribute("totalPaginas", totalPaginas);
    request.setAttribute("urlPaginacao", urlPaginacao.toString());
    System.out.println("Terminei carregarPaginaAtividades()" + atividades);
  }
}
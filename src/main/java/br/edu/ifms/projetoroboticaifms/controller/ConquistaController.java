package br.edu.ifms.projetoroboticaifms.controller;

import java.io.File;
import java.io.IOException;
import java.nio.file.Paths;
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
import javax.servlet.http.Part;

import br.edu.ifms.projetoroboticaifms.dao.AtividadeDAO;
import br.edu.ifms.projetoroboticaifms.dao.ConquistaDAO;
import br.edu.ifms.projetoroboticaifms.model.Atividade;
import br.edu.ifms.projetoroboticaifms.model.Conquista;

@WebServlet("/conquista")
@MultipartConfig
public class ConquistaController extends HttpServlet {
  private static final long serialVersionUID = 1L;

  private ConquistaDAO conquistaDAO;
  private AtividadeDAO atividadeDAO;

  @Override
  public void init() throws ServletException {
    conquistaDAO = new ConquistaDAO();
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
        case "conquista":
          listarConquistas(request, response);
          break;
        case "excluir":
          apagarConquista(request, response);
          break;
        case "admin-conquista":
          manutencaoConquista(request, response);
          break;
        case "criar":
          criarConquista(request, response);
          break;
        case "salvar":
          gravarConquista(request, response);
          break;
        case "editar":
          editarConquista(request, response);
          break;
        case "detalhar":
          detalharConquista(request, response);
          break;
        default:
          response.sendRedirect(homeUrl);
          break;
      }
    } catch (Exception ex) {
      throw new ServletException(ex);
    }
  }

  private void manutencaoConquista(HttpServletRequest request, HttpServletResponse response)
      throws SQLException, ServletException, IOException {

    carregarPaginaConquistas(request, "admin-conquista", 10);

    RequestDispatcher dispatcher =
        request.getRequestDispatcher("/WEB-INF/admin/conquista/manutencao-conquista.jsp");
    dispatcher.forward(request, response);
  }

  private void listarConquistas(HttpServletRequest request, HttpServletResponse response)
      throws SQLException, ServletException, IOException {
    carregarPaginaConquistas(request, "conquista", 6);

    RequestDispatcher dispatcher = request.getRequestDispatcher("/conquista/index.jsp");
    dispatcher.forward(request, response);
  }

  private void apagarConquista(HttpServletRequest request, HttpServletResponse response)
      throws IOException {

    try {
      long id = Long.parseLong(request.getParameter("id"));

      Conquista conquista = new Conquista();
      conquista.setId(id);

      conquistaDAO.excluir(conquista);

      request.getSession().setAttribute("mensagemSucesso", "Conquista excluída com sucesso!");

      String pathListagem = request.getContextPath() + "/conquista?acao=admin-conquista";
      response.sendRedirect(pathListagem);

    } catch (SQLException e) {
      getServletContext().log("Erro ao apagar conquista", e);

      response.sendError(
          HttpServletResponse.SC_INTERNAL_SERVER_ERROR, "Não foi possível apagar a conquista.");
    }
  }

  private void criarConquista(HttpServletRequest request, HttpServletResponse response)
      throws SQLException, ServletException, IOException {

    carregarAtividades(request);

    RequestDispatcher dispatcher =
        request.getRequestDispatcher("/WEB-INF/admin/conquista/formulario-conquista.jsp");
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

  private void gravarConquista(HttpServletRequest request, HttpServletResponse response)
      throws SQLException, ServletException, IOException {
    String idStr = request.getParameter("id");
    String titulo = request.getParameter("titulo");
    String descricao = request.getParameter("descricao");
    String dataStr = request.getParameter("data");
    String atividadeIdStr = request.getParameter("atividadeId");

    boolean isEdicao = idStr != null && !idStr.trim().isEmpty();
    Long id = isEdicao ? Long.parseLong(idStr) : null;

    Conquista conquista = new Conquista();
    conquista.setId(id);
    conquista.setTitulo(titulo != null ? titulo.trim() : null);
    conquista.setDescricao(descricao);

    if (dataStr != null && !dataStr.isBlank()) {
      conquista.setData(Date.valueOf(dataStr));
    }

    if (atividadeIdStr != null && !atividadeIdStr.isBlank()) {
      conquista.setAtividadeId(Long.parseLong(atividadeIdStr));
    }

    if (conquista.getTitulo() == null
        || conquista.getTitulo().isBlank()
        || conquista.getAtividadeId() == null
        || conquista.getAtividadeId() <= 0) {
      if (isEdicao) {
        conquista.setFoto(request.getParameter("fotoAtual"));
      }
      request.setAttribute("erro", "conquista.msg.campos.obrigatorios");
      request.setAttribute("conquista", conquista);
      carregarAtividades(request);
      request
          .getRequestDispatcher("/WEB-INF/admin/conquista/formulario-conquista.jsp")
          .forward(request, response);
      return;
    }

    String caminhoParaBanco = salvarFotoUpload(request);

    String chaveMensagem;
    String chaveRedirecionamento;

    if (!isEdicao) {
      conquista.setFoto(caminhoParaBanco);
      try {
        conquistaDAO.inserirConquista(conquista);
        chaveMensagem = "conquista.msg.cadastrado";
        chaveRedirecionamento = "/conquista?acao=criar";
      } catch (SQLException e) {
        throw new ServletException("Não foi possível gravar a conquista.", e);
      }
    } else {
      try {
        Conquista conquistaAntiga = conquistaDAO.buscarConquistaPorId(id);
        String fotoAntiga =
            conquistaAntiga != null ? conquistaAntiga.getFoto() : request.getParameter("fotoAtual");
        conquista.setFoto(caminhoParaBanco != null ? caminhoParaBanco : fotoAntiga);

        conquistaDAO.atualizarConquista(conquista);
        chaveMensagem = "conquista.msg.atualizado";
        chaveRedirecionamento = "/conquista?acao=admin-conquista";
      } catch (SQLException e) {
        throw new ServletException("Não foi possível atualizar a conquista.", e);
      }
    }

    request.getSession().setAttribute("mensagem", chaveMensagem);
    response.sendRedirect(request.getContextPath() + chaveRedirecionamento);
  }

  private void editarConquista(HttpServletRequest request, HttpServletResponse response)
      throws SQLException, ServletException, IOException {
    long id = Long.parseLong(request.getParameter("id"));
    Conquista conquista = conquistaDAO.buscarConquistaPorId(id);

    request.setAttribute("conquista", conquista);
    carregarAtividades(request);

    RequestDispatcher dispatcher =
        request.getRequestDispatcher("/WEB-INF/admin/conquista/formulario-conquista.jsp");
    dispatcher.forward(request, response);
  }

  private void detalharConquista(HttpServletRequest request, HttpServletResponse response)
      throws SQLException, ServletException, IOException {
    long id = Long.parseLong(request.getParameter("id"));

    Conquista conquista = conquistaDAO.buscarConquistaPorId(id);
    request.setAttribute("conquista", conquista);

    if (conquista != null && conquista.getAtividadeId() != null && conquista.getAtividadeId() > 0) {
      Atividade atividade = atividadeDAO.buscarAtividadePorId(conquista.getAtividadeId());
      request.setAttribute("atividade", atividade);
    }

    RequestDispatcher dispatcher =
        request.getRequestDispatcher("/conquista/conquista-detalhe.jsp");
    dispatcher.forward(request, response);
  }

  private void carregarAtividades(HttpServletRequest request) throws SQLException {
    List<Atividade> atividades = atividadeDAO.filtrarPaginado(null, null, null, null, 100, 0);
    request.setAttribute("listaAtividades", atividades);
  }

  private void carregarPaginaConquistas(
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

    int totalRegistros = conquistaDAO.contarTotal(busca, periodoId);
    int totalPaginas = (int) Math.ceil((double) totalRegistros / itensPorPagina);

    if (paginaAtual < 1) {
      paginaAtual = 1;
    } else if (totalPaginas > 0 && paginaAtual > totalPaginas) {
      paginaAtual = totalPaginas;
    }

    int offset = (paginaAtual - 1) * itensPorPagina;
    List<Conquista> conquistas =
        conquistaDAO.filtrarPaginado(busca, periodoId, itensPorPagina, offset);

    StringBuilder urlPaginacao = new StringBuilder("/conquista?acao=").append(acaoAtual);
    if (busca != null && !busca.isEmpty()) {
      urlPaginacao
          .append("&busca=")
          .append(java.net.URLEncoder.encode(busca, java.nio.charset.StandardCharsets.UTF_8));
    }
    if (periodoId != null && periodoId > 0) {
      urlPaginacao.append("&periodoId=").append(periodoId);
    }

    request.setAttribute("listaConquistas", conquistas);
    request.setAttribute("busca", busca);
    request.setAttribute("periodoId", periodoId);
    request.setAttribute("paginaAtual", paginaAtual);
    request.setAttribute("totalPaginas", totalPaginas);
    request.setAttribute("urlPaginacao", urlPaginacao.toString());
  }
}
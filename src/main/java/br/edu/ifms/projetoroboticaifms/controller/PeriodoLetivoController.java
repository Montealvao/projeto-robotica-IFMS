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
import javax.servlet.http.HttpSession;

import br.edu.ifms.projetoroboticaifms.dao.PeriodoLetivoDAO;
import br.edu.ifms.projetoroboticaifms.model.PeriodoLetivo;

@WebServlet("/periodo")
public class PeriodoLetivoController extends HttpServlet {
  private static final long serialVersionUID = 1L;
  private PeriodoLetivoDAO periodoLetivoDAO;

  @Override
  public void init() {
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
    processarRequisicao(request, response);
  }

  private void processarRequisicao(HttpServletRequest request, HttpServletResponse response)
      throws ServletException, IOException {
    request.setCharacterEncoding("UTF-8");
    String acao = request.getParameter("acao");

    if (acao == null || acao.isBlank()) {
      acao = "admin-periodo";
    }

    try {
      switch (acao) {
        case "criar":
          exibirFormulario(request, response);
          break;
        case "editar":
          editarPeriodo(request, response);
          break;
        case "salvar":
          gravarPeriodo(request, response);
          break;
        case "excluir":
          excluirPeriodo(request, response);
          break;
        case "admin-periodo":
        default:
          carregarPaginaPeriodos(request, response);
          break;
      }
    } catch (SQLException e) {
      throw new ServletException("Erro no banco de dados ao processar períodos letivos", e);
    }
  }

  private void exibirFormulario(HttpServletRequest request, HttpServletResponse response)
      throws ServletException, IOException {
    RequestDispatcher dispatcher =
        request.getRequestDispatcher("/periodo/formulario-periodo.jsp");
    dispatcher.forward(request, response);
  }

  private void editarPeriodo(HttpServletRequest request, HttpServletResponse response)
      throws SQLException, ServletException, IOException {
    long id = Long.parseLong(request.getParameter("id"));
    PeriodoLetivo periodo = periodoLetivoDAO.buscarPorId(id);

    request.setAttribute("periodo", periodo);
    exibirFormulario(request, response);
  }

  private void gravarPeriodo(HttpServletRequest request, HttpServletResponse response)
      throws SQLException, ServletException, IOException {
    String idStr = request.getParameter("id");
    String anoStr = request.getParameter("ano");
    String semestreStr = request.getParameter("semestre");

    Long id = (idStr != null && !idStr.isBlank()) ? Long.parseLong(idStr) : null;

    PeriodoLetivo periodo = new PeriodoLetivo();
    periodo.setId(id);

    short ano;
    short semestre;
    try {
      ano = Short.parseShort(anoStr);
      semestre = Short.parseShort(semestreStr);
      periodo.setAno(ano);
      periodo.setSemestre(semestre);
    } catch (NumberFormatException e) {
      request.setAttribute("erro", "periodo.msg.semestre.invalido");
      request.setAttribute("periodo", periodo);
      exibirFormulario(request, response);
      return;
    }

    if (ano < 2000 || ano > 2100 || (semestre != 1 && semestre != 2)) {
      request.setAttribute("erro", "periodo.msg.semestre.invalido");
      request.setAttribute("periodo", periodo);
      exibirFormulario(request, response);
      return;
    }

    if (periodoLetivoDAO.existeAnoSemestre(ano, semestre, id)) {
      request.setAttribute("erro", "periodo.msg.duplicado");
      request.setAttribute("periodo", periodo);
      exibirFormulario(request, response);
      return;
    }

    HttpSession session = request.getSession();

    if (id != null && id > 0) {
      periodoLetivoDAO.atualizar(periodo);
      session.setAttribute("mensagem", "periodo.msg.atualizado");
    } else {
      periodoLetivoDAO.inserir(periodo);
      session.setAttribute("mensagem", "periodo.msg.cadastrado");
    }

    response.sendRedirect(request.getContextPath() + "/periodo?acao=admin-periodo");
  }

  private void excluirPeriodo(HttpServletRequest request, HttpServletResponse response)
      throws SQLException, IOException {
    long id = Long.parseLong(request.getParameter("id"));
    PeriodoLetivo periodo = new PeriodoLetivo();
    periodo.setId(id);

    HttpSession session = request.getSession();

    try {
      periodoLetivoDAO.excluir(periodo);
      session.setAttribute("mensagem", "periodo.msg.excluido");
    } catch (SQLException e) {
      Throwable causa = e.getCause();
      if (causa instanceof SQLException
          && "23503".equals(((SQLException) causa).getSQLState())) {
        session.setAttribute("erro", "periodo.msg.erro.integridade");
      } else {
        throw e;
      }
    }

    response.sendRedirect(request.getContextPath() + "/periodo?acao=admin-periodo");
  }

  private void carregarPaginaPeriodos(HttpServletRequest request, HttpServletResponse response)
      throws SQLException, ServletException, IOException {
    String busca = request.getParameter("busca");
    String paginaStr = request.getParameter("pagina");

    int paginaAtual = 1;
    if (paginaStr != null && !paginaStr.isBlank()) {
      try {
        paginaAtual = Math.max(1, Integer.parseInt(paginaStr));
      } catch (NumberFormatException ignored) {
        paginaAtual = 1;
      }
    }

    int itensPorPagina = 10;
    int totalRegistros = periodoLetivoDAO.contarTotal(busca);
    int totalPaginas = (int) Math.ceil((double) totalRegistros / itensPorPagina);
    if (totalPaginas < 1) {
      totalPaginas = 1;
    }
    if (paginaAtual > totalPaginas) {
      paginaAtual = totalPaginas;
    }

    int offset = (paginaAtual - 1) * itensPorPagina;
    List<PeriodoLetivo> listaPeriodos =
        periodoLetivoDAO.filtrarPaginado(busca, itensPorPagina, offset);

    StringBuilder urlPaginacao =
        new StringBuilder(request.getContextPath()).append("/periodo?acao=admin-periodo");
    if (busca != null && !busca.isBlank()) {
      urlPaginacao
          .append("&busca=")
          .append(URLEncoder.encode(busca.trim(), StandardCharsets.UTF_8));
    }

    request.setAttribute("listaPeriodos", listaPeriodos);
    request.setAttribute("busca", busca);
    request.setAttribute("paginaAtual", paginaAtual);
    request.setAttribute("totalPaginas", totalPaginas);
    request.setAttribute("urlPaginacao", urlPaginacao.toString());

    RequestDispatcher dispatcher =
        request.getRequestDispatcher("/periodo/manutencao-periodo.jsp");
    dispatcher.forward(request, response);
  }
}
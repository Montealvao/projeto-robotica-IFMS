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

import br.edu.ifms.projetoroboticaifms.dao.CoordenadorDAO;
import br.edu.ifms.projetoroboticaifms.model.Coordenador;

@WebServlet("/coordenador")
@MultipartConfig
public class CoordenadorController extends HttpServlet {
  private static final long serialVersionUID = 1L;

  private CoordenadorDAO coordenadorDAO;

  @Override
  public void init() throws ServletException {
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
        case "coordenador":
          listarCoordenadores(request, response);
          break;
        case "excluir":
          apagarCoordenador(request, response);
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

	    // Aqui carrega 10 por página e monta os links da paginação com acao=admin-coordenador
	    carregarPaginaCoordenadores(request, "admin-coordenador", 10);

	    String path = request.getServletPath() + "/manutencao-coordenador.jsp";
	    RequestDispatcher dispatcher = request.getRequestDispatcher(path);
	    dispatcher.forward(request, response);
	  }

	  private void listarCoordenadores(HttpServletRequest request, HttpServletResponse response)
	      throws SQLException, ServletException, IOException {
	    carregarPaginaCoordenadores(request, "coordenador", 6);

	    String path = request.getServletPath() + "/index.jsp";
	    RequestDispatcher dispatcher = request.getRequestDispatcher(path);
	    dispatcher.forward(request, response);
	  }
	  
	  
  private void apagarCoordenador(HttpServletRequest request, HttpServletResponse response)
      throws IOException {

    try {
      long id = Long.parseLong(request.getParameter("id"));
      System.out.println("id do coordenador: " + id);

      Coordenador coordenador = new Coordenador();
      coordenador.setId(id);

      coordenadorDAO.excluir(coordenador);

      request.getSession().setAttribute("mensagemSucesso", "Coordenador excluído com sucesso!");

      String pathListagem = request.getContextPath() + "/coordenador?acao=admin-coordenador";
      response.sendRedirect(pathListagem);

    } catch (SQLException e) {
      getServletContext().log("Erro ao apagar coordenador", e);

      response.sendError(
          HttpServletResponse.SC_INTERNAL_SERVER_ERROR, "Não foi possível apagar o coordenador.");
    }
  }

  private void criarCoordenador(HttpServletRequest request, HttpServletResponse response)
      throws ServletException, IOException {

    RequestDispatcher dispatcher =
        request.getRequestDispatcher("/coordenador/formulario-coordenador.jsp");

    dispatcher.forward(request, response);
  }

  private void gravarCoordenador(HttpServletRequest request, HttpServletResponse response)
	      throws ServletException, IOException {
	    String idStr = request.getParameter("id");
	    String nome = request.getParameter("nome");
	    String minibio = request.getParameter("minibio");

	    Coordenador novoCoordenador = new Coordenador();
	    novoCoordenador.setNome(nome);
	    novoCoordenador.setMinibio(minibio);

	    Part filePart = request.getPart("foto");
	    String caminhoParaBanco = null;

	    if (filePart != null && filePart.getSize() > 0) {
	      String fileName =
	          java.nio.file.Paths.get(filePart.getSubmittedFileName()).getFileName().toString();

	      // Garante o separador correto entre a raiz do app e a pasta uploads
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

	    if (idStr == null || idStr.trim().isEmpty()) {
	      novoCoordenador.setFoto(caminhoParaBanco);
	      try {
	        Coordenador coordenadorGravado = coordenadorDAO.inserirCoordenador(novoCoordenador);
	        System.out.println("Coordenador gravado com sucesso! ID: " + coordenadorGravado.getId());
	        chaveMensagem = "coordenador.msg.cadastrado";
	        chaveRedirecionamento = "/coordenador?acao=criar";
	      } catch (SQLException e) {
	        throw new ServletException("Não foi possível gravar o coordenador.", e);
	      }
	    } else {
	      Long id = Long.parseLong(idStr);
	      novoCoordenador.setId(id);
	      try {
	        if (caminhoParaBanco == null) {
	          Coordenador coordenadorAntigo = coordenadorDAO.buscarCoordenadorPorId(id);
	          novoCoordenador.setFoto(coordenadorAntigo.getFoto());
	        } else {
	          novoCoordenador.setFoto(caminhoParaBanco);
	        }
	        coordenadorDAO.atualizarCoordenador(novoCoordenador);
	        chaveMensagem = "coordenador.msg.atualizado";
	        chaveRedirecionamento = "/coordenador?acao=coordenador";

	      } catch (SQLException e) {
	        throw new ServletException("Não foi possível atualizar o coordenador.", e);
	      }
	    }
	    request.getSession().setAttribute("mensagem", chaveMensagem);
	    response.sendRedirect(request.getContextPath() + chaveRedirecionamento);
	}

  private void editarCoordenador(HttpServletRequest request, HttpServletResponse response)
      throws SQLException, ServletException, IOException {
    long id = Long.parseLong(request.getParameter("id"));
    Coordenador coordenador = coordenadorDAO.buscarCoordenadorPorId(id);
    request.setAttribute("coordenador", coordenador);
    RequestDispatcher dispatcher =
        request.getRequestDispatcher("/coordenador/formulario-coordenador.jsp");
    dispatcher.forward(request, response);
  }
  
  private void detalharCoordenador(HttpServletRequest request, HttpServletResponse response)
	      throws SQLException, ServletException, IOException {
	    long id = Long.parseLong(request.getParameter("id"));
	    
	    Coordenador coordenador = coordenadorDAO.buscarCoordenadorPorId(id);
	    request.setAttribute("coordenador", coordenador);
	    RequestDispatcher dispatcher =
	        request.getRequestDispatcher("/coordenador/coordenador-detalhe.jsp");
	    dispatcher.forward(request, response);
	  }
  
  private void carregarPaginaCoordenadores(HttpServletRequest request, String acaoAtual, int itensPorPagina)
	      throws SQLException {
	    int paginaAtual = 1;
	    String paginaParam = request.getParameter("pagina");
	    if (paginaParam != null && !paginaParam.isBlank()) {
	      try {
	        paginaAtual = Integer.parseInt(paginaParam);
	      } catch (NumberFormatException e) {
//	    	  retorna a pagina 1 caso o numero seja invalido.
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

	    // Monta a URL base preservando os filtros ativos para o <t:paginacao>
	    StringBuilder urlPaginacao = new StringBuilder("/coordenador?acao=").append(acaoAtual);
	    if (busca != null && !busca.isEmpty()) {
	      urlPaginacao.append("&busca=")
	      //não quebra em caso de acentuação ou caracteres especiais.
	          .append(java.net.URLEncoder.encode(busca, java.nio.charset.StandardCharsets.UTF_8));
	    }
	    if (periodoId != null && periodoId > 0) {
	      urlPaginacao.append("&periodoId=").append(periodoId);
	    }

	    // Carrega os períodos cadastrados para popular o <select>
//	    List<Periodo> periodos = periodoDAO.listarTodos();

	    request.setAttribute("listaCoordenadores", coordenadores);
//	    request.setAttribute("listaPeriodos", periodos);
	    request.setAttribute("busca", busca);
	    request.setAttribute("periodoId", periodoId);
	    request.setAttribute("paginaAtual", paginaAtual);
	    request.setAttribute("totalPaginas", totalPaginas);
	    request.setAttribute("urlPaginacao", urlPaginacao.toString());
	  }
}

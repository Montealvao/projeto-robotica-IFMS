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

	    // Aqui carrega 10 por página e monta os links da paginação com acao=admin-estudante
	    carregarPaginaEstudantes(request, "admin-estudante", 10);

	    String path = request.getServletPath() + "/manutencao-estudante.jsp";
	    RequestDispatcher dispatcher = request.getRequestDispatcher(path);
	    dispatcher.forward(request, response);
	  }

	  private void listarEstudantes(HttpServletRequest request, HttpServletResponse response)
	      throws SQLException, ServletException, IOException {

	    // Aqui carrega 6 por página e monta os links da paginação com acao=estudante
	    carregarPaginaEstudantes(request, "estudante", 6);

	    String path = request.getServletPath() + "/index.jsp";
	    RequestDispatcher dispatcher = request.getRequestDispatcher(path);
	    dispatcher.forward(request, response);
	  }
	  
	  
  private void apagarEstudante(HttpServletRequest request, HttpServletResponse response)
      throws IOException {

    try {
      long id = Long.parseLong(request.getParameter("id"));
      System.out.println("id do estudante: " + id);

      Estudante estudante = new Estudante();
      estudante.setId(id);

      estudanteDAO.excluir(estudante);

      request.getSession().setAttribute("mensagemSucesso", "Estudante excluído com sucesso!");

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
        request.getRequestDispatcher("/estudante/formulario-estudante.jsp");

    dispatcher.forward(request, response);
  }

  private void gravarEstudante(HttpServletRequest request, HttpServletResponse response)
	      throws ServletException, IOException {
	    String idStr = request.getParameter("id");
	    String nome = request.getParameter("nome");
	    String minibio = request.getParameter("minibio");

	    Estudante novoEstudante = new Estudante();
	    novoEstudante.setNome(nome);
	    novoEstudante.setMinibio(minibio);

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
	      novoEstudante.setFoto(caminhoParaBanco);
	      try {
	        Estudante estudanteGravado = estudanteDAO.inserirEstudante(novoEstudante);
	        System.out.println("Estudante gravado com sucesso! ID: " + estudanteGravado.getId());
	        chaveMensagem = "estudante.msg.cadastrado";
	        chaveRedirecionamento = "/estudante?acao=criar";
	      } catch (SQLException e) {
	        throw new ServletException("Não foi possível gravar o estudante.", e);
	      }
	    } else {
	      Long id = Long.parseLong(idStr);
	      novoEstudante.setId(id);
	      try {
	        if (caminhoParaBanco == null) {
	          Estudante estudanteAntigo = estudanteDAO.buscarEstudantePorId(id);
	          novoEstudante.setFoto(estudanteAntigo.getFoto());
	        } else {
	          novoEstudante.setFoto(caminhoParaBanco);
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

  private void editarEstudante(HttpServletRequest request, HttpServletResponse response)
      throws SQLException, ServletException, IOException {
    long id = Long.parseLong(request.getParameter("id"));
    Estudante estudante = estudanteDAO.buscarEstudantePorId(id);
    request.setAttribute("estudante", estudante);
    RequestDispatcher dispatcher =
        request.getRequestDispatcher("/estudante/formulario-estudante.jsp");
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
  
  private void carregarPaginaEstudantes(HttpServletRequest request, String acaoAtual, int itensPorPagina)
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

	    int totalRegistros = estudanteDAO.contarTotal(busca, periodoId);
	    int totalPaginas = (int) Math.ceil((double) totalRegistros / itensPorPagina);

	    if (paginaAtual < 1) {
	      paginaAtual = 1;
	    } else if (totalPaginas > 0 && paginaAtual > totalPaginas) {
	      paginaAtual = totalPaginas;
	    }

	    int offset = (paginaAtual - 1) * itensPorPagina;
	    List<Estudante> estudantes = estudanteDAO.filtrarPaginado(busca, periodoId, itensPorPagina, offset);

	    // Monta a URL base preservando os filtros ativos para o <t:paginacao>
	    StringBuilder urlPaginacao = new StringBuilder("/estudante?acao=").append(acaoAtual);
	    if (busca != null && !busca.isEmpty()) {
	      urlPaginacao.append("&busca=")
	      //não quebra em caso de acentuação ou caracteres especiais.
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

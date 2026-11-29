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
        case "/":
          listarCoordenador(request, response);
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
      }
    } catch (Exception ex) {
      throw new ServletException(ex);
    }
  }

  private void listarCoordenador(HttpServletRequest request, HttpServletResponse response)
	      throws SQLException, ServletException, IOException {

	    List<Coordenador> coordenadores = coordenadorDAO.listarTodosCoordenadores();

	    request.setAttribute("listaCoordenadores", coordenadores);

	    String path = request.getServletPath() + "/index.jsp";

	    RequestDispatcher dispatcher = request.getRequestDispatcher(path);

	    dispatcher.forward(request, response);
	  }
  private void manutencaoCoordenador(HttpServletRequest request, HttpServletResponse response)
      throws SQLException, ServletException, IOException {
    List<Coordenador> coordenador = coordenadorDAO.listarTodosCoordenadores();

    request.setAttribute("listaCoordenadores", coordenador);

    String path = request.getServletPath() + "/manutencao-coordenador.jsp";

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

	    if (idStr == null || idStr.trim().isEmpty()) {
	      novoCoordenador.setFoto(caminhoParaBanco);
	      try {
	        Coordenador coordenadorGravado = coordenadorDAO.inserirCoordenador(novoCoordenador);
	        System.out.println("Coordenador gravado com sucesso! ID: " + coordenadorGravado.getId());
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
	      } catch (SQLException e) {
	        throw new ServletException("Não foi possível atualizar o coordenador.", e);
	      }
	    }
	    request.getSession().setAttribute("mensagem", "Coordenador gravado com sucesso!");
	    response.sendRedirect(request.getContextPath() + "/coordenador?acao=criar");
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
}

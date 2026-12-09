package br.edu.ifms.projetoroboticaifms.controller;

import br.edu.ifms.projetoroboticaifms.dao.AtividadeDAO;
import br.edu.ifms.projetoroboticaifms.dao.ConquistaDAO;
import br.edu.ifms.projetoroboticaifms.dao.CoordenadorDAO;
import br.edu.ifms.projetoroboticaifms.dao.EstudanteDAO;
import br.edu.ifms.projetoroboticaifms.model.Atividade;
import br.edu.ifms.projetoroboticaifms.model.Conquista;
import br.edu.ifms.projetoroboticaifms.model.Coordenador;
import br.edu.ifms.projetoroboticaifms.model.Estudante;
import java.io.IOException;
import java.sql.SQLException;
import java.util.List;
import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

@WebServlet(urlPatterns = { "", "/home" })
public class HomeController extends HttpServlet {
	private static final long serialVersionUID = 1L;

	private AtividadeDAO atividadeDAO;
	private ConquistaDAO conquistaDAO;
	private EstudanteDAO estudanteDAO;
	private CoordenadorDAO coordenadorDAO;

	@Override
	public void init() {
		atividadeDAO = new AtividadeDAO();
		conquistaDAO = new ConquistaDAO();
		estudanteDAO = new EstudanteDAO();
		coordenadorDAO = new CoordenadorDAO();
	}

	@Override
	protected void doGet(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {
		processarRequisicao(request, response);
	}

	private void processarRequisicao(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {
		String acao = request.getParameter("acao");
		if (acao == null || acao.isBlank()) {
			acao = "inicio";
		}

		try {
			switch (acao) {
			case "sobre":
				abrirSobre(request, response);
				break;
			case "equipe":
				abrirEquipe(request, response);
				break;
			case "inicio":
			default:
				abrirInicio(request, response);
				break;
			}
		} catch (SQLException e) {
			throw new ServletException("Erro ao processar requisição institucional.", e);
		}
	}

	private void abrirInicio(HttpServletRequest request, HttpServletResponse response)
			throws SQLException, ServletException, IOException {
		carregarIndicadores(request);

		List<Atividade> atividadesDestaque = atividadeDAO.listarRecentes(4);
		List<Conquista> conquistasDestaque = conquistaDAO.filtrarPaginado(null, null, 3, 0);
		List<Estudante> estudantesDestaque = estudanteDAO.filtrarPaginado(null, null, 4, 0);
		Conquista conquistaDestaque = conquistaDAO.buscarMaisRecente();
		List<Atividade> linhaTempo = atividadeDAO.listarLinhaTempo(3);

		request.setAttribute("conquistaDestaque", conquistaDestaque);
		request.setAttribute("linhaTempo", linhaTempo);

		request.setAttribute("atividadesDestaque", atividadesDestaque);
		request.setAttribute("conquistasDestaque", conquistasDestaque);
		request.setAttribute("estudantesDestaque", estudantesDestaque);
		request.setAttribute("homeCarregada", true);

		RequestDispatcher dispatcher = request.getRequestDispatcher("/publico/index.jsp");
		dispatcher.forward(request, response);
	}

	private void abrirSobre(HttpServletRequest request, HttpServletResponse response)
			throws SQLException, ServletException, IOException {
		carregarIndicadores(request);

		RequestDispatcher dispatcher = request.getRequestDispatcher("/publico/sobre.jsp");
		dispatcher.forward(request, response);
	}

	private void abrirEquipe(HttpServletRequest request, HttpServletResponse response)
			throws SQLException, ServletException, IOException {
		List<Coordenador> listaCoordenadores = coordenadorDAO.filtrarPaginado(null, null, 100, 0);
		List<Estudante> listaEstudantes = estudanteDAO.filtrarPaginado(null, null, 100, 0);

		request.setAttribute("listaCoordenadores", listaCoordenadores);
		request.setAttribute("listaEstudantes", listaEstudantes);

		RequestDispatcher dispatcher = request.getRequestDispatcher("/publico/equipe.jsp");
		dispatcher.forward(request, response);
	}

	private void carregarIndicadores(HttpServletRequest request) throws SQLException {
		request.setAttribute("totalAtividades", atividadeDAO.contarTotal(null, null, null, null));
		request.setAttribute("totalConquistas", conquistaDAO.contarTotal(null, null));
		request.setAttribute("totalEstudantes", estudanteDAO.contarTotal(null, null));
		request.setAttribute("totalCoordenadores", coordenadorDAO.contarTotal(null, null));
	}
}
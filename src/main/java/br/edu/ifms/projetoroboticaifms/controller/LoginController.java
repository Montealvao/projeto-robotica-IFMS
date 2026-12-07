package br.edu.ifms.projetoroboticaifms.controller;

import br.edu.ifms.projetoroboticaifms.dao.CoordenadorDAO;
import br.edu.ifms.projetoroboticaifms.model.Coordenador;
import br.edu.ifms.projetoroboticaifms.util.SenhaUtil;
import java.io.IOException;
import java.sql.SQLException;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

@WebServlet("/login")
public class LoginController extends HttpServlet {
  private static final long serialVersionUID = 1L;
  private CoordenadorDAO coordenadorDAO;

  @Override
  public void init() {
    coordenadorDAO = new CoordenadorDAO();
  }

  @Override
  protected void doGet(HttpServletRequest request, HttpServletResponse response)
      throws ServletException, IOException {
    response.setHeader("Cache-Control", "no-store");

    HttpSession sessao = request.getSession(false);
    if (sessao != null && sessao.getAttribute("coordenadorId") != null) {
      response.sendRedirect(request.getContextPath() + "/coordenador?acao=painel");
      return;
    }

    request.getRequestDispatcher("/publico/login.jsp").forward(request, response);
  }

  @Override
  protected void doPost(HttpServletRequest request, HttpServletResponse response)
      throws ServletException, IOException {
    request.setCharacterEncoding("UTF-8");
    response.setHeader("Cache-Control", "no-store");

    HttpSession anterior = request.getSession(false);
    if (anterior != null) {
      anterior.removeAttribute("coordenadorId");
      anterior.removeAttribute("coordenadorNome");
    }

    String email = request.getParameter("email");
    String senha = request.getParameter("senha");

    if (email == null || email.isBlank() || senha == null || senha.isEmpty()) {
      mostrarErro(request, response, "login.campos", email);
      return;
    }

    try {
      Coordenador coordenador = coordenadorDAO.buscarPorEmail(email);
      boolean senhaValida =
          coordenador != null
              && coordenador.isAtivo()
              && SenhaUtil.verificar(senha, coordenador.getSenhaHash());

      if (!senhaValida) {
        mostrarErro(request, response, "login.erro", email);
        return;
      }

      HttpSession sessao = request.getSession();
      request.changeSessionId();
      sessao.setAttribute("coordenadorId", coordenador.getId());
      sessao.setAttribute("coordenadorNome", coordenador.getNome());
      sessao.setMaxInactiveInterval(20 * 60);

      response.sendRedirect(request.getContextPath() + "/coordenador?acao=painel");
    } catch (SQLException e) {
      throw new ServletException("Erro ao autenticar coordenador.", e);
    }
  }

  private void mostrarErro(
      HttpServletRequest request, HttpServletResponse response, String chave, String emailDigitado)
      throws ServletException, IOException {
    request.setAttribute("erroLogin", chave);
    request.setAttribute("emailInformado", emailDigitado != null ? emailDigitado.trim() : "");
    request.getRequestDispatcher("/publico/login.jsp").forward(request, response);
  }
}
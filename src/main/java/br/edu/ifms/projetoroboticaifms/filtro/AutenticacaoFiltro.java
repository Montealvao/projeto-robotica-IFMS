package br.edu.ifms.projetoroboticaifms.filtro;

import br.edu.ifms.projetoroboticaifms.dao.CoordenadorDAO;
import br.edu.ifms.projetoroboticaifms.model.Coordenador;
import java.io.IOException;
import java.sql.SQLException;
import java.util.Set;
import javax.servlet.Filter;
import javax.servlet.FilterChain;
import javax.servlet.FilterConfig;
import javax.servlet.ServletException;
import javax.servlet.ServletRequest;
import javax.servlet.ServletResponse;
import javax.servlet.annotation.WebFilter;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

@WebFilter("/*")
public class AutenticacaoFiltro implements Filter {

  private static final Set<String> ROTAS_ENTIDADES =
      Set.of(
          "/atividade",
          "/coordenador",
          "/estudante",
          "/conquista",
          "/periodo",
          "/participacao");


  private static final Set<String> ACOES_PUBLICAS =
		    Set.of(
		        "atividade",
		        "coordenador",
		        "estudante",
		        "conquista",
		        "participacao",
		        "detalhar");

  private CoordenadorDAO coordenadorDAO;

  @Override
  public void init(FilterConfig filterConfig) {
	  coordenadorDAO = new CoordenadorDAO();
  }

  @Override
  public void doFilter(ServletRequest request, ServletResponse response, FilterChain chain)
      throws IOException, ServletException {

    HttpServletRequest req = (HttpServletRequest) request;
    HttpServletResponse res = (HttpServletResponse) response;

    if (!isRotaProtegida(req)) {
      chain.doFilter(request, response);
      return;
    }

    res.setHeader("Cache-Control", "no-store, no-cache, must-revalidate");
    res.setHeader("Pragma", "no-cache");

    // Se usássemos getSession() sem "false", o Tomcat criaria sessões vazias à toa para visitantes.
    HttpSession sessao = req.getSession(false);
    Long coordenadorId =
        (sessao != null && sessao.getAttribute("coordenadorId") instanceof Long)
            ? (Long) sessao.getAttribute("coordenadorId")
            : null;

    if (coordenadorId == null) {
      res.sendRedirect(req.getContextPath() + "/login");
      return; 
    }

    // Revalidação obrigatoria postgres 5 min
    try {
      Coordenador coordenador = coordenadorDAO.buscarCoordenadorPorId(coordenadorId);

      if (coordenador == null || !coordenador.isAtivo()) {
        // Destrói a sessão imediatamente e expulsa para a tela de login
        sessao.invalidate();
        res.sendRedirect(req.getContextPath() + "/login");
        return;
      }

      // mantem nome do coordenador na sessao
      sessao.setAttribute("coordenadorNome", coordenador.getNome());
      chain.doFilter(request, response);

    } catch (SQLException e) {
      throw new ServletException("Erro ao verificar status do coordenador autenticado.", e);
    }
  }

  //verifica restrição true ou publico false
  private boolean isRotaProtegida(HttpServletRequest req) {
    String path = req.getServletPath();
    if (path == null) {
      return false;
    }

    if (path.startsWith("/admin/") || path.startsWith("/relatorio")) {
      return true;
    }

    if (ROTAS_ENTIDADES.contains(path)) {
      //verifica POST
      if ("POST".equalsIgnoreCase(req.getMethod())) {
        return true;
      }

      String acao = req.getParameter("acao");
      if (acao == null || acao.isBlank()) {
        return false;
      }

      return !ACOES_PUBLICAS.contains(acao.trim().toLowerCase());
    }

    return false;
  }

  @Override
  public void destroy() {}
}
<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="t" tagdir="/WEB-INF/tags" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt" %>

<fmt:message key="navbar.equipe" var="tituloPagina" />
<t:layout titulo="${tituloPagina}">

  <header class="page-head circuit-bg">
    <div class="container">
      <nav aria-label="breadcrumb">
        <ol class="breadcrumb">
          <li class="breadcrumb-item">
            <a href="${pageContext.request.contextPath}/"><fmt:message key="navbar.inicio" /></a>
          </li>
          <li class="breadcrumb-item active" aria-current="page">
            <fmt:message key="navbar.equipe" />
          </li>
        </ol>
      </nav>
      <span class="sec-label"><fmt:message key="equipe.tag" /></span>
      <h1><fmt:message key="equipe.titulo" /></h1>
      <p><fmt:message key="equipe.subtitulo" /></p>
    </div>
  </header>

  <section class="block">
    <div class="container">

      <h2 class="semester"><fmt:message key="breadcrumb.coordenadores" /></h2>
      <div class="row g-4 mb-5">
        <c:choose>
          <c:when test="${not empty listaCoordenadores}">
            <c:forEach var="coordenador" items="${listaCoordenadores}">
              <div class="col-md-6 col-lg-3">
                <div class="tcard text-center h-100">
                  <c:choose>
                    <c:when test="${not empty coordenador.foto}">
                      <img src="${pageContext.request.contextPath}/${coordenador.foto}"
                           alt="<c:out value='${coordenador.nome}' />"
                           class="avatar mx-auto mb-3 object-fit-cover" />
                    </c:when>
                    <c:otherwise>
                      <div class="avatar mx-auto mb-3"><i class="fa-solid fa-user-tie"></i></div>
                    </c:otherwise>
                  </c:choose>
                  <h4><c:out value="${coordenador.nome}" /></h4>
                  <p>
                    <c:choose>
                      <c:when test="${not empty coordenador.minibio}">
                        <c:out value="${coordenador.minibio}" />
                      </c:when>
                      <c:otherwise>
                        <fmt:message key="equipe.coordenadores.cargo" />
                      </c:otherwise>
                    </c:choose>
                  </p>
                </div>
              </div>
            </c:forEach>
          </c:when>
          <c:otherwise>
            <div class="col-12">
					<jsp:include page="/WEB-INF/includes/lista-vazia.jsp" />
            </div>
          </c:otherwise>
        </c:choose>
      </div>

      <h2 class="semester"><fmt:message key="navbar.estudantes" /></h2>
      <div class="row g-4">
        <c:choose>
          <c:when test="${not empty listaEstudantes}">
            <c:forEach var="estudante" items="${listaEstudantes}">
              <div class="col-md-6 col-lg-3">
                <div class="tcard text-center h-100">
                  <c:choose>
                    <c:when test="${not empty estudante.foto}">
                      <img src="${pageContext.request.contextPath}/${estudante.foto}"
                           alt="<c:out value='${estudante.nome}' />"
                           class="avatar mx-auto mb-3 object-fit-cover" />
                    </c:when>
                    <c:otherwise>
                      <div class="avatar mx-auto mb-3"><i class="fa-solid fa-user-graduate"></i></div>
                    </c:otherwise>
                  </c:choose>
                  <h4><c:out value="${estudante.nome}" /></h4>
                  <p>
                    <c:choose>
                      <c:when test="${not empty estudante.minibio}">
                        <c:out value="${estudante.minibio}" />
                      </c:when>
                      <c:otherwise>
                        <fmt:message key="equipe.estudantes.cargo" />
                      </c:otherwise>
                    </c:choose>
                  </p>
                </div>
              </div>
            </c:forEach>
          </c:when>
          <c:otherwise>
            <div class="col-12">
					<jsp:include page="/WEB-INF/includes/lista-vazia.jsp" />
            </div>
          </c:otherwise>
        </c:choose>
      </div>

    </div>
  </section>

</t:layout>
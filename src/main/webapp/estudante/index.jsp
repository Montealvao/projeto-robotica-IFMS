<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<%@ taglib prefix="t" tagdir="/WEB-INF/tags"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/fmt" prefix="fmt"%>

<t:layout titulo="pagina-estudantes">

	<div class="container mt-4">
		<h2 class="mb-3">
			<fmt:message key="titulo.pagina.estudantes" />
		</h2>
	</div>

	<t:header secaoKey="sec.pessoas.label" atualKey="breadcrumb.estudantes">
		<h1>
			<fmt:message key="breadcrumb.estudantes" />
		</h1>
		<p>
			<fmt:message key="page.estudantes.desc" />
		</p>
	</t:header>

	<section class="block">
		<div class="container">

			<t:filtro actionUrl="/estudante" acao="estudante"
				placeholderKey="filtro.buscar.estudante.placeholder"
				valorBusca="${busca}" periodos="${listaPeriodos}"
				periodoSelecionado="${periodoId}" />

			<jsp:include page="/WEB-INF/includes/mensagens.jsp" />

			<div class="row g-4">

				<jsp:include page="/WEB-INF/includes/lista-vazia.jsp">
					<jsp:param name="vazio" value="${empty listaEstudantes}" />
				</jsp:include>

				<c:if test="${not empty listaEstudantes}">
					<c:forEach var="estudante" items="${listaEstudantes}">
						<div class="col-md-6 col-lg-4">
							<div class="tcard d-flex gap-3">
								<c:choose>
									<c:when test="${not empty estudante.foto}">
										<img
											src="${pageContext.request.contextPath}/${estudante.foto}"
											alt="<c:out value='${estudante.nome}'/>"
											class="rounded-circle object-fit-cover border border-secondary"
											style="width: 50px; height: 50px;">
									</c:when>
									<c:otherwise>
										<div class="avatar flex-shrink-0">
											<i class="fa-solid fa-user"></i>
										</div>
									</c:otherwise>
								</c:choose>

								<div>
									<h4 class="clamp-3">
										<c:out value="${estudante.nome }"></c:out>
									</h4>
									<p class="clamp-3">
										<c:out value="${estudante.minibio }"></c:out>
									</p>
									<div class="mt-2">
										<span class="badge badge-type px-2 py-1">3 <fmt:message
												key="label.atividades.min" /></span>
									</div>
									<a href="#" class="small d-inline-block mt-2"><fmt:message
											key="btn.ver.perfil" /></a>
								</div>
							</div>
						</div>
					</c:forEach>
				</c:if>

			</div>

			<t:paginacao urlBase="/estudante?acao=estudante"
				paginaAtual="${paginaAtual}" totalPaginas="${totalPaginas}" />

		</div>
	</section>

</t:layout>
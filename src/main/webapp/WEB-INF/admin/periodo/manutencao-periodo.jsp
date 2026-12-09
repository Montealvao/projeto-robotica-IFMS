<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<%@ taglib prefix="t" tagdir="/WEB-INF/tags"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt"%>

<t:layout titulo="navbar.manutencao.periodos">

	<t:header secaoKey="breadcrumb.gerenciar"
		paiKey="breadcrumb.gerenciar" paiUrl="#"
		atualKey="navbar.manutencao.periodos">
		<h1>
			<fmt:message key="navbar.manutencao.periodos" />
		</h1>
		<p>
			<fmt:message key="page.manutencao.periodos.desc" />
		</p>
	</t:header>

	<section class="block">
		<div class="container">

			<jsp:include page="/WEB-INF/includes/mensagens.jsp" />

			<t:filtro actionUrl="/periodo" acao="admin-periodo"
				placeholderKey="filtro.buscar.periodo.placeholder"
				valorBusca="${busca}" />

			<div class="d-flex justify-content-end mb-3">
				<a href="${pageContext.request.contextPath}/periodo?acao=criar"
					class="btn btn-neon btn-sm">
					<i class="fa-solid fa-calendar-plus me-1"></i>
					<fmt:message key="navbar.novo.periodo" />
				</a>
			</div>

			<c:choose>
				<c:when test="${not empty listaPeriodos}">
					<div class="table-wrap table-responsive">
						<table class="table table-tech table-hover">
							<thead>
								<tr>
									<th><fmt:message key="tabela.id" /></th>
									<th><fmt:message key="label.ano" /></th>
									<th><fmt:message key="label.semestre" /></th>
									<th><fmt:message key="filtro.periodo" /></th>
									<th class="text-end"><fmt:message key="tabela.acoes" /></th>
								</tr>
							</thead>
							<tbody>
								<c:forEach var="periodo" items="${listaPeriodos}">
									<tr>
										<td>${periodo.id}</td>
										<td>${periodo.ano}</td>
										<td>
											<c:choose>
												<c:when test="${periodo.semestre eq 1}">
													<fmt:message key="periodo.semestre.1" />
												</c:when>
												<c:otherwise>
													<fmt:message key="periodo.semestre.2" />
												</c:otherwise>
											</c:choose>
										</td>
										<td>
											<span class="badge badge-type px-2 py-1">
												<c:out value="${periodo.descricao}" />
											</span>
										</td>
										<td class="text-end">
											<t:botoesAcao urlBase="/periodo" id="${periodo.id}" />
										</td>
									</tr>
								</c:forEach>
							</tbody>
						</table>
					</div>
				</c:when>
				<c:otherwise>
					<jsp:include page="/WEB-INF/includes/lista-vazia.jsp" />
				</c:otherwise>
			</c:choose>

			<div class="side-note mt-4">
				<strong><fmt:message key="nota.integridade" /></strong><br>
				<fmt:message key="nota.integridade.periodo.desc" />
			</div>

			<t:paginacao urlBase="${urlPaginacao}"
				paginaAtual="${paginaAtual}" totalPaginas="${totalPaginas}" />

		</div>
	</section>

</t:layout>
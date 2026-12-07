<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<%@ taglib prefix="t" tagdir="/WEB-INF/tags"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt"%>

<t:layout titulo="navbar.manutencao.conquistas">

	<t:header secaoKey="breadcrumb.gerenciar"
		paiKey="breadcrumb.gerenciar" paiUrl="#"
		atualKey="navbar.manutencao.conquistas">
		<h1>
			<fmt:message key="navbar.manutencao.conquistas" />
		</h1>
		<p>
			<fmt:message key="page.manutencao.conquistas.desc" />
		</p>
	</t:header>

	<section class="block">
		<div class="container">

			<jsp:include page="/WEB-INF/includes/mensagens.jsp" />

			<t:filtro actionUrl="/conquista" acao="admin-conquista"
				placeholderKey="filtro.buscar.conquista.placeholder"
				valorBusca="${busca}" />

			<div class="d-flex justify-content-end mb-3">
				<a href="${pageContext.request.contextPath}/conquista?acao=criar"
					class="btn btn-neon btn-sm">
					<i class="fa-solid fa-trophy me-1"></i>
					<fmt:message key="navbar.nova.conquista" />
				</a>
			</div>

			<c:choose>
				<c:when test="${not empty listaConquistas}">
					<div class="table-wrap table-responsive">
						<table class="table table-tech table-hover">
							<thead>
								<tr>
									<th><fmt:message key="tabela.id" /></th>
									<th><fmt:message key="tabela.titulo" /></th>
									<th><fmt:message key="label.atividade" /></th>
									<th><fmt:message key="label.data" /></th>
									<th class="text-end"><fmt:message key="tabela.acoes" /></th>
								</tr>
							</thead>
							<tbody>
								<c:forEach var="conquista" items="${listaConquistas}">
									<tr>
										<td>${conquista.id}</td>
										<td><c:out value="${conquista.titulo}" /></td>
										<td>
											<c:choose>
												<c:when test="${not empty conquista.atividadeId and conquista.atividadeId gt 0}">
													<a href="${pageContext.request.contextPath}/atividade?acao=detalhar&id=${conquista.atividadeId}">
														#${conquista.atividadeId}
													</a>
												</c:when>
												<c:otherwise>-</c:otherwise>
											</c:choose>
										</td>
										<td>
											<c:choose>
												<c:when test="${not empty conquista.data}">
													<fmt:formatDate value="${conquista.data}" pattern="dd/MM/yyyy" />
												</c:when>
												<c:otherwise>-</c:otherwise>
											</c:choose>
										</td>
										<td class="text-end">
											<t:botoesAcao urlBase="/conquista" id="${conquista.id}" />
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
				<fmt:message key="nota.integridade.conquista.desc" />
			</div>

			<t:paginacao urlBase="${urlPaginacao}"
				paginaAtual="${paginaAtual}" totalPaginas="${totalPaginas}" />

		</div>
	</section>

</t:layout>
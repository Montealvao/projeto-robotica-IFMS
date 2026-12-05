<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<%@ taglib prefix="t" tagdir="/WEB-INF/tags"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt"%>

<t:layout titulo="titulo.conquistas">

	<t:header secaoKey="label.resultados" atualKey="titulo.conquistas">
		<h1>
			<fmt:message key="titulo.conquistas" />
		</h1>
		<p>
			<fmt:message key="page.conquistas.desc" />
		</p>
	</t:header>

	<section class="block">
		<div class="container">

			<t:filtro actionUrl="/conquista" acao="conquista"
				placeholderKey="filtro.buscar.conquista.placeholder"
				valorBusca="${busca}" />

			<div class="row g-4">
				<c:choose>
					<c:when test="${not empty listaConquistas}">
						<c:forEach var="conquista" items="${listaConquistas}">
							<div class="col-md-6">
								<div class="achievement h-100">
									<div class="d-flex gap-3 align-items-start">
										<div class="trophy">
											<i class="fa-solid fa-trophy"></i>
										</div>
										<div>
											<c:if test="${not empty conquista.data}">
												<span class="badge badge-status px-2 py-1 mb-2">
													<fmt:formatDate value="${conquista.data}" pattern="dd/MM/yyyy" />
												</span>
											</c:if>
											<h3 class="h5 text-white">
												<c:out value="${conquista.titulo}" />
											</h3>
											<p class="text-muted-2">
												<c:out value="${conquista.descricao}" />
											</p>
											<c:if test="${not empty conquista.atividadeId and conquista.atividadeId gt 0}">
												<a href="${pageContext.request.contextPath}/atividade?acao=detalhar&id=${conquista.atividadeId}"
													class="small">
													<fmt:message key="conquista.ver.atividade" />
													<i class="fa-solid fa-arrow-right ms-1"></i>
												</a>
											</c:if>
										</div>
									</div>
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

			<t:paginacao urlBase="${urlPaginacao}"
				paginaAtual="${paginaAtual}" totalPaginas="${totalPaginas}" />

		</div>
	</section>

</t:layout>
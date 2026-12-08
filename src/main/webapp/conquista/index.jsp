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
								<div
									class="achievement h-100 d-flex flex-column overflow-hidden p-0">
									<c:choose>
										<c:when test="${not empty conquista.foto}">
											<img
												src="${pageContext.request.contextPath}/${conquista.foto}"
												alt="<c:out value='${conquista.titulo}' />" class="w-100"
												style="height: 185px; object-fit: cover; border-bottom: 1px solid var(--line);" />
										</c:when>
										<c:otherwise>
											<div
												class="circuit-bg d-flex align-items-center justify-content-center"
												style="height: 185px; border-bottom: 1px solid var(--line); background: linear-gradient(135deg, rgba(245, 158, 11, .14), rgba(10, 54, 99, .28));">
												<i class="fa-solid fa-award fa-2x"
													style="color: var(--neon); opacity: .75;"></i>
											</div>
										</c:otherwise>
									</c:choose>

									<div class="p-4 d-flex flex-column flex-grow-1">
										<div class="d-flex gap-3 align-items-start flex-grow-1">
											<div class="trophy">
												<i class="fa-solid fa-trophy"></i>
											</div>
											<div class="d-flex flex-column flex-grow-1">
												<c:if test="${not empty conquista.data}">
													<div>
														<span class="badge badge-status px-2 py-1 mb-2"> <fmt:formatDate
																value="${conquista.data}" pattern="dd/MM/yyyy" />
														</span>
													</div>
												</c:if>
												<h3 class="h5 text-white">
													<c:out value="${conquista.titulo}" />
												</h3>
												<p class="text-muted-2">
													<c:out value="${conquista.descricao}" />
												</p>
												<c:if
													test="${not empty conquista.atividadeId and conquista.atividadeId gt 0}">
													<div class="mt-auto pt-2">
														<a
															href="${pageContext.request.contextPath}/atividade?acao=detalhar&id=${conquista.atividadeId}"
															class="small"> <fmt:message
																key="conquista.ver.atividade" /> <i
															class="fa-solid fa-arrow-right ms-1"></i>
														</a>
													</div>
												</c:if>
											</div>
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

			<t:paginacao urlBase="${urlPaginacao}" paginaAtual="${paginaAtual}"
				totalPaginas="${totalPaginas}" />

		</div>
	</section>

</t:layout>
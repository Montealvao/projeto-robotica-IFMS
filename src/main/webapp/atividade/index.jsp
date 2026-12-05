<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<%@ taglib prefix="t" tagdir="/WEB-INF/tags"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt"%>

<t:layout titulo="pagina-atividades">

	<t:header secaoKey="label.registros" atualKey="breadcrumb.atividades">
		<h1>
			<fmt:message key="breadcrumb.atividades" />
		</h1>
		<p>
			<fmt:message key="page.atividades.desc" />
		</p>
	</t:header>

	<section class="block">
		<div class="container">

			<t:filtro actionUrl="/atividade" acao="atividade"
				placeholderKey="filtro.buscar.placeholder" valorBusca="${busca}"
				exibirTipo="true" tipoSelecionado="${tipo}" exibirSituacao="true"
				situacaoSelecionada="${situacao}" periodos="${listaPeriodos}"
				periodoSelecionado="${periodoId}" />

			<jsp:include page="/WEB-INF/includes/mensagens.jsp" />

			<c:if test="${not empty listaAtividades}">
				<h2 class="semester">
					2026/2 <span><fmt:message key="semestre.segundo" /></span>
				</h2>

				<div class="row g-4">
					<c:choose>
						<c:when test="${not empty listaAtividades}">
							<c:forEach var="atividade" items="${listaAtividades}">
								<div class="col-md-6">
									<div class="tcard">
										<div class="d-flex justify-content-between mb-2">
											<span class="badge badge-type px-2 py-1"> <c:out
													value="${atividade.tipo}" />
											</span>

											<c:choose>
												<c:when test="${atividade.situacao eq 'Concluída'}">
													<span class="badge badge-status px-2 py-1"
														style="color: var(- -neon); background: var(- -neon-dim); border-color: rgba(25, 230, 180, .35)">
														<fmt:message key="badge.concluida" />
													</span>
												</c:when>
												<c:when test="${atividade.situacao eq 'Em andamento'}">
													<span class="badge badge-status px-2 py-1"> <fmt:message
															key="badge.andamento" />
													</span>
												</c:when>
												<c:otherwise>
													<span class="badge badge-status px-2 py-1"> <fmt:message
															key="opcao.planejada" />
													</span>
												</c:otherwise>
											</c:choose>
										</div>

										<h3>
											<c:out value="${atividade.titulo}" />
										</h3>
										<p class="clamp-3">
											<c:out value="${atividade.descricao}" />
										</p>

										<hr style="border-color: var(- -line); opacity: 1">

										<div class="d-flex justify-content-between small text-muted-2">
											<span><i class="fa-regular fa-calendar me-1"></i>2026/2</span>
											<a
												href="${pageContext.request.contextPath}/atividade?acao=detalhar&id=${atividade.id}">
												<fmt:message key="btn.detalhes" /> <i
												class="fa-solid fa-arrow-right ms-1"></i>
											</a>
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
			</c:if>

			<t:paginacao urlBase="${urlPaginacao}" paginaAtual="${paginaAtual}"
				totalPaginas="${totalPaginas}" />

		</div>
	</section>

</t:layout>
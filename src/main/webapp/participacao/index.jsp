<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<%@ taglib prefix="t" tagdir="/WEB-INF/tags"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt"%>

<t:layout titulo="navbar.participacoes">

	<t:header secaoKey="label.equipe" paiKey="navbar.participacoes"
		paiUrl="/participacao?acao=participacao"
		atualKey="navbar.participacoes">
		<h1>
			<fmt:message key="navbar.participacoes" />
		</h1>
		<p>
			<fmt:message key="page.participacoes.desc" />
		</p>
	</t:header>

	<section class="block">
		<div class="container">

			<t:filtro actionUrl="/participacao" acao="participacao"
				placeholderKey="filtro.buscar.participacao.placeholder"
				valorBusca="${busca}"
				periodos="${listaPeriodos}" periodoSelecionado="${periodoId}" />

			<c:choose>
				<c:when test="${not empty listaParticipacoes}">
					<div class="row g-4">
						<c:forEach var="p" items="${listaParticipacoes}">
							<div class="col-md-6 col-lg-4">
								<div class="tcard h-100 d-flex flex-column justify-content-between">
									<div>
										<div class="d-flex justify-content-between align-items-start gap-2 mb-3">
											<span class="badge badge-type px-2 py-1">
												<c:choose>
													<c:when test="${p.atividadeTipo eq 'Projeto'}"><fmt:message key="badge.projeto" /></c:when>
													<c:when test="${p.atividadeTipo eq 'Estágio'}"><fmt:message key="badge.estagio" /></c:when>
													<c:when test="${p.atividadeTipo eq 'Tarefa'}"><fmt:message key="opcao.tarefa" /></c:when>
													<c:when test="${p.atividadeTipo eq 'Oficina'}"><fmt:message key="opcao.oficina" /></c:when>
													<c:when test="${p.atividadeTipo eq 'Palestra'}"><fmt:message key="opcao.palestra" /></c:when>
													<c:when test="${p.atividadeTipo eq 'Evento'}"><fmt:message key="opcao.evento" /></c:when>
													<c:when test="${p.atividadeTipo eq 'Competição'}"><fmt:message key="badge.competicao" /></c:when>
													<c:when test="${p.atividadeTipo eq 'Visita'}"><fmt:message key="opcao.visita" /></c:when>
													<c:otherwise><c:out value="${p.atividadeTipo}" /></c:otherwise>
												</c:choose>
											</span>

											<c:if test="${not empty p.funcao}">
												<span class="badge badge-status px-2 py-1">
													<c:out value="${p.funcao}" />
												</span>
											</c:if>
										</div>

										<h3 class="h5 mb-1">
											<a href="${pageContext.request.contextPath}/estudante?acao=detalhar&id=${p.estudanteId}">
												<c:out value="${p.estudanteNome}" />
											</a>
										</h3>

										<p class="small mb-3">
											<i class="fa-solid fa-microchip me-1"></i>
											<a href="${pageContext.request.contextPath}/atividade?acao=detalhar&id=${p.atividadeId}">
												<c:out value="${p.atividadeTitulo}" />
											</a>
										</p>

										<c:if test="${not empty p.descricaoContribuicao}">
											<p class="text-muted-2 mb-0">
												<c:out value="${p.descricaoContribuicao}" />
											</p>
										</c:if>
									</div>
								</div>
							</div>
						</c:forEach>
					</div>
				</c:when>
				<c:otherwise>
					<jsp:include page="/WEB-INF/includes/lista-vazia.jsp" />
				</c:otherwise>
			</c:choose>

			<t:paginacao urlBase="${urlPaginacao}"
				paginaAtual="${paginaAtual}" totalPaginas="${totalPaginas}" />

		</div>
	</section>

</t:layout>
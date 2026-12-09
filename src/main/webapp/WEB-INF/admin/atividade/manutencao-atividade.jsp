<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<%@ taglib prefix="t" tagdir="/WEB-INF/tags"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/fmt" prefix="fmt"%>

<t:layout titulo="navbar.manutencao.atividades">

	<t:header secaoKey="breadcrumb.gerenciar" paiKey="breadcrumb.gerenciar"
		paiUrl="#" atualKey="navbar.manutencao.atividades">
		<h1>
			<fmt:message key="navbar.manutencao.atividades" />
		</h1>
		<p>
			<fmt:message key="page.manutencao.atividades.desc" />
		</p>
	</t:header>

	<section class="block">
		<div class="container">

			<t:filtro actionUrl="/atividade" acao="admin-atividade"
				placeholderKey="filtro.buscar.placeholder" valorBusca="${busca}"
				exibirTipo="true" tipoSelecionado="${tipo}" exibirSituacao="true"
				situacaoSelecionada="${situacao}" periodos="${listaPeriodos}"
				periodoSelecionado="${periodoId}" />

			<jsp:include page="/WEB-INF/includes/mensagens.jsp" />

			<div class="d-flex justify-content-end mb-3">
				<a href="${pageContext.request.contextPath}/atividade?acao=criar"
					class="btn btn-neon btn-sm"> <i
					class="fa-solid fa-diagram-project me-1"></i> <fmt:message
						key="atividade.titulo.criar" />
				</a>
			</div>

			<div class="table-wrap table-responsive">
				<table class="table table-tech table-hover">
					<c:choose>
						<c:when test="${not empty listaAtividades}">
							<thead>
								<tr>
									<th><fmt:message key="tabela.id" /></th>
									<th><fmt:message key="tabela.titulo" /></th>
									<th><fmt:message key="tabela.tipo" /></th>
									<th><fmt:message key="tabela.situacao" /></th>
									<th><fmt:message key="tabela.periodos" /></th>
									<th class="text-center"><fmt:message
											key="tabela.participantes" /></th>
									<th class="text-end"><fmt:message key="tabela.acoes" /></th>
								</tr>
							</thead>

							<tbody>
								<c:forEach var="atividade" items="${listaAtividades}">
									<tr>
										<td><c:out value="${atividade.id}" /></td>
										<td><c:out value="${atividade.titulo}" /></td>
										<td><span class="badge badge-type px-2 py-1"> <c:choose>
													<c:when test="${atividade.tipo eq 'Projeto'}">
														<fmt:message key="badge.projeto" />
													</c:when>
													<c:when test="${atividade.tipo eq 'Estágio'}">
														<fmt:message key="badge.estagio" />
													</c:when>
													<c:when test="${atividade.tipo eq 'Tarefa'}">
														<fmt:message key="opcao.tarefa" />
													</c:when>
													<c:when test="${atividade.tipo eq 'Oficina'}">
														<fmt:message key="opcao.oficina" />
													</c:when>
													<c:when test="${atividade.tipo eq 'Palestra'}">
														<fmt:message key="opcao.palestra" />
													</c:when>
													<c:when test="${atividade.tipo eq 'Evento'}">
														<fmt:message key="opcao.evento" />
													</c:when>
													<c:when test="${atividade.tipo eq 'Competição'}">
														<fmt:message key="badge.competicao" />
													</c:when>
													<c:when test="${atividade.tipo eq 'Visita'}">
														<fmt:message key="opcao.visita" />
													</c:when>
													<c:otherwise>
														<c:out value="${atividade.tipo}" />
													</c:otherwise>
												</c:choose>
										</span></td>
										<td><span class="badge badge-status px-2 py-1"> <c:choose>
													<c:when test="${atividade.situacao eq 'Planejada'}">
														<fmt:message key="opcao.planejada" />
													</c:when>
													<c:when test="${atividade.situacao eq 'Em andamento'}">
														<fmt:message key="badge.andamento" />
													</c:when>
													<c:when test="${atividade.situacao eq 'Concluída'}">
														<fmt:message key="badge.concluida" />
													</c:when>
													<c:otherwise>
														<c:out value="${atividade.situacao}" />
													</c:otherwise>
												</c:choose>
										</span></td>
										<td>2026/1 · 2026/2</td>
										<td class="text-center">4</td>
										<td class="text-end"><t:botoesAcao urlBase="/atividade"
												id="${atividade.id}" /></td>
									</tr>
								</c:forEach>
						</c:when>
						<c:otherwise>
							<jsp:include page="/WEB-INF/includes/lista-vazia.jsp" />
						</c:otherwise>
					</c:choose>
					</tbody>

				</table>
			</div>

			<div class="side-note mt-4">
				<strong><fmt:message key="nota.integridade" /></strong><br>
				<fmt:message key="nota.integridade.atividade.desc" />
			</div>

			<t:paginacao urlBase="${urlPaginacao}" paginaAtual="${paginaAtual}"
				totalPaginas="${totalPaginas}" />

		</div>
	</section>

</t:layout>
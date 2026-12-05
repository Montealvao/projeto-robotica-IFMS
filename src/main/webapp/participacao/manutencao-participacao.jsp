<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<%@ taglib prefix="t" tagdir="/WEB-INF/tags"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt"%>

<t:layout titulo="navbar.manutencao.participacoes">

	<t:header secaoKey="breadcrumb.gerenciar"
		paiKey="breadcrumb.gerenciar" paiUrl="#"
		atualKey="navbar.manutencao.participacoes">
		<h1>
			<fmt:message key="navbar.manutencao.participacoes" />
		</h1>
		<p>
			<fmt:message key="page.manutencao.participacoes.desc" />
		</p>
	</t:header>

	<section class="block">
		<div class="container">

			<jsp:include page="/WEB-INF/includes/mensagens.jsp" />

			<t:filtro actionUrl="/participacao" acao="admin-participacao"
				placeholderKey="filtro.buscar.participacao.placeholder"
				valorBusca="${busca}"
				periodos="${listaPeriodos}" periodoSelecionado="${periodoId}" />

			<div class="d-flex justify-content-end mb-3">
				<a href="${pageContext.request.contextPath}/participacao?acao=criar"
					class="btn btn-neon btn-sm">
					<i class="fa-solid fa-user-plus me-1"></i>
					<fmt:message key="navbar.associar.participacao" />
				</a>
			</div>

			<c:choose>
				<c:when test="${not empty listaParticipacoes}">
					<div class="table-wrap table-responsive">
						<table class="table table-tech table-hover">
							<thead>
								<tr>
									<th><fmt:message key="tabela.estudante" /></th>
									<th><fmt:message key="label.atividade" /></th>
									<th><fmt:message key="tabela.funcao" /></th>
									<th><fmt:message key="tabela.contribuicao" /></th>
									<th class="text-end"><fmt:message key="tabela.acoes" /></th>
								</tr>
							</thead>
							<tbody>
								<c:forEach var="p" items="${listaParticipacoes}">
									<tr>
										<td>
											<a href="${pageContext.request.contextPath}/estudante?acao=detalhar&id=${p.estudanteId}">
												<c:out value="${p.estudanteNome}" />
											</a>
										</td>
										<td>
											<a href="${pageContext.request.contextPath}/atividade?acao=detalhar&id=${p.atividadeId}">
												<c:out value="${p.atividadeTitulo}" />
											</a>
										</td>
										<td>
											<c:choose>
												<c:when test="${not empty p.funcao}">
													<c:out value="${p.funcao}" />
												</c:when>
												<c:otherwise>—</c:otherwise>
											</c:choose>
										</td>
										<td>
											<c:choose>
												<c:when test="${not empty p.descricaoContribuicao}">
													<c:out value="${p.descricaoContribuicao}" />
												</c:when>
												<c:otherwise>—</c:otherwise>
											</c:choose>
										</td>
										<td class="text-end text-nowrap">
											<a href="${pageContext.request.contextPath}/participacao?acao=editar&estudanteId=${p.estudanteId}&atividadeId=${p.atividadeId}"
												class="btn btn-sm btn-outline-light me-1"
												title="<fmt:message key='botao.editar' />">
												<i class="fa-solid fa-pen"></i>
											</a>
											<a href="${pageContext.request.contextPath}/participacao?acao=excluir&estudanteId=${p.estudanteId}&atividadeId=${p.atividadeId}"
												class="btn btn-sm btn-outline-danger"
												title="<fmt:message key='botao.excluir' />"
												onclick="return confirm('<fmt:message key="confirmacao.exclusao" />');">
												<i class="fa-solid fa-trash"></i>
											</a>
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
				<fmt:message key="nota.integridade.participacao.desc" />
			</div>

			<t:paginacao urlBase="${urlPaginacao}"
				paginaAtual="${paginaAtual}" totalPaginas="${totalPaginas}" />

		</div>
	</section>

</t:layout>
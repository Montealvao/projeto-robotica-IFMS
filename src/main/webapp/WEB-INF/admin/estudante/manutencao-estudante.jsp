<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<%@ taglib prefix="t" tagdir="/WEB-INF/tags"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/fmt" prefix="fmt"%>

<t:layout titulo="manutencao estudantes">

	<t:header secaoKey="breadcrumb.gerenciar" paiKey="breadcrumb.gerenciar"
		paiUrl="#" atualKey="pagina.manutencao.estudantes">
		<h1>
			<fmt:message key="pagina.manutencao.estudantes" />
		</h1>
		<p>
			<fmt:message key="pagina.manutencao.estudantes.desc" />
		</p>
	</t:header>

	<section class="block">
		<div class="container">

			<t:filtro actionUrl="/estudante" acao="admin-estudante"
				placeholderKey="filtro.buscar.estudante.placeholder"
				valorBusca="${busca}" periodos="${listaPeriodos}"
				periodoSelecionado="${periodoId}" />

			<jsp:include page="/WEB-INF/includes/mensagens.jsp" />

			<div class="d-flex justify-content-end mb-3">
				<a href="${pageContext.request.contextPath}/estudante?acao=criar"
					class="btn btn-neon btn-sm"> <i
					class="fa-solid fa-user-plus me-1"></i> <fmt:message
						key="botao.novo.estudante" />
				</a>
			</div>

			<div class="table-wrap table-responsive">
				<table class="table table-tech table-hover">
					<thead>
						<tr>
							<th class="d-none d-md-table-cell"><fmt:message
									key="tabela.id" /></th>
							<th><fmt:message key="tabela.foto" /></th>
							<th><fmt:message key="tabela.nome" /></th>
							<th><fmt:message key="tabela.participacoes" /></th>
							<th><fmt:message key="usuario.email" /></th>
							<th class="text-center"><fmt:message key="usuario.status" /></th>
							<th class="text-center"><fmt:message key="tabela.acoes" /></th>
						</tr>
					</thead>

					<tbody>
						<c:choose>
							<c:when test="${not empty listaEstudantes}">
								<c:forEach var="estudante" items="${listaEstudantes}">
	<tr>
		<td class="d-none d-md-table-cell">
			<c:out value="${estudante.id}" />
		</td>
		<td>
			<c:choose>
				<c:when test="${not empty estudante.foto}">
					<img
						src="${pageContext.request.contextPath}/${estudante.foto}"
						alt="<c:out value='${estudante.nome}' />"
						class="rounded-circle object-fit-cover border border-secondary"
						style="width: 50px; height: 50px;">
				</c:when>
				<c:otherwise>
					<div class="avatar flex-shrink-0">
						<i class="fa-solid fa-user"></i>
					</div>
				</c:otherwise>
			</c:choose>
		</td>
		<td><c:out value="${estudante.nome}" /></td>
		<td><c:out value="${estudante.totalParticipacoes}" /></td>
		<td><c:out value="${estudante.email}" /></td>
		<td class="text-center">
			<t:botaoStatus url="/estudante"
				id="${estudante.id}"
				ativo="${estudante.ativo}" />
		</td>
		<td class="text-end">
			<t:botoesAcao urlBase="/estudante"
				id="${estudante.id}" />
		</td>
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
				<fmt:message key="nota.integridade.desc" />
			</div>

			<t:paginacao urlBase="/estudante?acao=admin-estudante"
				paginaAtual="${paginaAtual}" totalPaginas="${totalPaginas}" />

		</div>
	</section>

</t:layout>
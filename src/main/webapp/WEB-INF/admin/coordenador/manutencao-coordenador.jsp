<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<%@ taglib prefix="t" tagdir="/WEB-INF/tags"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt"%>

<t:layout titulo="manutencao coordenadores">

	<t:header secaoKey="breadcrumb.gerenciar" paiKey="breadcrumb.gerenciar"
		paiUrl="#" atualKey="pagina.manutencao.coordenadores">
		<h1>
			<fmt:message key="pagina.manutencao.coordenadores" />
		</h1>
		<p>
			<fmt:message key="pagina.manutencao.coordenadores.desc" />
		</p>
	</t:header>

	<section class="block">
		<div class="container">

			<t:filtro actionUrl="/coordenador" acao="admin-coordenador"
				placeholderKey="filtro.buscar.coordenador.placeholder"
				valorBusca="${busca}" periodos="${listaPeriodos}"
				periodoSelecionado="${periodoId}" />

			<jsp:include page="/WEB-INF/includes/mensagens.jsp" />

			<div class="d-flex justify-content-end mb-3">
				<a href="${pageContext.request.contextPath}/coordenador?acao=criar"
					class="btn btn-neon btn-sm"> <i
					class="fa-solid fa-user-plus me-1"></i> <fmt:message
						key="coordenador.novo.titulo" />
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
			<th><fmt:message key="tabela.atividades" /></th>
			<th><fmt:message key="usuario.email" /></th>
			<th class="text-center"><fmt:message key="usuario.status" /></th>
			<th class="text-center"><fmt:message key="tabela.acoes" /></th>
		</tr>
	</thead>
	<tbody>
		<c:choose>
			<c:when test="${not empty listaCoordenadores}">
				<c:forEach var="coordenador" items="${listaCoordenadores}">
					<tr>
						<td class="d-none d-md-table-cell"><c:out
								value="${coordenador.id}" /></td>
						<td><c:choose>
								<c:when test="${not empty coordenador.foto}">
									<img
										src="${pageContext.request.contextPath}/${coordenador.foto}"
										alt="<c:out value='${coordenador.nome}'/>"
										class="rounded-circle object-fit-cover border border-secondary"
										style="width: 50px; height: 50px;">
								</c:when>
								<c:otherwise>
									<div class="avatar flex-shrink-0">
										<i class="fa-solid fa-user-tie"></i>
									</div>
								</c:otherwise>
							</c:choose></td>
						<td><c:out value="${coordenador.nome}" /></td>
						<td><c:out value="${coordenador.totalAtividades}" /></td>
						<td><c:out value="${coordenador.email}" /></td>
						<td class="text-center"><t:botaoStatus url="/coordenador"
								id="${coordenador.id}" ativo="${coordenador.ativo}"
								desabilitado="${coordenador.id == sessionScope.coordenadorId}" />
						</td>
						<td class="text-end"><t:botoesAcao urlBase="/coordenador"
								id="${coordenador.id}" /></td>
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
				<fmt:message key="nota.integridade.coordenador.desc" />
			</div>

			<t:paginacao urlBase="${urlPaginacao}" paginaAtual="${paginaAtual}"
				totalPaginas="${totalPaginas}" />

		</div>
	</section>

</t:layout>
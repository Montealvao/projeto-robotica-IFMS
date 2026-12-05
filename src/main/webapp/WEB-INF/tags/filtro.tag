<%@ tag language="java" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt"%>

<%@ attribute name="actionUrl" required="true" type="java.lang.String"%>
<%@ attribute name="acao" required="true" type="java.lang.String"%>
<%@ attribute name="placeholderKey" required="true" type="java.lang.String"%>
<%@ attribute name="valorBusca" required="false" type="java.lang.String"%>

<%@ attribute name="exibirTipo" required="false" type="java.lang.Boolean"%>
<%@ attribute name="tipoSelecionado" required="false" type="java.lang.String"%>

<%@ attribute name="exibirSituacao" required="false" type="java.lang.Boolean"%>
<%@ attribute name="situacaoSelecionada" required="false" type="java.lang.String"%>

<%@ attribute name="periodos" required="false" type="java.util.Collection"%>
<%@ attribute name="periodoSelecionado" required="false" type="java.lang.Long"%>

<fmt:message key="${placeholderKey}" var="placeholderTexto" />

<%-- fechar coluna com 12 --%>
<c:choose>
	<c:when test="${exibirTipo and exibirSituacao}">
		<c:set var="colBusca" value="col-md-4" />
	</c:when>
	<c:when test="${not empty periodos}">
		<c:set var="colBusca" value="col-md-7" />
	</c:when>
	<c:otherwise>
		<c:set var="colBusca" value="col-md-10" />
	</c:otherwise>
</c:choose>

<form action="${pageContext.request.contextPath}${actionUrl}" method="get" class="filter-bar mb-4">
	<input type="hidden" name="acao" value="${acao}" />

	<div class="row g-2 align-items-end">
		<div class="${colBusca}">
			<label for="busca-filtro" class="form-label">
				<fmt:message key="filtro.buscar" />
			</label>
			<input type="text" class="form-control" id="busca-filtro" name="busca"
				placeholder="${placeholderTexto}" value="<c:out value='${valorBusca}' />" />
		</div>

		<c:if test="${exibirTipo}">
			<div class="col-md-2">
				<label for="filtro-tipo" class="form-label">
					<fmt:message key="filtro.tipo" />
				</label>
				<select class="form-select" id="filtro-tipo" name="tipo">
					<option value=""><fmt:message key="opcao.todos" /></option>
					<option value="Projeto" ${tipoSelecionado eq 'Projeto' ? 'selected' : ''}>
						<fmt:message key="badge.projeto" />
					</option>
					<option value="Estágio" ${tipoSelecionado eq 'Estágio' ? 'selected' : ''}>
						<fmt:message key="badge.estagio" />
					</option>
					<option value="Tarefa" ${tipoSelecionado eq 'Tarefa' ? 'selected' : ''}>
						<fmt:message key="opcao.tarefa" />
					</option>
					<option value="Oficina" ${tipoSelecionado eq 'Oficina' ? 'selected' : ''}>
						<fmt:message key="opcao.oficina" />
					</option>
					<option value="Palestra" ${tipoSelecionado eq 'Palestra' ? 'selected' : ''}>
						<fmt:message key="opcao.palestra" />
					</option>
					<option value="Evento" ${tipoSelecionado eq 'Evento' ? 'selected' : ''}>
						<fmt:message key="opcao.evento" />
					</option>
					<option value="Competição" ${tipoSelecionado eq 'Competição' ? 'selected' : ''}>
						<fmt:message key="badge.competicao" />
					</option>
					<option value="Visita" ${tipoSelecionado eq 'Visita' ? 'selected' : ''}>
						<fmt:message key="opcao.visita" />
					</option>
				</select>
			</div>
		</c:if>

		<%-- Select de Situação (apenas quando exibirSituacao="true") --%>
		<c:if test="${exibirSituacao}">
			<div class="col-md-2">
				<label for="filtro-situacao" class="form-label">
					<fmt:message key="filtro.situacao" />
				</label>
				<select class="form-select" id="filtro-situacao" name="situacao">
					<option value=""><fmt:message key="opcao.todas" /></option>
					<option value="Planejada" ${situacaoSelecionada eq 'Planejada' ? 'selected' : ''}>
						<fmt:message key="opcao.planejada" />
					</option>
					<option value="Em andamento" ${situacaoSelecionada eq 'Em andamento' ? 'selected' : ''}>
						<fmt:message key="badge.andamento" />
					</option>
					<option value="Concluída" ${situacaoSelecionada eq 'Concluída' ? 'selected' : ''}>
						<fmt:message key="badge.concluida" />
					</option>
				</select>
			</div>
		</c:if>

		<c:if test="${not empty periodos}">
			<c:set var="colPeriodo" value="${(exibirTipo and exibirSituacao) ? 'col-md-2' : 'col-md-3'}" />
			<div class="${colPeriodo}">
				<label for="filtro-per" class="form-label">
					<fmt:message key="filtro.periodo" />
				</label>
				<select class="form-select" id="filtro-per" name="periodoId">
					<option value=""><fmt:message key="opcao.todos" /></option>
					<c:forEach var="periodo" items="${periodos}">
						<option value="${periodo.id}" ${periodoSelecionado eq periodo.id ? 'selected' : ''}>
							<c:out value="${periodo.descricao}" />
						</option>
					</c:forEach>
				</select>
			</div>
		</c:if>

		<div class="col-md-2 d-grid">
			<button type="submit" class="btn btn-neon">
				<i class="fa-solid fa-magnifying-glass me-1"></i>
				<fmt:message key="btn.filtrar" />
			</button>
		</div>
	</div>
</form>
<%@ tag language="java" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt"%>

<%@ attribute name="actionUrl" required="true" type="java.lang.String"%>
<%@ attribute name="acao" required="true" type="java.lang.String"%>
<%@ attribute name="placeholderKey" required="true" type="java.lang.String"%>
<%@ attribute name="valorBusca" required="false" type="java.lang.String"%>
<%@ attribute name="periodos" required="false" type="java.util.Collection"%>
<%@ attribute name="periodoSelecionado" required="false" type="java.lang.Long"%>

<form action="${pageContext.request.contextPath}${actionUrl}" method="get" class="filter-bar mb-4">
	<input type="hidden" name="acao" value="${acao}" />

	<div class="row g-2 align-items-end">
		<div class="${not empty periodos ? 'col-md-6' : 'col-md-10'}">
			<label for="filtro-busca" class="form-label">
				<fmt:message key="filtro.buscar" />
			</label>
			<input type="text"
			       class="form-control"
			       id="filtro-busca"
			       name="busca"
			       value="<c:out value='${valorBusca}' />"
			       placeholder="<fmt:message key='${placeholderKey}' />">
		</div>

		<c:if test="${not empty periodos}">
			<div class="col-md-4">
				<label for="filtro-periodo" class="form-label">
					<fmt:message key="filtro.periodo.letivo" />
				</label>
				<select class="form-select" id="filtro-periodo" name="periodoId">
					<option value=""><fmt:message key="opcao.todos" /></option>
					<c:forEach var="periodo" items="${periodos}">
						<option value="${periodo.id}" ${periodo.id == periodoSelecionado ? 'selected' : ''}>
							<c:out value="${periodo.nome}" />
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
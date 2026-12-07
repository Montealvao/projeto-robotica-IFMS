<%@ tag language="java" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt"%>

<%@ attribute name="url" required="true" type="java.lang.String"%>
<%@ attribute name="id" required="true" type="java.lang.Long"%>
<%@ attribute name="ativo" required="true" type="java.lang.Boolean"%>
<%@ attribute name="desabilitado" required="false" type="java.lang.Boolean"%>

<c:choose>
	<c:when test="${ativo}">
		<form method="post"
			action="${pageContext.request.contextPath}${url}"
			class="d-inline">
			<input type="hidden" name="acao" value="inativar">
			<input type="hidden" name="id" value="${id}">
			<button type="submit" class="btn btn-neon btn-sm"
				title="<fmt:message key='usuario.acao.inativar' />"
				${desabilitado ? 'disabled' : ''}>
				<i class="fa-solid fa-user-check"></i>
			</button>
		</form>
	</c:when>

	<c:otherwise>
		<form method="post"
			action="${pageContext.request.contextPath}${url}"
			class="d-inline">
			<input type="hidden" name="acao" value="reativar">
			<input type="hidden" name="id" value="${id}">
			<button type="submit" class="btn btn-danger-tech btn-sm"
				title="<fmt:message key='usuario.acao.reativar' />"
				${desabilitado ? 'disabled' : ''}>
				<i class="fa-solid fa-user-slash"></i>
			</button>
		</form>
	</c:otherwise>
</c:choose>
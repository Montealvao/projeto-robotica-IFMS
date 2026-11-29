<%@ tag language="java" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt"%>

<%@ attribute name="urlCancelar" required="true"%>
<%@ attribute name="salvarKey" required="false"%>
<%@ attribute name="cancelarKey" required="false"%>

<div class="d-flex gap-2">
	<button type="submit" class="btn btn-neon px-4">
		<i class="fa-solid fa-floppy-disk me-2"></i>
		<fmt:message key="${not empty salvarKey ? salvarKey : 'geral.botao.salvar'}" />
	</button>
	<a class="btn btn-ghost px-4"
		href="${pageContext.request.contextPath}${urlCancelar}"><fmt:message
			key="${not empty cancelarKey ? cancelarKey : 'geral.botao.cancelar'}" /></a>
</div>
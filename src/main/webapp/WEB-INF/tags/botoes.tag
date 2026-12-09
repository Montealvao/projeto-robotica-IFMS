<%@ tag language="java" pageEncoding="UTF-8"%>
<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt"%>

<%@ attribute name="urlCancelar" required="true" type="java.lang.String"%>

<div class="d-flex gap-2 mt-4">
	<button type="submit" class="btn btn-neon">
		<i class="fa-solid fa-floppy-disk me-2"></i>
		<fmt:message key="geral.salvar" />
	</button>
	<a href="${pageContext.request.contextPath}${urlCancelar}"
		class="btn btn-ghost px-4"> <fmt:message key="geral.cancelar" />
	</a>

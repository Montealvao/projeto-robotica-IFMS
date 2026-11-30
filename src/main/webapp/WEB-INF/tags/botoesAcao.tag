<%@ tag language="java" pageEncoding="UTF-8"%>
<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt"%>
<%@ taglib prefix="fn" uri="http://java.sun.com/jsp/jstl/functions"%>

<%@ attribute name="urlBase" required="true" type="java.lang.String"%>
<%@ attribute name="id" required="true" type="java.lang.Long"%>

<fmt:message key="confirmacao.exclusao" var="msgConfirmar" />

<a href="${pageContext.request.contextPath}${urlBase}?acao=editar&id=${id}"
   class="btn btn-ghost btn-sm me-1">
	<i class="fa-solid fa-pen me-1"></i>
	<fmt:message key="botao.editar" />
</a>
<a href="${pageContext.request.contextPath}${urlBase}?acao=excluir&id=${id}"
   class="btn btn-danger-tech btn-sm"
   data-confirm="${fn:escapeXml(msgConfirmar)}"
   onclick="return confirm(this.dataset.confirm);">
	<i class="fa-solid fa-trash-can me-1"></i>
	<fmt:message key="botao.excluir" />
</a>
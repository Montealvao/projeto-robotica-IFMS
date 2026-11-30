<%@ tag language="java" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt"%>

<%@ attribute name="urlBase" required="true" type="java.lang.String"%>
<%@ attribute name="paginaAtual" required="true" type="java.lang.Integer"%>
<%@ attribute name="totalPaginas" required="true" type="java.lang.Integer"%>

<c:if test="${totalPaginas > 1}">
	<c:set var="separador" value="${urlBase.contains('?') ? '&' : '?'}" />
	<nav class="mt-4" aria-label="Paginação">
		<ul class="pagination justify-content-center mb-0">

			<li class="page-item ${paginaAtual <= 1 ? 'disabled' : ''}">
				<a class="page-link"
				   href="${pageContext.request.contextPath}${urlBase}${separador}pagina=${paginaAtual - 1}"
				   <c:if test="${paginaAtual <= 1}">tabindex="-1" aria-disabled="true"</c:if>>
					<fmt:message key="paginacao.anterior" />
				</a>
			</li>

			<c:forEach begin="1" end="${totalPaginas}" var="i">
				<li class="page-item ${i == paginaAtual ? 'active' : ''}">
					<a class="page-link"
					   href="${pageContext.request.contextPath}${urlBase}${separador}pagina=${i}">
						${i}
					</a>
				</li>
			</c:forEach>

			<li class="page-item ${paginaAtual >= totalPaginas ? 'disabled' : ''}">
				<a class="page-link"
				   href="${pageContext.request.contextPath}${urlBase}${separador}pagina=${paginaAtual + 1}"
				   <c:if test="${paginaAtual >= totalPaginas}">tabindex="-1" aria-disabled="true"</c:if>>
					<fmt:message key="paginacao.proxima" />
				</a>
			</li>

		</ul>
	</nav>
</c:if>
<%@ tag language="java" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt"%>

<%@ attribute name="secaoKey" required="true"%>
<%@ attribute name="atualKey" required="true"%>
<%@ attribute name="paiKey" required="false"%>
<%@ attribute name="paiUrl" required="false"%>

<header class="page-head circuit-bg">
	<div class="container">
		<nav aria-label="breadcrumb">
			<ol class="breadcrumb">
				<li class="breadcrumb-item">
					<a href="${pageContext.request.contextPath}/"><fmt:message key="geral.inicio" /></a>
				</li>
				<c:if test="${not empty paiKey}">
					<li class="breadcrumb-item">
						<a href="${pageContext.request.contextPath}${paiUrl}"><fmt:message key="${paiKey}" /></a>
					</li>
				</c:if>
				<li class="breadcrumb-item active" aria-current="page">
					<fmt:message key="${atualKey}" />
				</li>
			</ol>
		</nav>
		<span class="sec-label"><fmt:message key="${secaoKey}" /></span>

		<jsp:doBody />
	</div>
</header>
<%@ tag language="java" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt"%>

<%@ attribute name="secaoKey" required="true" type="java.lang.String"%>
<%@ attribute name="paiKey" required="false" type="java.lang.String"%>
<%@ attribute name="paiUrl" required="false" type="java.lang.String"%>
<%@ attribute name="atualKey" required="false" type="java.lang.String"%>
<%@ attribute name="atualTexto" required="false" type="java.lang.String"%>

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
					<c:choose>
						<c:when test="${not empty atualTexto}">
							<c:out value="${atualTexto}" />
						</c:when>
						<c:otherwise>
							<fmt:message key="${atualKey}" />
						</c:otherwise>
					</c:choose>
				</li>
			</ol>
		</nav>
		<span class="sec-label">//<fmt:message key="${secaoKey}" /></span>

		<jsp:doBody />
	</div>
</header>
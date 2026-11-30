<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt"%>

<c:if test="${param.vazio}">
	<div class="empty-state">
		<svg class="pixel-icon" viewBox="0 0 13 11"
			shape-rendering="crispEdges" fill="currentColor"
			aria-hidden="true" focusable="false">
			<path
				d="M6 0h1v1h-1zM6 1h1v1h-1zM1 2h11v1h-11zM1 3h1v1h-1zM4 3h1v1h-1zM8 3h1v1h-1zM11 3h1v1h-1zM0 4h2v1h-2zM3 4h2v1h-2zM8 4h2v1h-2zM11 4h2v1h-2zM0 5h2v1h-2zM3 5h2v1h-2zM8 5h2v1h-2zM11 5h2v1h-2zM0 6h2v1h-2zM3 6h1v1h-1zM11 6h2v1h-2zM1 7h1v1h-1zM5 7h3v1h-3zM11 7h1v1h-1zM1 8h1v1h-1zM4 8h1v1h-1zM8 8h1v1h-1zM11 8h1v1h-1zM1 9h11v1h-11zM4 10h5v1h-5z" />
		</svg>
		<p>
			<fmt:message key="geral.vazio" />
		</p>
	</div>
</c:if>
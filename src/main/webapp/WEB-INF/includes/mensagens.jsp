<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt"%>

<%-- Mensagem de sucesso --%>
<c:if test="${not empty mensagem}">
	<div class="alert alert-success alert-dismissible fade show" role="alert">
		<i class="fa-solid fa-circle-check me-2"></i>
		<fmt:message key="${mensagem}" />
		<button type="button" class="btn-close" data-bs-dismiss="alert"
			aria-label="<fmt:message key='geral.botao.fechar' />"></button>
	</div>
	<c:remove var="mensagem" scope="session" />
</c:if>

<%-- Mensagem de erro único --%>
<c:if test="${not empty erro}">
	<div class="alert alert-danger alert-dismissible fade show" role="alert">
		<i class="fa-solid fa-circle-exclamation me-2"></i>
		<fmt:message key="${erro}" />
		<button type="button" class="btn-close" data-bs-dismiss="alert"
			aria-label="<fmt:message key='geral.botao.fechar' />"></button>
	</div>
	<c:remove var="erro" scope="session" />
</c:if>

<%-- Lista de erros de validação --%>
<c:if test="${not empty erros}">
	<div class="alert alert-danger alert-dismissible fade show" role="alert">
		<div class="d-flex align-items-center mb-1">
			<i class="fa-solid fa-triangle-exclamation me-2"></i>
			<strong><fmt:message key="geral.erro.validacao" /></strong>
		</div>
		<ul class="mb-0 ps-3">
			<c:forEach var="itemErro" items="${erros}">
				<li><fmt:message key="${itemErro}" /></li>
			</c:forEach>
		</ul>
		<button type="button" class="btn-close" data-bs-dismiss="alert"
			aria-label="<fmt:message key='geral.botao.fechar' />"></button>
	</div>
	<c:remove var="erros" scope="session" />
</c:if>
<%@ tag language="java" pageEncoding="UTF-8" body-content="empty"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt"%>

<%@ attribute name="tipo" required="true" type="java.lang.String"%>
<%@ attribute name="situacao" required="true" type="java.lang.String"%>
<%@ attribute name="classeContainer" required="false" type="java.lang.String"%>

<c:set var="containerCss"
	value="${not empty classeContainer ? classeContainer : 'd-flex flex-wrap gap-2 mb-3'}" />

<div class="${containerCss}">
	<span class="badge badge-type px-2 py-1">
		<c:choose>
			<c:when test="${tipo eq 'Projeto'}"><fmt:message key="badge.projeto" /></c:when>
			<c:when test="${tipo eq 'Estágio'}"><fmt:message key="badge.estagio" /></c:when>
			<c:when test="${tipo eq 'Tarefa'}"><fmt:message key="opcao.tarefa" /></c:when>
			<c:when test="${tipo eq 'Oficina'}"><fmt:message key="opcao.oficina" /></c:when>
			<c:when test="${tipo eq 'Palestra'}"><fmt:message key="opcao.palestra" /></c:when>
			<c:when test="${tipo eq 'Evento'}"><fmt:message key="opcao.evento" /></c:when>
			<c:when test="${tipo eq 'Competição'}"><fmt:message key="badge.competicao" /></c:when>
			<c:when test="${tipo eq 'Visita'}"><fmt:message key="opcao.visita" /></c:when>
			<c:otherwise><c:out value="${tipo}" /></c:otherwise>
		</c:choose>
	</span>

	<c:choose>
		<c:when test="${situacao eq 'Concluída'}">
			<span class="badge badge-status px-2 py-1"
				style="color: var(--neon); background: var(--neon-dim); border-color: rgba(25, 230, 180, .35)">
				<fmt:message key="badge.concluida" />
			</span>
		</c:when>
		<c:when test="${situacao eq 'Em andamento'}">
			<span class="badge badge-status px-2 py-1">
				<fmt:message key="badge.andamento" />
			</span>
		</c:when>
		<c:otherwise>
			<span class="badge badge-status px-2 py-1">
				<fmt:message key="opcao.planejada" />
			</span>
		</c:otherwise>
	</c:choose>
</div>
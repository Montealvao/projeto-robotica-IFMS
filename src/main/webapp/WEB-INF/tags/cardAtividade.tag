<%@ tag language="java" pageEncoding="UTF-8" body-content="empty"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt"%>
<%@ taglib prefix="t" tagdir="/WEB-INF/tags"%>

<%@ attribute name="atividade" required="true" type="br.edu.ifms.projetoroboticaifms.model.Atividade"%>
<%@ attribute name="colClasse" required="false" type="java.lang.String"%>

<c:set var="cssColuna" value="${not empty colClasse ? colClasse : 'col-md-6'}" />

<div class="${cssColuna}">
	<div class="tcard h-100 d-flex flex-column overflow-hidden p-0">
		<a href="${pageContext.request.contextPath}/atividade?acao=detalhar&id=${atividade.id}"
			class="text-decoration-none d-block">
			<c:choose>
				<c:when test="${not empty atividade.foto}">
					<img src="${pageContext.request.contextPath}/${atividade.foto}"
						alt="<c:out value='${atividade.titulo}' />"
						class="w-100"
						style="height: 175px; object-fit: cover; border-bottom: 1px solid var(--line);" />
				</c:when>
				<c:otherwise>
					<div class="circuit-bg d-flex align-items-center justify-content-center"
						style="height: 175px; border-bottom: 1px solid var(--line); background: linear-gradient(135deg, rgba(25,230,180,.08), rgba(10,54,99,.25));">
						<c:choose>
							<c:when test="${atividade.tipo eq 'Competição'}">
								<i class="fa-solid fa-trophy fa-2x" style="color: var(--neon); opacity: .75;"></i>
							</c:when>
							<c:when test="${atividade.tipo eq 'Oficina'}">
								<i class="fa-solid fa-microchip fa-2x" style="color: var(--neon); opacity: .75;"></i>
							</c:when>
							<c:when test="${atividade.tipo eq 'Projeto'}">
								<i class="fa-solid fa-robot fa-2x" style="color: var(--neon); opacity: .75;"></i>
							</c:when>
							<c:when test="${atividade.tipo eq 'Estágio'}">
								<i class="fa-solid fa-laptop-code fa-2x" style="color: var(--neon); opacity: .75;"></i>
							</c:when>
							<c:otherwise>
								<i class="fa-solid fa-gears fa-2x" style="color: var(--neon); opacity: .75;"></i>
							</c:otherwise>
						</c:choose>
					</div>
				</c:otherwise>
			</c:choose>
		</a>

		<div class="p-4 d-flex flex-column flex-grow-1">
			<t:badgesAtividade tipo="${atividade.tipo}" situacao="${atividade.situacao}"
				classeContainer="d-flex justify-content-between mb-2" />

			<h3>
				<c:out value="${atividade.titulo}" />
			</h3>
			<p class="clamp-3">
				<c:out value="${atividade.descricao}" />
			</p>

			<div class="mt-auto">
				<hr style="border-color: var(--line); opacity: 1">
				<div class="d-flex justify-content-between small text-muted-2">
					<span>
						<i class="fa-regular fa-calendar me-1"></i>
						<c:choose>
							<c:when test="${not empty atividade.periodosDescricao}">
								<c:out value="${atividade.periodosDescricao}" />
							</c:when>
							<c:when test="${not empty atividade.dataInicio}">
								<fmt:formatDate value="${atividade.dataInicio}" pattern="dd/MM/yyyy" />
							</c:when>
							<c:otherwise>—</c:otherwise>
						</c:choose>
					</span>
					<a href="${pageContext.request.contextPath}/atividade?acao=detalhar&id=${atividade.id}">
						<fmt:message key="btn.detalhes" />
						<i class="fa-solid fa-arrow-right"></i>
					</a>
				</div>
			</div>
		</div>
	</div>
</div>
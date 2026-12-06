<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<%@ taglib prefix="t" tagdir="/WEB-INF/tags/"%>
<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt"%>

<t:layout titulo="perfil-coordenador">

	<t:header secaoKey="label.perfil" paiKey="breadcrumb.coordenadores"
		paiUrl="/coordenador?acao=coordenador" atualTexto="${coordenador.nome}">
		<h1>
			<c:out value="${coordenador.nome}" />
		</h1>
		<p>
			<fmt:message key="page.perfil.coordenador.desc" />
		</p>
	</t:header>

	<section class="block">
		<div class="container">
			<div class="row g-4">

				<div class="col-lg-4">
					<div class="tcard text-center">

						<div class="avatar avatar-lg flex-shrink-0 mx-auto mb-3">
							<c:choose>
								<c:when test="${not empty coordenador.foto}">
									<img
										src="${pageContext.request.contextPath}/${coordenador.foto}"
										alt="<c:out value='${coordenador.nome}'/>" />
								</c:when>
								<c:otherwise>
									<i class="fa-solid fa-user-tie"></i>
								</c:otherwise>
							</c:choose>
						</div>

						<h3>
							<c:out value="${coordenador.nome}" />
						</h3>
						<hr style="border-color: var(--line); opacity: 1">
						<p class="text-start">
							<c:out value="${coordenador.minibio}" />
						</p>
					</div>
				</div>

				<div class="col-lg-8">
					<span class="sec-label"><fmt:message key="sec.trajetoria.label" /></span>
					<h2 class="sec-title">
						<fmt:message key="titulo.atividades.coordenou" />
					</h2>

					<c:choose>
						<c:when test="${not empty listaAtividades}">
							<div class="table-wrap mt-4 table-responsive">
								<table class="table table-tech table-hover">
									<thead>
										<tr>
											<th><fmt:message key="label.atividade" /></th>
											<th><fmt:message key="tabela.tipo" /></th>
											<th><fmt:message key="tabela.situacao" /></th>
											<th><fmt:message key="tabela.periodos" /></th>
										</tr>
									</thead>
									<tbody>
										<c:forEach var="ativ" items="${listaAtividades}">
											<tr>
												<td>
													<a href="${pageContext.request.contextPath}/atividade?acao=detalhar&id=${ativ.id}">
														<c:out value="${ativ.titulo}" />
													</a>
												</td>
												<td>
													<span class="badge badge-type px-2 py-1">
														<c:choose>
															<c:when test="${ativ.tipo eq 'Projeto'}"><fmt:message key="badge.projeto" /></c:when>
															<c:when test="${ativ.tipo eq 'Estágio'}"><fmt:message key="badge.estagio" /></c:when>
															<c:when test="${ativ.tipo eq 'Tarefa'}"><fmt:message key="opcao.tarefa" /></c:when>
															<c:when test="${ativ.tipo eq 'Oficina'}"><fmt:message key="opcao.oficina" /></c:when>
															<c:when test="${ativ.tipo eq 'Palestra'}"><fmt:message key="opcao.palestra" /></c:when>
															<c:when test="${ativ.tipo eq 'Evento'}"><fmt:message key="opcao.evento" /></c:when>
															<c:when test="${ativ.tipo eq 'Competição'}"><fmt:message key="badge.competicao" /></c:when>
															<c:when test="${ativ.tipo eq 'Visita'}"><fmt:message key="opcao.visita" /></c:when>
															<c:otherwise><c:out value="${ativ.tipo}" /></c:otherwise>
														</c:choose>
													</span>
												</td>
												<td>
													<c:choose>
														<c:when test="${ativ.situacao eq 'Concluída'}">
															<fmt:message key="badge.concluida" />
														</c:when>
														<c:when test="${ativ.situacao eq 'Em andamento'}">
															<fmt:message key="badge.andamento" />
														</c:when>
														<c:otherwise>
															<fmt:message key="opcao.planejada" />
														</c:otherwise>
													</c:choose>
												</td>
												<td>
													<c:choose>
														<c:when test="${not empty ativ.periodosDescricao}">
															<c:out value="${ativ.periodosDescricao}" />
														</c:when>
														<c:otherwise>—</c:otherwise>
													</c:choose>
												</td>
											</tr>
										</c:forEach>
									</tbody>
								</table>
							</div>
						</c:when>
						<c:otherwise>
							<div class="mt-4">
								<jsp:include page="/WEB-INF/includes/lista-vazia.jsp" />
							</div>
						</c:otherwise>
					</c:choose>

					<a href="${pageContext.request.contextPath}/coordenador?acao=coordenador"
						class="btn btn-ghost mt-4">
						<i class="fa-solid fa-arrow-left me-2"></i>
						<fmt:message key="btn.voltar.coordenadores" />
					</a>

				</div>
			</div>
		</div>
	</section>

</t:layout>
<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<%@ taglib prefix="t" tagdir="/WEB-INF/tags/"%>
<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt"%>

<t:layout titulo="index">

	<t:header secaoKey="label.perfil" paiKey="breadcrumb.estudantes"
		paiUrl="/estudante?acao=estudante" atualTexto="${estudante.nome}">
		<h1>
			<c:out value="${estudante.nome}" />
		</h1>
		<p>
			<fmt:message key="page.perfil.desc" />
		</p>
	</t:header>

	<section class="block">
		<div class="container">
			<div class="row g-4">

				<div class="col-lg-4">
					<div class="tcard text-center">

						<div class="avatar avatar-lg flex-shrink-0 mx-auto mb-3">
							<c:choose>
								<c:when test="${not empty estudante.foto}">
									<img src="${pageContext.request.contextPath}/${estudante.foto}"
										alt="<c:out value='${estudante.nome}'/>" />
								</c:when>
								<c:otherwise>
									<i class="fa-solid fa-user"></i>
								</c:otherwise>
							</c:choose>
						</div>

						<h3>
							<c:out value="${estudante.nome }"></c:out>
						</h3>
						<hr style="border-color: var(--line); opacity: 1">
						<p class="text-start">
							<c:out value="${estudante.minibio }"></c:out>
						</p>
					</div>
				</div>

				<div class="col-lg-8">
					<span class="sec-label"><fmt:message
							key="sec.trajetoria.label" /></span>
					<h2 class="sec-title">
						<fmt:message key="titulo.atividades.participou" />
					</h2>

					<c:choose>
						<c:when test="${not empty listaParticipacoes}">
							<div class="table-wrap mt-4 table-responsive">
								<table class="table table-tech table-hover">
									<thead>
										<tr>
											<th><fmt:message key="label.atividade" /></th>
											<th><fmt:message key="tabela.tipo" /></th>
											<th><fmt:message key="tabela.periodos" /></th>
											<th><fmt:message key="tabela.funcao" /></th>
											<th><fmt:message key="tabela.contribuicao" /></th>
										</tr>
									</thead>
									<tbody>
										<c:forEach var="p" items="${listaParticipacoes}">
											<tr>
												<td><a
													href="${pageContext.request.contextPath}/atividade?acao=detalhar&id=${p.atividadeId}">
														<c:out value="${p.atividadeTitulo}" />
												</a></td>
												<td><span class="badge badge-type px-2 py-1"> <c:choose>
															<c:when test="${p.atividadeTipo eq 'Projeto'}">
																<fmt:message key="badge.projeto" />
															</c:when>
															<c:when test="${p.atividadeTipo eq 'Estágio'}">
																<fmt:message key="badge.estagio" />
															</c:when>
															<c:when test="${p.atividadeTipo eq 'Tarefa'}">
																<fmt:message key="opcao.tarefa" />
															</c:when>
															<c:when test="${p.atividadeTipo eq 'Oficina'}">
																<fmt:message key="opcao.oficina" />
															</c:when>
															<c:when test="${p.atividadeTipo eq 'Palestra'}">
																<fmt:message key="opcao.palestra" />
															</c:when>
															<c:when test="${p.atividadeTipo eq 'Evento'}">
																<fmt:message key="opcao.evento" />
															</c:when>
															<c:when test="${p.atividadeTipo eq 'Competição'}">
																<fmt:message key="badge.competicao" />
															</c:when>
															<c:when test="${p.atividadeTipo eq 'Visita'}">
																<fmt:message key="opcao.visita" />
															</c:when>
															<c:otherwise>
																<c:out value="${p.atividadeTipo}" />
															</c:otherwise>
														</c:choose>
												</span></td>
												<td><c:choose>
														<c:when test="${not empty p.periodosDescricao}">
															<c:out value="${p.periodosDescricao}" />
														</c:when>
														<c:otherwise>—</c:otherwise>
													</c:choose></td>
												<td><c:choose>
														<c:when test="${not empty p.funcao}">
															<c:out value="${p.funcao}" />
														</c:when>
														<c:otherwise>—</c:otherwise>
													</c:choose></td>
												<td><c:choose>
														<c:when test="${not empty p.descricaoContribuicao}">
															<c:out value="${p.descricaoContribuicao}" />
														</c:when>
														<c:otherwise></c:otherwise>
													</c:choose></td>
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

					<a
						href="${pageContext.request.contextPath}/estudante?acao=estudante"
						class="btn btn-ghost mt-4"> <i
						class="fa-solid fa-arrow-left me-2"></i> <fmt:message
							key="btn.voltar.estudantes" />
					</a>

				</div>
			</div>
		</div>
	</section>

</t:layout>
<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<%@ taglib prefix="t" tagdir="/WEB-INF/tags"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt"%>

<t:layout titulo="relatorio.atividades.titulo">

	<t:header secaoKey="breadcrumb.gerenciar"
		paiKey="breadcrumb.gerenciar" paiUrl="#"
		atualKey="relatorio.atividades.titulo">
		<h1>
			<fmt:message key="relatorio.atividades.titulo" />
		</h1>
		<p>
			<fmt:message key="relatorio.atividades.desc" />
		</p>
	</t:header>

	<section class="block">
		<div class="container">

			<form action="${pageContext.request.contextPath}/atividade" method="get" class="filter-bar mb-4 no-print">
				<input type="hidden" name="acao" value="relatorio-atividades" />

				<div class="row g-2 align-items-end">
					<div class="col-md-9">
						<label for="filtro-per-relatorio" class="form-label">
							<fmt:message key="filtro.periodo" />
						</label>
						<select class="form-select" id="filtro-per-relatorio" name="periodoId">
							<option value="" ${empty periodoId ? 'selected' : ''}>
								<fmt:message key="opcao.todos" />
							</option>
							<c:forEach var="periodo" items="${listaPeriodos}">
								<option value="${periodo.id}" ${periodoId eq periodo.id ? 'selected' : ''}>
									<c:out value="${periodo.descricao}" />
								</option>
							</c:forEach>
						</select>
					</div>

					<div class="col-md-3 d-grid">
						<button type="submit" class="btn btn-neon">
							<i class="fa-solid fa-magnifying-glass me-1"></i>
							<fmt:message key="btn.filtrar" />
						</button>
					</div>
				</div>
			</form>

			<div class="d-flex justify-content-between align-items-end flex-wrap gap-2 mb-4">
				<div>
					<span class="sec-label"><fmt:message key="label.registros" /></span>
					<h2 class="sec-title mb-1">
						<c:choose>
							<c:when test="${not empty periodoSelecionadoObj}">
								<fmt:message key="filtro.periodo" />: <c:out value="${periodoSelecionadoObj.descricao}" />
							</c:when>
							<c:otherwise>
								<fmt:message key="navbar.atividades" />
							</c:otherwise>
						</c:choose>
					</h2>
					<p class="text-muted-2 small mb-0">
						<strong>${listaAtividades.size()}</strong> <fmt:message key="relatorio.atividades.total" />
					</p>
				</div>

				<div class="d-flex gap-2 no-print">
					<button type="button" class="btn btn-ghost btn-sm" onclick="window.print();">
						<i class="fa-solid fa-print me-2"></i><fmt:message key="relatorio.atividades.imprimir" />
					</button>
				</div>
			</div>

			<c:choose>
				<c:when test="${not empty listaAtividades}">
					<fmt:message key="tabela.estudante" var="lblEstudante" />
					<fmt:message key="tabela.funcao" var="lblFuncao" />
					<fmt:message key="tabela.contribuicao" var="lblContribuicao" />
					<fmt:message key="tabela.titulo" var="lblTitulo" />
					<fmt:message key="label.data" var="lblData" />
					<fmt:message key="label.descricao" var="lblDescricao" />

					<div class="d-flex flex-column gap-4">
						<c:forEach var="ativ" items="${listaAtividades}">
							<div class="tcard">
								<div class="d-flex flex-wrap justify-content-between align-items-start gap-2 mb-3">
									<div>
										<div class="d-flex flex-wrap gap-2 mb-2">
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

											<c:choose>
												<c:when test="${ativ.situacao eq 'Concluída'}">
													<span class="badge badge-status px-2 py-1"
														style="color:var(--neon);background:var(--neon-dim);border-color:rgba(25,230,180,.35)">
														<fmt:message key="badge.concluida" />
													</span>
												</c:when>
												<c:when test="${ativ.situacao eq 'Em andamento'}">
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

										<h3 class="h4 mb-1">
											<a href="${pageContext.request.contextPath}/atividade?acao=detalhar&id=${ativ.id}">
												<c:out value="${ativ.titulo}" />
											</a>
										</h3>
									</div>

									<div class="text-md-end small text-muted-2">
										<div>
											<strong><fmt:message key="info.coordenador" />:</strong>
											<c:choose>
												<c:when test="${not empty ativ.coordenadorNome}">
													<a href="${pageContext.request.contextPath}/coordenador?acao=detalhar&id=${ativ.coordenadorId}">
														<c:out value="${ativ.coordenadorNome}" />
													</a>
												</c:when>
												<c:otherwise>—</c:otherwise>
											</c:choose>
										</div>
										<div>
											<strong><fmt:message key="info.periodos" />:</strong>
											<c:choose>
												<c:when test="${not empty ativ.periodos}">
													<c:forEach var="per" items="${ativ.periodos}" varStatus="st">
														<c:out value="${per.descricao}" /><c:if test="${not st.last}"> · </c:if>
													</c:forEach>
												</c:when>
												<c:otherwise>—</c:otherwise>
											</c:choose>
										</div>
										<div>
											<strong><fmt:message key="info.inicio" />:</strong>
											<c:choose>
												<c:when test="${not empty ativ.dataInicio}">
													<fmt:formatDate value="${ativ.dataInicio}" pattern="dd/MM/yyyy" />
												</c:when>
												<c:otherwise>—</c:otherwise>
											</c:choose>
											<c:if test="${not empty ativ.dataFim}">
												· <strong><fmt:message key="info.termino" />:</strong>
												<fmt:formatDate value="${ativ.dataFim}" pattern="dd/MM/yyyy" />
											</c:if>
										</div>
									</div>
								</div>

								<c:if test="${not empty ativ.descricao}">
									<p class="text-muted-2 mb-4">
										<c:out value="${ativ.descricao}" />
									</p>
								</c:if>

								<div class="row g-4">
									<div class="col-lg-7">
										<h4 class="h6 text-uppercase mb-2">
											<i class="fa-solid fa-users me-1"></i>
											<fmt:message key="titulo.participantes" /> (${ativ.participacoes.size()})
										</h4>
										<c:choose>
											<c:when test="${not empty ativ.participacoes}">
												<div class="table-wrap table-responsive">
													<table class="table table-tech table-hover table-stack mb-0">
														<thead>
															<tr>
																<th><fmt:message key="tabela.estudante" /></th>
																<th class="col-fit"><fmt:message key="tabela.funcao" /></th>
																<th><fmt:message key="tabela.contribuicao" /></th>
															</tr>
														</thead>
														<tbody>
															<c:forEach var="p" items="${ativ.participacoes}">
																<tr>
																	<td data-label="${lblEstudante}">
																		<a href="${pageContext.request.contextPath}/estudante?acao=detalhar&id=${p.estudanteId}">
																			<c:out value="${p.estudanteNome}" />
																		</a>
																	</td>
																	<td class="col-fit" data-label="${lblFuncao}">
																		<c:out value="${not empty p.funcao ? p.funcao : '—'}" />
																	</td>
																	<td data-label="${lblContribuicao}">
																		<c:out value="${not empty p.descricaoContribuicao ? p.descricaoContribuicao : '—'}" />
																	</td>
																</tr>
															</c:forEach>
														</tbody>
													</table>
												</div>
											</c:when>
											<c:otherwise>
												<p class="small text-muted-2 mb-0">
													<fmt:message key="relatorio.atividades.sem.participantes" />
												</p>
											</c:otherwise>
										</c:choose>
									</div>

									<div class="col-lg-5">
										<h4 class="h6 text-uppercase mb-2">
											<i class="fa-solid fa-trophy me-1"></i>
											<fmt:message key="titulo.conquistas" /> (${ativ.conquistas.size()})
										</h4>
										<c:choose>
											<c:when test="${not empty ativ.conquistas}">
												<div class="table-wrap table-responsive">
													<table class="table table-tech table-hover table-stack mb-0">
														<thead>
															<tr>
																<th><fmt:message key="tabela.titulo" /></th>
																<th class="col-fit"><fmt:message key="label.data" /></th>
																<th><fmt:message key="label.descricao" /></th>
															</tr>
														</thead>
														<tbody>
															<c:forEach var="conq" items="${ativ.conquistas}">
																<tr>
																	<td data-label="${lblTitulo}">
																		<c:out value="${conq.titulo}" />
																	</td>
																	<td class="col-fit text-nowrap" data-label="${lblData}">
																		<c:choose>
																			<c:when test="${not empty conq.data}">
																				<fmt:formatDate value="${conq.data}" pattern="dd/MM/yyyy" />
																			</c:when>
																			<c:otherwise>—</c:otherwise>
																		</c:choose>
																	</td>
																	<td data-label="${lblDescricao}">
																		<c:out value="${not empty conq.descricao ? conq.descricao : '—'}" />
																	</td>
																</tr>
															</c:forEach>
														</tbody>
													</table>
												</div>
											</c:when>
											<c:otherwise>
												<p class="small text-muted-2 mb-0">
													<fmt:message key="relatorio.atividades.sem.conquistas" />
												</p>
											</c:otherwise>
										</c:choose>
									</div>
								</div>
							</div>
						</c:forEach>
					</div>
				</c:when>
				<c:otherwise>
					<jsp:include page="/WEB-INF/includes/lista-vazia.jsp" />
				</c:otherwise>
			</c:choose>

		</div>
	</section>

</t:layout>
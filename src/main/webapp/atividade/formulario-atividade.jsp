<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<%@ taglib prefix="t" tagdir="/WEB-INF/tags"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt"%>

<c:set var="tituloPaginaKey"
	value="${not empty atividade ? 'atividade.titulo.editar' : 'atividade.titulo.criar'}" />

<t:layout titulo="${tituloPaginaKey}">

	<t:header secaoKey="breadcrumb.gerenciar"
		paiKey="breadcrumb.gerenciar" paiUrl="#"
		atualKey="${tituloPaginaKey}">
		<h1>
			<fmt:message key="${tituloPaginaKey}" />
		</h1>
		<p>
			<fmt:message key="page.nova.atividade.desc" />
		</p>
	</t:header>

	<section class="block">
		<div class="container">

			<jsp:include page="/WEB-INF/includes/mensagens.jsp" />

			<div class="row g-4">
				<div class="col-lg-8">
					<div class="form-panel">
						<form action="${pageContext.request.contextPath}/atividade" method="post">
							<input type="hidden" name="acao" value="salvar" />
							<c:if test="${not empty atividade}">
								<input type="hidden" name="id" value="${atividade.id}" />
							</c:if>

							<fmt:message key="form.titulo.atividade.placeholder" var="placeholderTitulo" />
							<fmt:message key="form.descricao.placeholder" var="placeholderDescricao" />

							<div class="row g-3">
								<div class="col-md-8">
									<label for="titulo" class="form-label">
										<fmt:message key="form.titulo" /> *
									</label>
									<input type="text" class="form-control" id="titulo" name="titulo"
										placeholder="${placeholderTitulo}"
										value="<c:out value='${atividade.titulo}' />" required />
								</div>

								<div class="col-md-4">
									<label for="tipo" class="form-label">
										<fmt:message key="info.tipo" /> *
									</label>
									<select class="form-select" id="tipo" name="tipo" required>
										<option value=""><fmt:message key="form.selecione" /></option>
										<option value="Projeto" ${atividade.tipo eq 'Projeto' ? 'selected' : ''}>
											<fmt:message key="badge.projeto" />
										</option>
										<option value="Estágio" ${atividade.tipo eq 'Estágio' ? 'selected' : ''}>
											<fmt:message key="badge.estagio" />
										</option>
										<option value="Tarefa" ${atividade.tipo eq 'Tarefa' ? 'selected' : ''}>
											<fmt:message key="opcao.tarefa" />
										</option>
										<option value="Oficina" ${atividade.tipo eq 'Oficina' ? 'selected' : ''}>
											<fmt:message key="opcao.oficina" />
										</option>
										<option value="Palestra" ${atividade.tipo eq 'Palestra' ? 'selected' : ''}>
											<fmt:message key="opcao.palestra" />
										</option>
										<option value="Evento" ${atividade.tipo eq 'Evento' ? 'selected' : ''}>
											<fmt:message key="opcao.evento" />
										</option>
										<option value="Competição" ${atividade.tipo eq 'Competição' ? 'selected' : ''}>
											<fmt:message key="badge.competicao" />
										</option>
										<option value="Visita" ${atividade.tipo eq 'Visita' ? 'selected' : ''}>
											<fmt:message key="opcao.visita" />
										</option>
									</select>
								</div>

								<div class="col-12">
									<label for="descricao" class="form-label">
										<fmt:message key="label.descricao" />
									</label>
									<textarea class="form-control" id="descricao" name="descricao" rows="4"
										placeholder="${placeholderDescricao}"><c:out value="${atividade.descricao}" /></textarea>
								</div>

								<div class="col-md-4">
									<label for="inicio" class="form-label">
										<fmt:message key="info.inicio" />
									</label>
									<input type="date" class="form-control" id="inicio" name="dataInicio"
										value="${atividade.dataInicio}" />
								</div>

								<div class="col-md-4">
									<label for="fim" class="form-label">
										<fmt:message key="info.termino" />
									</label>
									<input type="date" class="form-control" id="fim" name="dataFim"
										value="${atividade.dataFim}" />
								</div>

								<div class="col-md-4">
									<label for="situacao" class="form-label">
										<fmt:message key="info.situacao" /> *
									</label>
									<select class="form-select" id="situacao" name="situacao" required>
										<option value=""><fmt:message key="form.selecione" /></option>
										<option value="Planejada" ${atividade.situacao eq 'Planejada' ? 'selected' : ''}>
											<fmt:message key="opcao.planejada" />
										</option>
										<option value="Em andamento" ${atividade.situacao eq 'Em andamento' ? 'selected' : ''}>
											<fmt:message key="badge.andamento" />
										</option>
										<option value="Concluída" ${atividade.situacao eq 'Concluída' ? 'selected' : ''}>
											<fmt:message key="badge.concluida" />
										</option>
									</select>
								</div>

								<div class="col-12">
									<label for="coordenador" class="form-label">
										<fmt:message key="info.coordenador" /> *
									</label>
									<select class="form-select" id="coordenador" name="coordenadorId" required>
										<option value=""><fmt:message key="form.selecione" /></option>
										<c:forEach var="coord" items="${listaCoordenadores}">
											<option value="${coord.id}" ${atividade.coordenadorId eq coord.id ? 'selected' : ''}>
												<c:out value="${coord.nome}" />
											</option>
										</c:forEach>
									</select>
								</div>

								<div class="col-12">
									<label class="form-label d-block">
										<fmt:message key="form.periodos.letivos" /> *
									</label>
									<div class="form-check form-check-inline">
										<input class="form-check-input" type="checkbox" id="per-2025-1" value="2025/1" />
										<label class="form-check-label" for="per-2025-1">2025/1</label>
									</div>
									<div class="form-check form-check-inline">
										<input class="form-check-input" type="checkbox" id="per-2025-2" value="2025/2" />
										<label class="form-check-label" for="per-2025-2">2025/2</label>
									</div>
									<div class="form-check form-check-inline">
										<input class="form-check-input" type="checkbox" id="per-2026-1" value="2026/1" />
										<label class="form-check-label" for="per-2026-1">2026/1</label>
									</div>
									<div class="form-check form-check-inline">
										<input class="form-check-input" type="checkbox" id="per-2026-2" value="2026/2" />
										<label class="form-check-label" for="per-2026-2">2026/2</label>
									</div>
									<div class="form-text">
										<fmt:message key="form.periodos.ajuda" />
									</div>
								</div>
							</div>

							<t:botoes urlCancelar="/atividade?acao=admin-atividade"></t:botoes>
						</form>
					</div>
				</div>

				<div class="col-lg-4">
					<div class="side-note">
						<strong><fmt:message key="sidenote.atencao" /></strong><br>
						<fmt:message key="sidenote.atencao.datas" />
					</div>
				</div>
			</div>
		</div>
	</section>

</t:layout>
<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<%@ taglib prefix="t" tagdir="/WEB-INF/tags"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt"%>

<c:set var="tituloPaginaKey"
	value="${not empty atividade and not empty atividade.id ? 'atividade.titulo.editar' : 'navbar.nova.atividade'}" />

<t:layout titulo="${tituloPaginaKey}">

	<t:header secaoKey="breadcrumb.gerenciar" paiKey="breadcrumb.gerenciar"
		paiUrl="#" atualKey="${tituloPaginaKey}">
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
						<form action="${pageContext.request.contextPath}/atividade"
							method="post" enctype="multipart/form-data">
							<input type="hidden" name="acao" value="salvar" />
							<c:if test="${not empty atividade and not empty atividade.id}">
								<input type="hidden" name="id" value="${atividade.id}" />
								<input type="hidden" name="fotoAtual" value="${atividade.foto}" />
							</c:if>

							<div class="row g-3">
								<div class="col-12">
									<label for="titulo" class="form-label"> <fmt:message
											key="form.titulo" /> *
									</label>
									<fmt:message key="form.titulo.atividade.placeholder"
										var="placeholderTitulo" />
									<input type="text" class="form-control" id="titulo"
										name="titulo" placeholder="${placeholderTitulo}"
										value="<c:out value='${atividade.titulo}' />" required />
								</div>

								<div class="col-md-6">
									<label for="tipo" class="form-label"> <fmt:message
											key="info.tipo" /> *
									</label> <select class="form-select" id="tipo" name="tipo" required>
										<option value=""><fmt:message key="form.selecione" /></option>
										<option value="Projeto"
											${atividade.tipo eq 'Projeto' ? 'selected' : ''}>
											<fmt:message key="badge.projeto" />
										</option>
										<option value="Estágio"
											${atividade.tipo eq 'Estágio' ? 'selected' : ''}>
											<fmt:message key="badge.estagio" />
										</option>
										<option value="Tarefa"
											${atividade.tipo eq 'Tarefa' ? 'selected' : ''}>
											<fmt:message key="opcao.tarefa" />
										</option>
										<option value="Oficina"
											${atividade.tipo eq 'Oficina' ? 'selected' : ''}>
											<fmt:message key="opcao.oficina" />
										</option>
										<option value="Palestra"
											${atividade.tipo eq 'Palestra' ? 'selected' : ''}>
											<fmt:message key="opcao.palestra" />
										</option>
										<option value="Evento"
											${atividade.tipo eq 'Evento' ? 'selected' : ''}>
											<fmt:message key="opcao.evento" />
										</option>
										<option value="Competição"
											${atividade.tipo eq 'Competição' ? 'selected' : ''}>
											<fmt:message key="badge.competicao" />
										</option>
										<option value="Visita"
											${atividade.tipo eq 'Visita' ? 'selected' : ''}>
											<fmt:message key="opcao.visita" />
										</option>
									</select>
								</div>

								<div class="col-md-6">
									<label for="situacao" class="form-label"> <fmt:message
											key="info.situacao" /> *
									</label> <select class="form-select" id="situacao" name="situacao"
										required>
										<option value=""><fmt:message key="form.selecione" /></option>
										<option value="Planejada"
											${atividade.situacao eq 'Planejada' ? 'selected' : ''}>
											<fmt:message key="opcao.planejada" />
										</option>
										<option value="Em andamento"
											${atividade.situacao eq 'Em andamento' ? 'selected' : ''}>
											<fmt:message key="badge.andamento" />
										</option>
										<option value="Concluída"
											${atividade.situacao eq 'Concluída' ? 'selected' : ''}>
											<fmt:message key="badge.concluida" />
										</option>
									</select>
								</div>

								<div class="col-md-6">
									<label for="dataInicio" class="form-label"> <fmt:message
											key="atividade.coluna.data_inicio" /> *
									</label> <input type="date" class="form-control" id="dataInicio"
										name="dataInicio" value="${atividade.dataInicio}" required />
								</div>

								<div class="col-md-6">
									<label for="dataFim" class="form-label"> <fmt:message
											key="atividade.coluna.data_fim" />
									</label> <input type="date" class="form-control" id="dataFim"
										name="dataFim" value="${atividade.dataFim}" />
								</div>

								<div class="col-12">
									<label for="coordenadorId" class="form-label"> <fmt:message
											key="info.coordenador" /> *
									</label> <select class="form-select" id="coordenadorId"
										name="coordenadorId" required>
										<option value=""><fmt:message key="form.selecione" /></option>
										<c:forEach var="coord" items="${listaCoordenadores}">
											<option value="${coord.id}"
												${atividade.coordenadorId eq coord.id ? 'selected' : ''}>
												<c:out value="${coord.nome}" />
											</option>
										</c:forEach>
									</select>
								</div>

								<div class="col-12">
									<label class="form-label d-block"> <fmt:message
											key="form.periodos.letivos" /> *
									</label>
									<div class="d-flex flex-wrap gap-3">
										<c:forEach var="periodo" items="${listaPeriodos}">
											<div class="form-check form-check-inline">
												<input class="form-check-input" type="checkbox"
													id="periodo_${periodo.id}" name="periodoIds"
													value="${periodo.id}"
													${not empty periodosSelecionados and periodosSelecionados.contains(periodo.id) ? 'checked' : ''} />
												<label class="form-check-label" for="periodo_${periodo.id}">
													<c:out value="${periodo.descricao}" />
												</label>
											</div>
										</c:forEach>
									</div>
									<div class="form-text text-muted-2">
										<fmt:message key="form.periodos.ajuda" />
									</div>
								</div>

								<div class="col-12">
									<label for="foto" class="form-label"> <fmt:message
											key="coordenador.label.foto" />
									</label> <input type="file" class="form-control" id="foto" name="foto"
										accept="image/jpeg,image/png,image/webp" />
									<div class="form-text text-muted-2">
										<fmt:message key="coordenador.help.foto" />
									</div>
									<c:if test="${not empty atividade.foto}">
										<div class="mt-2">
											<img
												src="${pageContext.request.contextPath}/${atividade.foto}"
												alt="<c:out value='${atividade.titulo}' />"
												class="rounded border"
												style="max-height: 110px; object-fit: cover;" />
										</div>
									</c:if>
								</div>

								<div class="col-12">
									<label for="descricao" class="form-label"> <fmt:message
											key="label.descricao" /> *
									</label>
									<fmt:message key="form.descricao.placeholder"
										var="placeholderDescricao" />
									<textarea class="form-control" id="descricao" name="descricao"
										rows="4" placeholder="${placeholderDescricao}" required><c:out
											value="${atividade.descricao}" /></textarea>
								</div>
							</div>

							<div class="d-flex gap-2 mt-4">
								<button type="submit" class="btn btn-neon px-4">
									<i class="fa-solid fa-floppy-disk me-2"></i>
									<fmt:message key="geral.salvar" />
								</button>
								<a
									href="${pageContext.request.contextPath}/atividade?acao=admin-atividade"
									class="btn btn-ghost px-4"> <fmt:message
										key="geral.cancelar" />
								</a>
							</div>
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
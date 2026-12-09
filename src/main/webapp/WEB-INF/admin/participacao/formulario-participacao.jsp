<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<%@ taglib prefix="t" tagdir="/WEB-INF/tags"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt"%>

<c:set var="tituloPaginaKey"
	value="${modoEdicao ? 'participacao.titulo.editar' : 'navbar.associar.participacao'}" />

<t:layout titulo="${tituloPaginaKey}">

	<t:header secaoKey="breadcrumb.gerenciar"
		paiKey="breadcrumb.gerenciar" paiUrl="#"
		atualKey="${tituloPaginaKey}">
		<h1>
			<fmt:message key="${tituloPaginaKey}" />
		</h1>
		<p>
			<fmt:message key="page.nova.participacao.desc" />
		</p>
	</t:header>

	<section class="block">
		<div class="container">

			<jsp:include page="/WEB-INF/includes/mensagens.jsp" />

			<div class="row g-4">
				<div class="col-lg-8">
					<div class="form-panel">
						<form action="${pageContext.request.contextPath}/participacao" method="post">
							<input type="hidden" name="acao" value="salvar" />
							<input type="hidden" name="edicao" value="${modoEdicao ? 'true' : 'false'}" />

							<c:if test="${modoEdicao}">
								<input type="hidden" name="estudanteId" value="${participacao.estudanteId}" />
								<input type="hidden" name="atividadeId" value="${participacao.atividadeId}" />
							</c:if>

							<div class="row g-3">
								<div class="col-md-6">
									<label for="estudanteId" class="form-label">
										<fmt:message key="tabela.estudante" /> *
									</label>
									<select class="form-select" id="estudanteId" name="estudanteId"
										${modoEdicao ? 'disabled' : 'required'}>
										<option value=""><fmt:message key="form.selecione" /></option>
										<c:forEach var="est" items="${listaEstudantes}">
											<option value="${est.id}"
												${participacao.estudanteId eq est.id ? 'selected' : ''}>
												<c:out value="${est.nome}" />
											</option>
										</c:forEach>
									</select>
								</div>

								<div class="col-md-6">
									<label for="atividadeId" class="form-label">
										<fmt:message key="label.atividade" /> *
									</label>
									<select class="form-select" id="atividadeId" name="atividadeId"
										${modoEdicao ? 'disabled' : 'required'}>
										<option value=""><fmt:message key="form.selecione" /></option>
										<c:forEach var="ativ" items="${listaAtividades}">
											<option value="${ativ.id}"
												${participacao.atividadeId eq ativ.id ? 'selected' : ''}>
												<c:out value="${ativ.titulo}" />
											</option>
										</c:forEach>
									</select>
								</div>

								<div class="col-12">
									<label for="funcao" class="form-label">
										<fmt:message key="tabela.funcao" />
									</label>
									<fmt:message key="form.funcao.placeholder" var="placeholderFuncao" />
									<input type="text" class="form-control" id="funcao" name="funcao"
										maxlength="100" placeholder="${placeholderFuncao}"
										value="<c:out value='${participacao.funcao}' />" />
								</div>

								<div class="col-12">
									<label for="descricaoContribuicao" class="form-label">
										<fmt:message key="tabela.contribuicao" />
									</label>
									<fmt:message key="form.contribuicao.placeholder" var="placeholderContribuicao" />
									<textarea class="form-control" id="descricaoContribuicao"
										name="descricaoContribuicao" rows="4"
										placeholder="${placeholderContribuicao}"><c:out value="${participacao.descricaoContribuicao}" /></textarea>
								</div>
							</div>

							<div class="d-flex gap-2 mt-4">
								<button type="submit" class="btn btn-neon px-4">
									<i class="fa-solid fa-floppy-disk me-2"></i>
									<fmt:message key="geral.salvar" />
								</button>
								<a href="${pageContext.request.contextPath}/participacao?acao=admin-participacao"
									class="btn btn-ghost px-4">
									<fmt:message key="geral.cancelar" />
								</a>
							</div>
						</form>
					</div>
				</div>

				<div class="col-lg-4">
					<div class="side-note">
						<strong><fmt:message key="sidenote.atencao" /></strong><br>
						<fmt:message key="sidenote.atencao.participacao" />
					</div>
				</div>
			</div>
		</div>
	</section>

</t:layout>
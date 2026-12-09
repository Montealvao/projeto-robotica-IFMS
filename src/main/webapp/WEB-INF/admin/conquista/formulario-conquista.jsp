<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<%@ taglib prefix="t" tagdir="/WEB-INF/tags"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt"%>

<c:set var="tituloPaginaKey"
	value="${not empty conquista ? 'conquista.titulo.editar' : 'navbar.nova.conquista'}" />

<t:layout titulo="${tituloPaginaKey}">

	<t:header secaoKey="breadcrumb.gerenciar" paiKey="breadcrumb.gerenciar"
		paiUrl="#" atualKey="${tituloPaginaKey}">
		<h1>
			<fmt:message key="${tituloPaginaKey}" />
		</h1>
		<p>
			<fmt:message key="page.nova.conquista.desc" />
		</p>
	</t:header>

	<section class="block">
		<div class="container">

			<jsp:include page="/WEB-INF/includes/mensagens.jsp" />

			<div class="row g-4">
				<div class="col-lg-8">
					<div class="form-panel">
						<form action="${pageContext.request.contextPath}/conquista"
							method="post" enctype="multipart/form-data">
							<input type="hidden" name="acao" value="salvar" />
							<c:if test="${not empty conquista}">
								<input type="hidden" name="id" value="${conquista.id}" />
								<input type="hidden" name="fotoAtual" value="${conquista.foto}" />
							</c:if>

							<fmt:message key="form.titulo.conquista.placeholder"
								var="placeholderTitulo" />
							<fmt:message key="form.descricao.conquista.placeholder"
								var="placeholderDescricao" />

							<div class="row g-3">
								<div class="col-md-8">
									<label for="atividade" class="form-label"> <fmt:message
											key="label.atividade" /> *
									</label> <select class="form-select" id="atividade" name="atividadeId"
										required>
										<option value=""><fmt:message key="form.selecione" /></option>
										<c:forEach var="ativ" items="${listaAtividades}">
											<option value="${ativ.id}"
												${conquista.atividadeId eq ativ.id ? 'selected' : ''}>
												<c:out value="${ativ.titulo}" />
											</option>
										</c:forEach>
									</select>
								</div>

								<div class="col-md-4">
									<label for="data" class="form-label"> <fmt:message
											key="label.data" />
									</label> <input type="date" class="form-control" id="data" name="data"
										value="${conquista.data}" />
								</div>

								<div class="col-12">
									<label for="titulo" class="form-label"> <fmt:message
											key="form.titulo" /> *
									</label> <input type="text" class="form-control" id="titulo"
										name="titulo" placeholder="${placeholderTitulo}"
										value="<c:out value='${conquista.titulo}' />" required />
								</div>

								<div class="col-12">
									<label for="foto" class="form-label"> <fmt:message
											key="coordenador.label.foto" />
									</label> <input type="file" class="form-control" id="foto" name="foto"
										accept="image/jpeg,image/png,image/webp" />
									<div class="form-text text-muted-2">
										<fmt:message key="coordenador.help.foto" />
									</div>
									<c:if test="${not empty conquista.foto}">
										<div class="mt-2">
											<img
												src="${pageContext.request.contextPath}/${conquista.foto}"
												alt="<c:out value='${conquista.titulo}' />"
												class="rounded border"
												style="max-height: 110px; object-fit: cover;" />
										</div>
									</c:if>
								</div>

								<div class="col-12">
									<label for="descricao" class="form-label"> <fmt:message
											key="label.descricao" />
									</label>
									<textarea class="form-control" id="descricao" name="descricao"
										rows="4" placeholder="${placeholderDescricao}"><c:out
											value="${conquista.descricao}" /></textarea>
								</div>
							</div>

							<t:botoes urlCancelar="/conquista?acao=admin-conquista"></t:botoes>

						</form>
					</div>
				</div>

				<div class="col-lg-4">
					<div class="side-note">
						<strong><fmt:message key="sidenote.atencao" /></strong><br>
						<fmt:message key="sidenote.atencao.conquista" />
					</div>
				</div>
			</div>
		</div>
	</section>

</t:layout>
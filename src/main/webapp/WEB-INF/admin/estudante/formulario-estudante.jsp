<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<%@ taglib prefix="t" tagdir="/WEB-INF/tags/"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/fmt" prefix="fmt"%>

<t:layout titulo="pagina-estudantes">

	<t:header secaoKey="estudante.label.gerenciar"
		paiKey="estudante.breadcrumb.gerenciar"
		paiUrl="/estudante?acao=admin-estudante"
		atualKey="estudante.breadcrumb.novo">
		<h1>
			<fmt:message key="estudante.titulo.novo" />
		</h1>
		<p>
			<fmt:message key="estudante.descricao.novo" />
		</p>
	</t:header>

	<section class="block">
		<div class="container">

			<jsp:include page="/WEB-INF/includes/mensagens.jsp" />

			<div class="row g-4">
				<div class="col-lg-8">
					<div class="form-panel">
						<form method="post"
							action="${pageContext.request.contextPath}/estudante?acao=salvar"
							enctype="multipart/form-data">
							<input type="hidden" id="id-estudante" name="id"
								value="${estudante.id }">

							<div class="mb-3">
								<label for="nome" class="form-label"><fmt:message
										key="estudante.label.nome" /></label> <input type="text"
									class="form-control" id="nome"
									placeholder="<fmt:message key='estudante.placeholder.nome' />"
									name="nome" value="<c:out value='${estudante.nome}' />">
							</div>

							<div class="mb-3">
								<label for="email" class="form-label"> <fmt:message
										key="usuario.email" /> *
								</label> <input type="email" class="form-control" id="email"
									name="email" value="<c:out value='${coordenador.email}' />"
									placeholder="usuario@ifms.edu.br" maxlength="150" required>
							</div>

							<c:if test="${empty coordenador.id}">
								<div class="mb-3">
									<label for="senha" class="form-label"> <fmt:message
											key="usuario.senhaInicial" /> *
									</label> <input type="password" class="form-control" id="senha"
										name="senha" minlength="8" maxlength="72"
										autocomplete="new-password" required>
									<div class="form-text text-muted-2">
										<fmt:message key="senha.regra.tamanho" />
										&bull;
										<fmt:message key="senha.regra.alfanumerica" />
									</div>
								</div>
							</c:if>

							<div class="mb-3">
								<label for="minibio" class="form-label"><fmt:message
										key="estudante.label.minibio" /></label>
								<textarea class="form-control" id="minibio" rows="4"
									placeholder="<fmt:message key='estudante.placeholder.minibio' />"
									name="minibio"><c:out value="${estudante.minibio}" /></textarea>
							</div>

							<div class="mb-4">
								<label for="foto" class="form-label"><fmt:message
										key="estudante.label.foto" /></label>
								<div class="d-flex flex-wrap align-items-center gap-3">

									<div class="avatar avatar-lg flex-shrink-0">
										<c:choose>
											<c:when test="${not empty estudante.foto}">
												<img
													src="${pageContext.request.contextPath}/${estudante.foto}"
													alt="<c:out value='${estudante.nome}'/>" />
											</c:when>
											<c:otherwise>
												<i class="fa-solid fa-user"></i>
											</c:otherwise>
										</c:choose>
									</div>

									<div class="flex-grow-1" style="min-width: 14rem;">
										<input type="file" class="form-control" id="foto" name="foto"
											accept="image/*">
										<div class="form-text">
											<fmt:message key="estudante.help.foto" />
										</div>
									</div>

								</div>
							</div>

							<t:botoes urlCancelar="/estudante?acao=admin-estudante" />

						</form>

					</div>
				</div>
				<div class="col-lg-4">
					<div class="side-note">
						<strong><fmt:message key="estudante.dica.titulo" /></strong><br>
						<fmt:message key="estudante.dica.descricao" />
					</div>
				</div>
			</div>
		</div>
	</section>

</t:layout>
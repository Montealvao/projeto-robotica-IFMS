<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<%@ taglib prefix="t" tagdir="/WEB-INF/tags"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/fmt" prefix="fmt"%>

<t:layout titulo="pagina-novo-coordenador">


	<t:header secaoKey="breadcrumb.gerenciar" paiKey="breadcrumb.gerenciar"
		paiUrl="/coordenador?acao=admin-coordenador"
		atualKey="coordenador.novo.titulo">
		<h1>
			<fmt:message key="coordenador.novo.titulo" />
		</h1>
		<p>
			<fmt:message key="coordenador.novo.subtitulo" />
		</p>
	</t:header>

	<section class="block">
		<div class="container">

			<jsp:include page="/WEB-INF/includes/mensagens.jsp" />

			<div class="row g-4">
				<div class="col-lg-8">
					<div class="form-panel">
						<form method="post"
							action="${pageContext.request.contextPath}/coordenador?acao=salvar"
							enctype="multipart/form-data">
							<div class="row g-3">
								<div class="col-md-12">
									<label for="nome" class="form-label"><fmt:message
											key="coordenador.label.nome" /> *</label><input name="nome"
										type="text" class="form-control" id="nome"
										placeholder="<fmt:message key='coordenador.placeholder.nome' />">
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

								<div class="col-md-12">
									<label for="minibio" class="form-label"><fmt:message
											key="coordenador.label.minibio" /></label>
									<textarea name="minibio" class="form-control" id="minibio"
										rows="4"
										placeholder="<fmt:message key='coordenador.placeholder.minibio' />"></textarea>
								</div>
								<div class="mb-4">
									<label for="foto" class="form-label"><fmt:message
											key="coordenador.label.foto" /></label>
									<div class="d-flex flex-wrap align-items-center gap-3">

										<div class="avatar avatar-lg flex-shrink-0">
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

										<div class="flex-grow-1" style="min-width: 14rem;">
											<input type="file" class="form-control" id="foto" name="foto"
												accept="image/*">
											<div class="form-text">
												<fmt:message key="coordenador.help.foto" />
											</div>
										</div>

									</div>
								</div>
							</div>
							<t:botoes urlCancelar="/coordenador?acao=admin-coordenador" />
						</form>
					</div>
				</div>
				<div class="col-lg-4">
					<div class="side-note">
						<strong><fmt:message key="coordenador.dica.titulo" /></strong><br>
						<fmt:message key="coordenador.dica.texto" />
					</div>
				</div>
			</div>
		</div>
	</section>

</t:layout>
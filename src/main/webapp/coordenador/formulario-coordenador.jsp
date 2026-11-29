<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<%@ taglib prefix="t" tagdir="/WEB-INF/tags"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/fmt" prefix="fmt"%>

<t:layout titulo="pagina-novo-coordenador">

	<jsp:include page="/WEB-INF/includes/header.jsp" />

	<header class="page-head circuit-bg">
		<div class="container">
			<nav aria-label="breadcrumb">
				<ol class="breadcrumb">
					<li class="breadcrumb-item"><a href="#"><fmt:message key="atividade.breadcrumb.inicio" /></a></li>
					<li class="breadcrumb-item"><a href="#"><fmt:message key="atividade.breadcrumb.gerenciar" /></a></li>
					<li class="breadcrumb-item active" aria-current="page"><fmt:message key="coordenador.novo.titulo" /></li>
				</ol>
			</nav>
			<span class="sec-label">// <fmt:message key="atividade.nova.secao" /></span>
			<h1><fmt:message key="coordenador.novo.titulo" /></h1>
			<p><fmt:message key="coordenador.novo.subtitulo" /></p>
		</div>
	</header>

	<section class="block">
		<div class="container">
		
		<c:if test="${not empty mensagem}">
				<div class="alert alert-success alert-dismissible fade show"
					role="alert">
					<i class="fa-solid fa-circle-check me-2"></i>
					<c:out value="${mensagem}" />

					<button type="button" class="btn-close" data-bs-dismiss="alert"
						aria-label="<fmt:message key='coordenador.botao.fechar' />"></button>
				</div>
				<c:remove var="mensagem" scope="session" />
			</c:if>

			<div class="row g-4">
				<div class="col-lg-8">
					<div class="form-panel">
						<form method="post"
							action="${pageContext.request.contextPath}/coordenador?acao=salvar"
							enctype="multipart/form-data">
							<div class="row g-3">
								<div class="col-md-12">
									<label for="nome" class="form-label"><fmt:message key="coordenador.label.nome" /> *</label><input name="nome"
										type="text" class="form-control" id="nome"
										placeholder="<fmt:message key='coordenador.placeholder.nome' />">
								</div>
								<div class="col-md-12">
									<label for="minibio" class="form-label"><fmt:message key="coordenador.label.minibio" /></label>
									<textarea name="minibio" class="form-control" id="minibio" rows="4"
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
													<i class="fa-solid fa-user"></i>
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
							<div class="d-flex gap-2 mt-4">
								<button type="submit" class="btn btn-neon px-4">
									<i class="fa-solid fa-floppy-disk me-2"></i><fmt:message key="atividade.botao.salvar" />
								</button>
								<button type="button" class="btn btn-ghost px-4"><fmt:message key="atividade.botao.cancelar" /></button>
							</div>
						</form>
					</div>
				</div>
				<div class="col-lg-4">
					<div class="side-note">
						<strong><fmt:message key="coordenador.dica.titulo" /></strong><br><fmt:message key="coordenador.dica.texto" />
					</div>
				</div>
			</div>
		</div>
	</section>

	<jsp:include page="/WEB-INF/includes/footer.jsp" />

</t:layout>
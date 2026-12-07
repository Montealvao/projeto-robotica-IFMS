<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<%@ taglib prefix="t" tagdir="/WEB-INF/tags"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt"%>

<t:layout titulo="login.titulo">

	<section class="block circuit-bg"
		style="min-height: 70vh; display: flex; align-items: center;">
		<div class="container">
			<div class="row justify-content-center">
				<div class="col-md-7 col-lg-5">

					<div class="text-center mb-4">
						<i class="fa-solid fa-microchip"
							style="font-size: 2.2rem; color: var(--neon);"></i>
						<h1 class="h3 text-white mt-2">
							<fmt:message key="login.titulo" />
						</h1>
						<p class="text-muted-2">
							<fmt:message key="login.desc" />
						</p>
					</div>

					<c:if test="${not empty erroLogin}">
						<div class="alert alert-danger" role="alert">
							<i class="fa-solid fa-triangle-exclamation me-2"></i>
							<fmt:message key="${erroLogin}" />
						</div>
					</c:if>

					<div class="form-panel">
						<form method="post"
							action="${pageContext.request.contextPath}/login">
							<div class="mb-3">
								<label for="email" class="form-label">
									<fmt:message key="login.email" />
								</label>
								<input type="email" class="form-control" id="email" name="email"
									value="<c:out value='${emailInformado}' />"
									placeholder="coordenador@ifms.edu.br"
									autocomplete="username" required autofocus>
							</div>

							<div class="mb-3">
								<label for="senha" class="form-label">
									<fmt:message key="login.senha" />
								</label>
								<input type="password" class="form-control" id="senha"
									name="senha" placeholder="••••••••"
									autocomplete="current-password" required>
							</div>

							<div class="d-flex justify-content-between align-items-center mb-4 gap-2 flex-wrap">		
								<a class="small text-muted-2"
									href="${pageContext.request.contextPath}/alterar-senha">
									<fmt:message key="login.gerenciarSenha" />
								</a>
							</div>

							<div class="d-grid">
								<button type="submit" class="btn btn-neon">
									<i class="fa-solid fa-right-to-bracket me-2"></i>
									<fmt:message key="login.entrar" />
								</button>
							</div>
						</form>
					</div>

					<p class="text-center mt-3 mb-0 small">
						<a href="${pageContext.request.contextPath}/">
							<fmt:message key="login.voltar" />
						</a>
					</p>

				</div>
			</div>
		</div>
	</section>

</t:layout>
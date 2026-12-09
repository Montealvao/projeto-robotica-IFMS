<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<%@ taglib prefix="t" tagdir="/WEB-INF/tags"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt"%>

<t:layout titulo="senha.redefinir.titulo">

	<section class="block circuit-bg"
		style="min-height: 70vh; display: flex; align-items: center">
		<div class="container">
			<div class="row justify-content-center">
				<div class="col-md-8 col-lg-5">

					<div class="text-center mb-4">
						<i class="fa-solid fa-key"
							style="font-size: 2.2rem; color: var(--neon)"></i>
						<h1 class="h3 text-white mt-2">
							<c:choose>
								<c:when test="${modoRedefinicao}">
									<fmt:message key="senha.redefinir.titulo" />
								</c:when>
								<c:otherwise>
									<fmt:message key="senha.titulo" />
								</c:otherwise>
							</c:choose>
						</h1>
						<p class="text-muted-2">
							<c:choose>
								<c:when test="${modoRedefinicao}">
									<fmt:message key="senha.redefinir.desc" />
								</c:when>
								<c:otherwise>
									<fmt:message key="senha.desc" />
								</c:otherwise>
							</c:choose>
						</p>
					</div>

					<c:if test="${not empty erroSenha}">
						<div class="alert alert-danger" role="alert">
							<i class="fa-solid fa-triangle-exclamation me-2"></i>
							<fmt:message key="${erroSenha}" />
						</div>
					</c:if>

					<c:if test="${not empty sucessoSenha}">
						<div class="alert alert-success" role="alert">
							<i class="fa-solid fa-circle-check me-2"></i>
							<fmt:message key="${sucessoSenha}" />
						</div>
					</c:if>

					<div class="form-panel">
						<c:choose>
							<%-- FLUXO 2B: Redefinição via link com ?token=... --%>
							<c:when test="${modoRedefinicao}">
								<form method="post"
									action="${pageContext.request.contextPath}/alterar-senha">
									<input type="hidden" name="acao" value="redefinir">
									<input type="hidden" id="token-redefinicao" name="token"
										value="<c:out value='${tokenValidado}' />">

									<div class="mb-3">
										<label for="nova-senha" class="form-label">
											<fmt:message key="senha.nova" /> *
										</label>
										<input type="password" class="form-control" id="nova-senha"
											name="novaSenha" placeholder="••••••••" minlength="8"
											maxlength="72" autocomplete="new-password" required>
									</div>

									<div class="mb-3">
										<label for="confirmar-senha" class="form-label">
											<fmt:message key="senha.confirmar" /> *
										</label>
										<input type="password" class="form-control"
											id="confirmar-senha" name="confirmarSenha"
											placeholder="••••••••" minlength="8" maxlength="72"
											autocomplete="new-password" required>
									</div>

									<ul class="list-unstyled small text-muted-2 mb-4">
										<li class="mb-1">
											<i class="fa-regular fa-circle me-2"
												style="color: var(--neon)"></i>
											<fmt:message key="senha.regra.tamanho" />
										</li>
										<li class="mb-1">
											<i class="fa-regular fa-circle me-2"
												style="color: var(--neon)"></i>
											<fmt:message key="senha.regra.alfanumerica" />
										</li>
										<li>
											<i class="fa-regular fa-circle me-2"
												style="color: var(--neon)"></i>
											<fmt:message key="senha.regra.diferente" />
										</li>
									</ul>

									<div class="d-grid">
										<button type="submit" class="btn btn-neon">
											<i class="fa-solid fa-key me-2"></i>
											<fmt:message key="senha.salvar.botao" />
										</button>
									</div>
								</form>
							</c:when>

							<%-- FLUXOS 1 e 2A: Alterar senha atual ou solicitar link por e-mail --%>
							<c:otherwise>
								<c:set var="aba"
									value="${abaAtiva == 'esqueci' ? 'esqueci' : 'alterar'}" />

								<ul class="nav nav-pills nav-fill mb-4" role="tablist">
									<li class="nav-item" role="presentation">
										<button class="nav-link ${aba == 'alterar' ? 'active' : ''}"
											id="tab-alterar" data-bs-toggle="pill"
											data-bs-target="#pane-alterar" type="button" role="tab">
											<i class="fa-solid fa-lock me-1"></i>
											<fmt:message key="senha.aba.alterar" />
										</button>
									</li>
									<li class="nav-item" role="presentation">
										<button class="nav-link ${aba == 'esqueci' ? 'active' : ''}"
											id="tab-esqueci" data-bs-toggle="pill"
											data-bs-target="#pane-esqueci" type="button" role="tab">
											<i class="fa-solid fa-envelope me-1"></i>
											<fmt:message key="senha.aba.esqueci" />
										</button>
									</li>
								</ul>

								<div class="tab-content">
									<%-- ABA 1: Alterar senha sabendo a senha atual --%>
									<div
										class="tab-pane fade ${aba == 'alterar' ? 'show active' : ''}"
										id="pane-alterar" role="tabpanel">
										<form method="post"
											action="${pageContext.request.contextPath}/alterar-senha">
											<input type="hidden" name="acao" value="alterar">

											<div class="mb-3">
												<label for="email-alterar" class="form-label">
													<fmt:message key="login.email" /> *
												</label>
												<input type="email" class="form-control" id="email-alterar"
													name="email"
													value="<c:out value='${emailInformado}' />"
													placeholder="usuario@ifms.edu.br" autocomplete="username"
													required>
											</div>

											<div class="mb-3">
												<label for="senha-atual" class="form-label">
													<fmt:message key="senha.atual" /> *
												</label>
												<input type="password" class="form-control"
													id="senha-atual" name="senhaAtual"
													placeholder="••••••••" autocomplete="current-password"
													required>
											</div>

											<div class="mb-3">
												<label for="nova-senha-alterar" class="form-label">
													<fmt:message key="senha.nova" /> *
												</label>
												<input type="password" class="form-control"
													id="nova-senha-alterar" name="novaSenha"
													placeholder="••••••••" minlength="8" maxlength="72"
													autocomplete="new-password" required>
											</div>

											<div class="mb-3">
												<label for="confirmar-senha-alterar" class="form-label">
													<fmt:message key="senha.confirmar" /> *
												</label>
												<input type="password" class="form-control"
													id="confirmar-senha-alterar" name="confirmarSenha"
													placeholder="••••••••" minlength="8" maxlength="72"
													autocomplete="new-password" required>
											</div>

											<ul class="list-unstyled small text-muted-2 mb-4">
												<li class="mb-1">
													<i class="fa-regular fa-circle me-2"
														style="color: var(--neon)"></i>
													<fmt:message key="senha.regra.tamanho" />
												</li>
												<li class="mb-1">
													<i class="fa-regular fa-circle me-2"
														style="color: var(--neon)"></i>
													<fmt:message key="senha.regra.alfanumerica" />
												</li>
												<li>
													<i class="fa-regular fa-circle me-2"
														style="color: var(--neon)"></i>
													<fmt:message key="senha.regra.diferente" />
												</li>
											</ul>

											<div class="d-grid">
												<button type="submit" class="btn btn-neon">
													<i class="fa-solid fa-key me-2"></i>
													<fmt:message key="senha.salvar.botao" />
												</button>
											</div>
										</form>
									</div>

									<div
										class="tab-pane fade ${aba == 'esqueci' ? 'show active' : ''}"
										id="pane-esqueci" role="tabpanel">
										<p class="small text-muted-2 mb-3">
											<fmt:message key="senha.esqueci.desc" />
										</p>
										<form method="post"
											action="${pageContext.request.contextPath}/alterar-senha">
											<input type="hidden" name="acao" value="esqueci">

											<div class="mb-4">
												<label for="email-esqueci" class="form-label">
													<fmt:message key="login.email" /> *
												</label>
												<input type="email" class="form-control" id="email-esqueci"
													name="email" placeholder="usuario@ifms.edu.br"
													autocomplete="username" required>
											</div>

											<div class="d-grid">
												<button type="submit" class="btn btn-neon">
													<i class="fa-solid fa-paper-plane me-2"></i>
													<fmt:message key="senha.esqueci.botao" />
												</button>
											</div>
										</form>
									</div>
								</div>
							</c:otherwise>
						</c:choose>
					</div>

					<p class="text-center mt-3 mb-0 small">
						<a href="${pageContext.request.contextPath}/login">
							<fmt:message key="senha.voltarLogin" />
						</a>
					</p>

				</div>
			</div>
		</div>
	</section>

</t:layout>
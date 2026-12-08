<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>

<nav class="navbar navbar-expand-lg sticky-top navbar-dark">

	<div class="container">

		<%-- 1) MARCA: logo + divisor + nome do portal (um único bloco) --%>
		<div class="d-flex align-items-center">
			<a href="https://www.ifms.edu.br" target="_blank" rel="noopener"
				class="inst-link" aria-label="IFMS"> <img
				src="${pageContext.request.contextPath}/resources/img/logo-ifms.png"
				alt="Instituto Federal de Mato Grosso do Sul" class="inst-logo-nav">
			</a> <span class="brand-divider" aria-hidden="true"></span> <a
				class="navbar-brand me-0"
				href="${pageContext.request.contextPath}/"> <i
				class="fa-solid fa-microchip dot me-1"></i> <fmt:message
					key="navbar.brand.robotica" /><span class="dot">.</span>IFMS <small
				class="text-muted-2 fw-normal">CG</small>
			</a>
		</div>

		<%-- 2) BOTÃO DO MENU (celular): irmão da marca, fora dela --%>
		<button class="navbar-toggler" type="button" data-bs-toggle="collapse"
			data-bs-target="#menu" aria-controls="menu" aria-expanded="false"
			aria-label="<fmt:message key='navbar.toggle' />">
			<span class="navbar-toggler-icon"></span>
		</button>

		<%-- 3) MENU: irmão da marca e do botão --%>
		<div class="collapse navbar-collapse" id="menu">
			<ul class="navbar-nav ms-auto align-items-lg-center gap-lg-1">
				<li class="nav-item"><a class="nav-link"
					href="${pageContext.request.contextPath}/"> <fmt:message
							key="navbar.inicio" />
				</a></li>
				<li class="nav-item"><a class="nav-link"
					href="${pageContext.request.contextPath}/estudante?acao=estudante">
						<fmt:message key="navbar.estudantes" />
				</a></li>
				<li class="nav-item"><a class="nav-link"
					href="${pageContext.request.contextPath}/atividade?acao=atividade">
						<fmt:message key="navbar.atividades" />
				</a></li>
				<li class="nav-item"><a class="nav-link"
					href="${pageContext.request.contextPath}/coordenador?acao=coordenador">
						<fmt:message key="navbar.coordenacao" />
				</a></li>
				<li class="nav-item"><a class="nav-link"
					href="${pageContext.request.contextPath}/conquista?acao=conquista">
						<fmt:message key="navbar.conquistas" />
				</a></li>
				<li class="nav-item"><a class="nav-link"
					href="${pageContext.request.contextPath}/participacao?acao=participacao">
						<fmt:message key="navbar.participacoes" />
				</a></li>
				<li class="nav-item"><a class="nav-link"
					href="${pageContext.request.contextPath}/publico/sobre.jsp"> <fmt:message
							key="navbar.sobre" />
				</a></li>
				<li class="nav-item"><a class="nav-link"
					href="${pageContext.request.contextPath}/publico/contato.jsp">
						<fmt:message key="navbar.contato" />
				</a></li>

				<c:if test="${not empty sessionScope.coordenadorId}">
					<li class="nav-item dropdown"><a
						class="nav-link dropdown-toggle" href="#" role="button"
						data-bs-toggle="dropdown" aria-expanded="false"> <i
							class="fa-solid fa-gear me-1"></i> <fmt:message
								key="navbar.gerenciar" />
					</a>
						<ul class="dropdown-menu dropdown-menu-end">
							<li><a class="dropdown-item"
								href="${pageContext.request.contextPath}/coordenador?acao=painel">
									<i class="fa-solid fa-gauge me-2"></i> <fmt:message
										key="painel.titulo" />
							</a></li>
							<li><hr class="dropdown-divider"></li>
							<li><a class="dropdown-item"
								href="${pageContext.request.contextPath}/estudante?acao=criar">
									<i class="fa-solid fa-user-plus me-2"></i> <fmt:message
										key="navbar.novo.estudante" />
							</a></li>
							<li><a class="dropdown-item"
								href="${pageContext.request.contextPath}/coordenador?acao=criar">
									<i class="fa-solid fa-user-plus me-2"></i> <fmt:message
										key="nav.novoCoordenador" />
							</a></li>
							<li><a class="dropdown-item"
								href="${pageContext.request.contextPath}/atividade?acao=criar">
									<i class="fa-solid fa-diagram-project me-2"></i> <fmt:message
										key="navbar.nova.atividade" />
							</a></li>
							<li><a class="dropdown-item"
								href="${pageContext.request.contextPath}/conquista?acao=criar">
									<i class="fa-solid fa-trophy me-2"></i> <fmt:message
										key="navbar.nova.conquista" />
							</a></li>
							<li><a class="dropdown-item"
								href="${pageContext.request.contextPath}/participacao?acao=criar">
									<i class="fa-solid fa-link me-2"></i> <fmt:message
										key="navbar.associar.participacao" />
							</a></li>
							<li><a class="dropdown-item"
								href="${pageContext.request.contextPath}/periodo?acao=criar">
									<i class="fa-solid fa-calendar-plus me-2"></i> <fmt:message
										key="navbar.novo.periodo" />
							</a></li>
							<li><hr class="dropdown-divider"></li>
							<li><a class="dropdown-item"
								href="${pageContext.request.contextPath}/estudante?acao=admin-estudante">
									<i class="fa-solid fa-table-list me-2"></i> <fmt:message
										key="navbar.manutencao.estudantes" />
							</a></li>
							<li><a class="dropdown-item"
								href="${pageContext.request.contextPath}/atividade?acao=admin-atividade">
									<i class="fa-solid fa-table-list me-2"></i> <fmt:message
										key="navbar.manutencao.atividades" />
							</a></li>
							<li><a class="dropdown-item"
								href="${pageContext.request.contextPath}/coordenador?acao=admin-coordenador">
									<i class="fa-solid fa-table-list me-2"></i> <fmt:message
										key="navbar.manutencao.coordenadores" />
							</a></li>
							<li><a class="dropdown-item"
								href="${pageContext.request.contextPath}/conquista?acao=admin-conquista">
									<i class="fa-solid fa-table-list me-2"></i> <fmt:message
										key="navbar.manutencao.conquistas" />
							</a></li>
							<li><a class="dropdown-item"
								href="${pageContext.request.contextPath}/participacao?acao=admin-participacao">
									<i class="fa-solid fa-table-list me-2"></i> <fmt:message
										key="navbar.manutencao.participacoes" />
							</a></li>
							<li><a class="dropdown-item"
								href="${pageContext.request.contextPath}/periodo?acao=admin-periodo">
									<i class="fa-solid fa-table-list me-2"></i> <fmt:message
										key="navbar.manutencao.periodos" />
							</a></li>
							<li><a class="dropdown-item"
								href="${pageContext.request.contextPath}/atividade?acao=relatorio-atividades">
									<i class="fa-solid fa-chart-column me-2"></i> <fmt:message
										key="relatorio.atividades.titulo" />
							</a></li>
							<li><hr class="dropdown-divider"></li>
							<li><a class="dropdown-item"
								href="${pageContext.request.contextPath}/alterar-senha"> <i
									class="fa-solid fa-key me-2"></i> <fmt:message
										key="senha.titulo" />
							</a></li>
						</ul></li>
				</c:if>

				<c:choose>
					<c:when test="${not empty sessionScope.coordenadorId}">
						<li class="nav-item ms-lg-2"><a
							href="${pageContext.request.contextPath}/coordenador?acao=painel"
							class="btn btn-ghost btn-sm"
							title="<fmt:message key='painel.titulo' />"> <i
								class="fa-solid fa-gauge-high me-1"></i> <c:out
									value="${sessionScope.coordenadorNome}" />
						</a></li>
						<li class="nav-item">
							<form method="post"
								action="${pageContext.request.contextPath}/logout"
								class="d-inline">
								<button type="submit"
									class="btn btn-danger-tech btn-sm my-2 my-lg-0 ms-lg-2">
									<i class="fa-solid fa-right-from-bracket me-1"></i>
									<fmt:message key="login.sair" />
								</button>
							</form>
						</li>
					</c:when>
					<c:otherwise>
						<li class="nav-item ms-lg-2"><a
							href="${pageContext.request.contextPath}/login"
							class="btn btn-ghost btn-sm"> <i
								class="fa-solid fa-right-to-bracket me-1"></i> <fmt:message
									key="login.entrar" />
						</a></li>
					</c:otherwise>
				</c:choose>

				<li class="nav-item dropdown ms-lg-2"><a
					class="btn btn-sm lang-btn dropdown-toggle" href="#" role="button"
					data-bs-toggle="dropdown" aria-expanded="false"> <i
						class="fa-solid fa-globe me-1"></i> <fmt:message
							key="navbar.lang.atual" />
				</a>
					<ul class="dropdown-menu dropdown-menu-end">
						<li><a class="dropdown-item"
							href="${pageContext.request.contextPath}/i18n?lingua=pt_BR">
								🇧🇷 <fmt:message key="idioma.portugues" />
						</a></li>
						<li><a class="dropdown-item"
							href="${pageContext.request.contextPath}/i18n?lingua=en_US">
								🇺🇸 <fmt:message key="idioma.ingles" />
						</a></li>
						<li><a class="dropdown-item"
							href="${pageContext.request.contextPath}/i18n?lingua=es_ES">
								🇪🇸 <fmt:message key="idioma.espanhol" />
						</a></li>
						<li><a class="dropdown-item"
							href="${pageContext.request.contextPath}/i18n?lingua=fr_FR">
								🇫🇷 <fmt:message key="idioma.frances" />
						</a></li>
					</ul></li>
			</ul>
		</div>

	</div>
</nav>

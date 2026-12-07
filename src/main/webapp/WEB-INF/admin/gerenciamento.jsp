<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<%@ taglib prefix="t" tagdir="/WEB-INF/tags"%>
<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt"%>

<t:layout titulo="painel.titulo">

	<t:header secaoKey="painel.secao" atualKey="painel.breadcrumb.atual">
		<h1>
			<fmt:message key="painel.titulo" />
		</h1>
		<p>
			<fmt:message key="painel.desc" />
		</p>
	</t:header>

	<section class="block">
		<div class="container">

			<h2 class="semester">
				<fmt:message key="label.registros" />
			</h2>
			<div class="row g-4">
				<div class="col-md-6 col-lg-4">
					<div class="tcard d-flex flex-column">
						<div class="ico">
							<i class="fa-solid fa-user-astronaut"></i>
						</div>
						<h3>
							<fmt:message key="navbar.estudantes" />
						</h3>
						<p>
							<fmt:message key="painel.card.estudantes.desc" />
						</p>
						<div class="d-flex flex-wrap gap-2 mt-auto pt-3">
							<a href="${pageContext.request.contextPath}/estudante?acao=criar"
								class="btn btn-neon btn-sm">
								<i class="fa-solid fa-plus me-1"></i>
								<fmt:message key="geral.novo" />
							</a>
							<a href="${pageContext.request.contextPath}/estudante?acao=admin-estudante"
								class="btn btn-ghost btn-sm">
								<i class="fa-solid fa-table-list me-1"></i>
								<fmt:message key="navbar.gerenciar" />
							</a>
						</div>
					</div>
				</div>

				<div class="col-md-6 col-lg-4">
					<div class="tcard d-flex flex-column">
						<div class="ico">
							<i class="fa-solid fa-user-tie"></i>
						</div>
						<h3>
							<fmt:message key="breadcrumb.coordenadores" />
						</h3>
						<p>
							<fmt:message key="painel.card.coordenadores.desc" />
						</p>
						<div class="d-flex flex-wrap gap-2 mt-auto pt-3">
							<a href="${pageContext.request.contextPath}/coordenador?acao=criar"
								class="btn btn-neon btn-sm">
								<i class="fa-solid fa-plus me-1"></i>
								<fmt:message key="geral.novo" />
							</a>
							<a href="${pageContext.request.contextPath}/coordenador?acao=admin-coordenador"
								class="btn btn-ghost btn-sm">
								<i class="fa-solid fa-table-list me-1"></i>
								<fmt:message key="navbar.gerenciar" />
							</a>
						</div>
					</div>
				</div>

				<div class="col-md-6 col-lg-4">
					<div class="tcard d-flex flex-column">
						<div class="ico">
							<i class="fa-solid fa-calendar-days"></i>
						</div>
						<h3>
							<fmt:message key="form.periodos.letivos" />
						</h3>
						<p>
							<fmt:message key="painel.card.periodos.desc" />
						</p>
						<div class="d-flex flex-wrap gap-2 mt-auto pt-3">
							<a href="${pageContext.request.contextPath}/periodo?acao=criar"
								class="btn btn-neon btn-sm">
								<i class="fa-solid fa-plus me-1"></i>
								<fmt:message key="geral.novo" />
							</a>
							<a href="${pageContext.request.contextPath}/periodo?acao=admin-periodo"
								class="btn btn-ghost btn-sm">
								<i class="fa-solid fa-table-list me-1"></i>
								<fmt:message key="navbar.gerenciar" />
							</a>
						</div>
					</div>
				</div>
			</div>

			<%-- ATIVIDADES E RESULTADOS --%>
			<h2 class="semester">
				<fmt:message key="painel.grupo.atividades" />
			</h2>
			<div class="row g-4">
				<div class="col-md-6 col-lg-4">
					<div class="tcard d-flex flex-column">
						<div class="ico">
							<i class="fa-solid fa-diagram-project"></i>
						</div>
						<h3>
							<fmt:message key="navbar.atividades" />
						</h3>
						<p>
							<fmt:message key="painel.card.atividades.desc" />
						</p>
						<div class="d-flex flex-wrap gap-2 mt-auto pt-3">
							<a href="${pageContext.request.contextPath}/atividade?acao=criar"
								class="btn btn-neon btn-sm">
								<i class="fa-solid fa-plus me-1"></i>
								<fmt:message key="geral.nova" />
							</a>
							<a href="${pageContext.request.contextPath}/atividade?acao=admin-atividade"
								class="btn btn-ghost btn-sm">
								<i class="fa-solid fa-table-list me-1"></i>
								<fmt:message key="navbar.gerenciar" />
							</a>
						</div>
					</div>
				</div>

				<div class="col-md-6 col-lg-4">
					<div class="tcard d-flex flex-column">
						<div class="ico">
							<i class="fa-solid fa-link"></i>
						</div>
						<h3>
							<fmt:message key="navbar.participacoes" />
						</h3>
						<p>
							<fmt:message key="painel.card.participacoes.desc" />
						</p>
						<div class="d-flex flex-wrap gap-2 mt-auto pt-3">
							<a href="${pageContext.request.contextPath}/participacao?acao=criar"
								class="btn btn-neon btn-sm">
								<i class="fa-solid fa-plus me-1"></i>
								<fmt:message key="painel.acao.associar" />
							</a>
							<a href="${pageContext.request.contextPath}/participacao?acao=admin-participacao"
								class="btn btn-ghost btn-sm">
								<i class="fa-solid fa-list me-1"></i>
								<fmt:message key="painel.acao.verParticipacoes" />
							</a>
						</div>
					</div>
				</div>

				<div class="col-md-6 col-lg-4">
					<div class="tcard d-flex flex-column">
						<div class="ico">
							<i class="fa-solid fa-trophy"></i>
						</div>
						<h3>
							<fmt:message key="titulo.conquistas" />
						</h3>
						<p>
							<fmt:message key="painel.card.conquistas.desc" />
						</p>
						<div class="d-flex flex-wrap gap-2 mt-auto pt-3">
							<a href="${pageContext.request.contextPath}/conquista?acao=criar"
								class="btn btn-neon btn-sm">
								<i class="fa-solid fa-plus me-1"></i>
								<fmt:message key="geral.nova" />
							</a>
							<a href="${pageContext.request.contextPath}/conquista?acao=admin-conquista"
								class="btn btn-ghost btn-sm">
								<i class="fa-solid fa-table-list me-1"></i>
								<fmt:message key="navbar.gerenciar" />
							</a>
						</div>
					</div>
				</div>
			</div>

			<%-- RELATÓRIOS --%>
			<h2 class="semester">
				<fmt:message key="painel.grupo.administracao" />
			</h2>
		
				<div class="col-md-6 col-lg-4">
					<div class="tcard d-flex flex-column">
						<div class="ico">
							<i class="fa-solid fa-chart-column"></i>
						</div>
						<h3>
							<fmt:message key="painel.card.relatorios.titulo" />
						</h3>
						<p>
							<fmt:message key="painel.card.relatorios.desc" />
						</p>
						<div class="d-flex flex-wrap gap-2 mt-auto pt-3">
							<a href="${pageContext.request.contextPath}/atividade?acao=relatorio-atividades"
								class="btn btn-ghost btn-sm">
								<i class="fa-solid fa-chart-column me-1"></i>
								<fmt:message key="painel.acao.abrirRelatorio" />
							</a>
						</div>
					</div>
				</div>
			</div>

	</section>

</t:layout>
<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<%@ taglib prefix="t" tagdir="/WEB-INF/tags"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/fmt" prefix="fmt"%>

<t:layout titulo="pagina-estudantes">

	<jsp:include page="/WEB-INF/includes/header.jsp" />


	<header class="page-head circuit-bg">
		<div class="container">
			<nav aria-label="breadcrumb">
				<ol class="breadcrumb">
					<li class="breadcrumb-item"><a href="#">Início</a></li>
					<li class="breadcrumb-item active" aria-current="page">Coordenadores</li>
				</ol>
			</nav>
			<span class="sec-label">// Pessoas</span>
			<h1>Coordenadores</h1>
			<p>Servidores responsáveis pelas atividades do laboratório.</p>
		</div>
	</header>
	
	<c:if test="${empty listaCoordenadores}">
				<div class="empty-state">
					<i class="fa-regular fa-folder-open"></i>
					<p>Nenhum coordenador cadastrado.</p>
				</div>
	</c:if>

	<section class="block">
		<div class="container">
			<div class="row g-4">
				<div class="col-md-6 col-lg-4">
					<div class="tcard d-flex gap-3">
						<div class="avatar flex-shrink-0">
							<i class="fa-solid fa-user-tie"></i>
						</div>
						<div>
							<h4>Nome do coordenador</h4>
							<p>Minibio curta do coordenador e área de atuação.</p>
							<div class="mt-2">
								<span class="badge badge-type px-2 py-1">4 atividades</span>
							</div>
							<a href="#" class="small d-inline-block mt-2">Ver perfil</a>
						</div>
					</div>
				</div>
				<div class="col-md-6 col-lg-4">
					<div class="tcard d-flex gap-3">
						<div class="avatar flex-shrink-0">
							<i class="fa-solid fa-user-tie"></i>
						</div>
						<div>
							<h4>Nome do coordenador</h4>
							<p>Minibio curta do coordenador e área de atuação.</p>
							<div class="mt-2">
								<span class="badge badge-type px-2 py-1">4 atividades</span>
							</div>
							<a href="#" class="small d-inline-block mt-2">Ver perfil</a>
						</div>
					</div>
				</div>
				<div class="col-md-6 col-lg-4">
					<div class="tcard d-flex gap-3">
						<div class="avatar flex-shrink-0">
							<i class="fa-solid fa-user-tie"></i>
						</div>
						<div>
							<h4>Nome do coordenador</h4>
							<p>Minibio curta do coordenador e área de atuação.</p>
							<div class="mt-2">
								<span class="badge badge-type px-2 py-1">4 atividades</span>
							</div>
							<a href="#" class="small d-inline-block mt-2">Ver perfil</a>
						</div>
					</div>
				</div>
			</div>
		</div>
	</section>

	<jsp:include page="/WEB-INF/includes/footer.jsp" />

</t:layout>

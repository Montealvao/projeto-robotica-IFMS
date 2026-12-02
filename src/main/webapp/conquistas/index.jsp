<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<%@ taglib prefix="t" tagdir="/WEB-INF/tags"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/fmt" prefix="fmt"%>

<t:layout titulo="pagina-conquistas">

	<header class="page-head circuit-bg">
		<div class="container">
			<nav aria-label="breadcrumb">
				<ol class="breadcrumb">
					<li class="breadcrumb-item"><a href="#">Início</a></li>
					<li class="breadcrumb-item active" aria-current="page">Conquistas</li>
				</ol>
			</nav>
			<span class="sec-label">// Resultados</span>
			<h1>Conquistas</h1>
			<p>Competições, premiações, protótipos e produções do
				laboratório.</p>
		</div>
	</header>

	<section class="block">
		<div class="container">
			<div class="row g-4">
				<div class="col-md-6">
					<div class="achievement h-100">
						<div class="d-flex gap-3 align-items-start">
							<div class="trophy">
								<i class="fa-solid fa-trophy"></i>
							</div>
							<div>
								<span class="badge badge-status px-2 py-1 mb-2">2025</span>
								<h3 class="h5 text-white">OBR — 2º lugar na etapa estadual</h3>
								<p class="text-muted-2">Modalidade artística da Olimpíada
									Brasileira de Robótica.</p>
								<a href="#" class="small">Atividade: OBR — Etapa estadual <i
									class="fa-solid fa-arrow-right"></i></a>
							</div>
						</div>
					</div>
				</div>
				<div class="col-md-6">
					<div class="achievement h-100">
						<div class="d-flex gap-3 align-items-start">
							<div class="trophy">
								<i class="fa-solid fa-trophy"></i>
							</div>
							<div>
								<span class="badge badge-status px-2 py-1 mb-2">00/00/0000</span>
								<h3 class="h5 text-white">Título da conquista</h3>
								<p class="text-muted-2">Descrição da conquista associada à
									atividade.</p>
								<a href="#" class="small">Atividade relacionada <i
									class="fa-solid fa-arrow-right"></i></a>
							</div>
						</div>
					</div>
				</div>
				<div class="col-md-6">
					<div class="achievement h-100">
						<div class="d-flex gap-3 align-items-start">
							<div class="trophy">
								<i class="fa-solid fa-trophy"></i>
							</div>
							<div>
								<span class="badge badge-status px-2 py-1 mb-2">00/00/0000</span>
								<h3 class="h5 text-white">Título da conquista</h3>
								<p class="text-muted-2">Descrição da conquista associada à
									atividade.</p>
								<a href="#" class="small">Atividade relacionada <i
									class="fa-solid fa-arrow-right"></i></a>
							</div>
						</div>
					</div>
				</div>
			</div>
			<nav class="mt-4" aria-label="Paginação">
				<ul class="pagination justify-content-center mb-0">
					<li class="page-item disabled"><a class="page-link" href="#">Anterior</a></li>
					<li class="page-item active"><a class="page-link" href="#">1</a></li>
					<li class="page-item"><a class="page-link" href="#">2</a></li>
					<li class="page-item"><a class="page-link" href="#">3</a></li>
					<li class="page-item"><a class="page-link" href="#">Próxima</a></li>
				</ul>
			</nav>

		</div>
	</section>

	<t:paginacao urlBase="/estudante?acao=estudante"
		paginaAtual="${paginaAtual}" totalPaginas="${totalPaginas}" />
</t:layout>
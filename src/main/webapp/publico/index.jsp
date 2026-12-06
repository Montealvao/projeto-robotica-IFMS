<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<%@ taglib prefix="t" tagdir="/WEB-INF/tags"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt"%>

<c:if test="${empty homeCarregada}">
	<c:redirect url="/home" />
</c:if>

<t:layout titulo="index">

	<header class="hero circuit-bg">
		<div class="container">
			<div class="row align-items-center">
				<div class="col-lg-8">
					<span class="tag mb-3"><i
						class="fa-solid fa-circle-nodes me-1"></i> <fmt:message
							key="hero.campus" /></span>
  
					<h1 class="mt-3">
						<fmt:message key="hero.titulo.part1" />
						<span><fmt:message key="hero.titulo.destaque" /></span>
						<fmt:message key="hero.titulo.part2" />
					</h1>

					<p class="lead mt-3">
						<fmt:message key="hero.desc" />
					</p>

					<div class="d-flex flex-wrap gap-2 mt-4">
						<a
							href="${pageContext.request.contextPath}/atividade?acao=atividade"
							class="btn btn-neon px-4"><i
							class="fa-solid fa-diagram-project me-2"></i>
						<fmt:message key="hero.btn.atividades" /></a> <a
							href="${pageContext.request.contextPath}/home?acao=equipe"
							class="btn btn-outline-neon px-4"><i
							class="fa-solid fa-people-group me-2"></i>
						<fmt:message key="hero.btn.equipe" /></a>
					</div>
					<div class="d-flex flex-wrap gap-2 mt-4">
						<span class="chip"><i class="fa-solid fa-graduation-cap"></i>
						<fmt:message key="hero.chip.ensino" /></span> <span class="chip"><i
							class="fa-solid fa-flask"></i>
						<fmt:message key="hero.chip.pesquisa" /></span> <span class="chip"><i
							class="fa-solid fa-handshake-angle"></i>
						<fmt:message key="hero.chip.extensao" /></span> <span class="chip"><i
							class="fa-solid fa-lightbulb"></i>
						<fmt:message key="hero.chip.inovacao" /></span>
					</div>
				</div>
			</div>
		</div>
	</header>

	<!-- ================= O QUE VOCÊ ENCONTRA ================= -->
	<section class="block">
		<div class="container">
			<span class="sec-label"><fmt:message key="sec.explore.label" /></span>
			<h2 class="sec-title">
				<fmt:message key="sec.explore.titulo" />
			</h2>

			<div class="row g-4 mt-2">
				<div class="col-md-6 col-lg-3">
					<a href="${pageContext.request.contextPath}/home?acao=sobre"
						class="d-block h-100">
						<div class="tcard">
							<div class="ico">
								<i class="fa-solid fa-clock-rotate-left"></i>
							</div>
							<h3>
								<fmt:message key="explore.sobre.titulo" />
							</h3>
							<p>
								<fmt:message key="explore.sobre.desc" />
							</p>
						</div>
					</a>
				</div>
				<div class="col-md-6 col-lg-3">
					<a href="${pageContext.request.contextPath}/estudante?acao=estudante"
						class="d-block h-100">
						<div class="tcard">
							<div class="ico">
								<i class="fa-solid fa-user-astronaut"></i>
							</div>
							<h3>
								<fmt:message key="explore.estudantes.titulo" />
							</h3>
							<p>
								<fmt:message key="explore.estudantes.desc" />
							</p>
						</div>
					</a>
				</div>
				<div class="col-md-6 col-lg-3">
					<a
						href="${pageContext.request.contextPath}/atividade?acao=atividade"
						class="d-block h-100">
						<div class="tcard">
							<div class="ico">
								<i class="fa-solid fa-diagram-project"></i>
							</div>
							<h3>
								<fmt:message key="explore.atividades.titulo" />
							</h3>
							<p>
								<fmt:message key="explore.atividades.desc" />
							</p>
						</div>
					</a>
				</div>
				<div class="col-md-6 col-lg-3">
					<a href="${pageContext.request.contextPath}/home?acao=contato"
						class="d-block h-100">
						<div class="tcard">
							<div class="ico">
								<i class="fa-solid fa-satellite-dish"></i>
							</div>
							<h3>
								<fmt:message key="explore.contato.titulo" />
							</h3>
							<p>
								<fmt:message key="explore.contato.desc" />
							</p>
						</div>
					</a>
				</div>
			</div>
		</div>
	</section>

	<!-- ================= DESTAQUES: ATIVIDADES ================= -->
	<section class="block alt">
		<div class="container">
			<div
				class="d-flex justify-content-between align-items-end flex-wrap gap-2">
				<div>
					<span class="sec-label"><fmt:message
							key="sec.destaque.label" /></span>
					<h2 class="sec-title">
						<fmt:message key="sec.destaque.titulo" />
					</h2>
				</div>
				<a
					href="${pageContext.request.contextPath}/atividade?acao=atividade"
					class="mb-3"><fmt:message key="btn.ver.todas" /> <i
					class="fa-solid fa-arrow-right ms-1"></i></a>
			</div>

			<c:choose>
				<c:when test="${not empty atividadesDestaque}">
					<div class="row g-4 mt-1">
						<c:forEach var="ativ" items="${atividadesDestaque}">
							<div class="col-md-6">
								<div class="tcard h-100 d-flex flex-column">
									<div class="d-flex justify-content-between mb-2">
										<span class="badge badge-type px-2 py-1">
											<c:choose>
												<c:when test="${ativ.tipo eq 'Projeto'}"><fmt:message key="badge.projeto" /></c:when>
												<c:when test="${ativ.tipo eq 'Estágio'}"><fmt:message key="badge.estagio" /></c:when>
												<c:when test="${ativ.tipo eq 'Tarefa'}"><fmt:message key="opcao.tarefa" /></c:when>
												<c:when test="${ativ.tipo eq 'Oficina'}"><fmt:message key="opcao.oficina" /></c:when>
												<c:when test="${ativ.tipo eq 'Palestra'}"><fmt:message key="opcao.palestra" /></c:when>
												<c:when test="${ativ.tipo eq 'Evento'}"><fmt:message key="opcao.evento" /></c:when>
												<c:when test="${ativ.tipo eq 'Competição'}"><fmt:message key="badge.competicao" /></c:when>
												<c:when test="${ativ.tipo eq 'Visita'}"><fmt:message key="opcao.visita" /></c:when>
												<c:otherwise><c:out value="${ativ.tipo}" /></c:otherwise>
											</c:choose>
										</span>

										<c:choose>
											<c:when test="${ativ.situacao eq 'Concluída'}">
												<span class="badge badge-status px-2 py-1"
													style="color:var(--neon);background:var(--neon-dim);border-color:rgba(25,230,180,.35)">
													<fmt:message key="badge.concluida" />
												</span>
											</c:when>
											<c:when test="${ativ.situacao eq 'Em andamento'}">
												<span class="badge badge-status px-2 py-1">
													<fmt:message key="badge.andamento" />
												</span>
											</c:when>
											<c:otherwise>
												<span class="badge badge-status px-2 py-1">
													<fmt:message key="opcao.planejada" />
												</span>
											</c:otherwise>
										</c:choose>
									</div>

									<h3>
										<c:out value="${ativ.titulo}" />
									</h3>
									<p class="clamp-3">
										<c:out value="${ativ.descricao}" />
									</p>

									<div class="mt-auto">
										<hr style="border-color: var(--line); opacity: 1">
										<div class="d-flex justify-content-between small text-muted-2">
											<span>
												<i class="fa-regular fa-calendar me-1"></i>
												<c:out value="${not empty ativ.periodosDescricao ? ativ.periodosDescricao : '—'}" />
											</span>
											<a href="${pageContext.request.contextPath}/atividade?acao=detalhar&id=${ativ.id}">
												<fmt:message key="btn.detalhes" /> <i class="fa-solid fa-arrow-right"></i>
											</a>
										</div>
									</div>
								</div>
							</div>
						</c:forEach>
					</div>
				</c:when>
				<c:otherwise>
					<div class="mt-3">
						<jsp:include page="/WEB-INF/includes/lista-vazia.jsp" />
					</div>
				</c:otherwise>
			</c:choose>
		</div>
	</section>

	<!-- ================= CONQUISTA + LINHA DO TEMPO ================= -->
	<section class="block">
		<div class="container">
			<div class="row g-5">
				<div class="col-lg-6">
					<span class="sec-label"><fmt:message
							key="sec.resultados.label" /></span>
					<h2 class="sec-title">
						<fmt:message key="sec.resultados.titulo" />
					</h2>

					<c:choose>
						<c:when test="${not empty conquistaDestaque}">
							<div class="achievement mt-4">
								<div class="d-flex gap-3 align-items-start">
									<div class="trophy">
										<i class="fa-solid fa-trophy"></i>
									</div>
									<div>
										<span class="badge badge-status px-2 py-1 mb-2">
											<c:choose>
												<c:when test="${not empty conquistaDestaque.data}">
													<fmt:formatDate value="${conquistaDestaque.data}" pattern="yyyy" />
												</c:when>
												<c:otherwise>—</c:otherwise>
											</c:choose>
										</span>
										<h3 class="h5 text-white">
											<a href="${pageContext.request.contextPath}/conquista?acao=detalhar&id=${conquistaDestaque.id}"
												class="text-white text-decoration-none">
												<c:out value="${conquistaDestaque.titulo}" />
											</a>
										</h3>
										<p class="text-muted-2 mb-0">
											<c:out value="${conquistaDestaque.descricao}" />
										</p>
									</div>
								</div>
							</div>
						</c:when>
						<c:otherwise>
							<div class="mt-4">
								<jsp:include page="/WEB-INF/includes/lista-vazia.jsp" />
							</div>
						</c:otherwise>
					</c:choose>
				</div>

				<div class="col-lg-6">
					<span class="sec-label"><fmt:message
							key="sec.trajetoria.label" /></span>
					<h2 class="sec-title">
						<fmt:message key="sec.trajetoria.titulo" />
					</h2>

					<c:choose>
						<c:when test="${not empty linhaTempo}">
							<div class="timeline mt-4">
								<c:forEach var="item" items="${linhaTempo}">
									<div class="t-item">
										<div class="when">
											<c:choose>
												<c:when test="${not empty item.periodosDescricao}">
													<c:out value="${item.periodosDescricao}" />
												</c:when>
												<c:when test="${not empty item.dataInicio}">
													<fmt:formatDate value="${item.dataInicio}" pattern="yyyy" />
												</c:when>
												<c:otherwise>—</c:otherwise>
											</c:choose>
										</div>
										<h4>
											<a href="${pageContext.request.contextPath}/atividade?acao=detalhar&id=${item.id}"
												class="text-decoration-none">
												<c:out value="${item.titulo}" />
											</a>
										</h4>
										<p>
											<c:out value="${item.descricao}" />
										</p>
									</div>
								</c:forEach>
							</div>
						</c:when>
						<c:otherwise>
							<div class="mt-4">
								<jsp:include page="/WEB-INF/includes/lista-vazia.jsp" />
							</div>
						</c:otherwise>
					</c:choose>
				</div>
			</div>
		</div>
	</section>
	
	<!-- ================= ESTUDANTES ================= -->
	<section class="block alt">
		<div class="container">
			<div
				class="d-flex justify-content-between align-items-end flex-wrap gap-2">
				<div>
					<span class="sec-label"><fmt:message key="sec.pessoas.label" /></span>
					<h2 class="sec-title">
						<fmt:message key="sec.pessoas.titulo" />
					</h2>
				</div>
				<a href="${pageContext.request.contextPath}/estudante?acao=estudante"
					class="mb-3"><fmt:message key="btn.ver.todos" /> <i
					class="fa-solid fa-arrow-right ms-1"></i></a>
			</div>

			<c:choose>
				<c:when test="${not empty estudantesDestaque}">
					<div class="row g-4 mt-1">
						<c:forEach var="est" items="${estudantesDestaque}">
							<div class="col-md-6 col-lg-4">
								<div class="tcard d-flex gap-3 h-100">
									<div class="avatar flex-shrink-0">
										<c:choose>
											<c:when test="${not empty est.foto}">
												<img src="${pageContext.request.contextPath}/${est.foto}"
													alt="<c:out value='${est.nome}' />"
													style="width: 100%; height: 100%; object-fit: cover; border-radius: inherit;">
											</c:when>
											<c:otherwise>
												<i class="fa-solid fa-user"></i>
											</c:otherwise>
										</c:choose>
									</div>
									<div class="d-flex flex-column">
										<h4>
											<c:out value="${est.nome}" />
										</h4>
										<p class="clamp-3">
											<c:out value="${est.minibio}" />
										</p>
										<a
											href="${pageContext.request.contextPath}/estudante?acao=detalhar&id=${est.id}"
											class="small d-inline-block mt-auto pt-2"><fmt:message
												key="btn.ver.perfil" /></a>
									</div>
								</div>
							</div>
						</c:forEach>
					</div>
				</c:when>
				<c:otherwise>
					<div class="mt-3">
						<jsp:include page="/WEB-INF/includes/lista-vazia.jsp" />
					</div>
				</c:otherwise>
			</c:choose>
		</div>
	</section>

	<!-- ================= PÚBLICOS / CTA ================= -->
	<section class="block">
		<div class="container">
			<span class="sec-label"><fmt:message key="sec.publicos.label" /></span>
			<h2 class="sec-title">
				<fmt:message key="sec.publicos.titulo" />
			</h2>
			<div class="row g-4 mt-2">
				<div class="col-md-6 col-lg-3">
					<div class="tcard tcard-static">
						<div class="ico">
							<i class="fa-solid fa-graduation-cap"></i>
						</div>
						<h4>
							<fmt:message key="publico.estudantes.titulo" />
						</h4>
						<p>
							<fmt:message key="publico.estudantes.desc" />
						</p>
					</div>
				</div>
				<div class="col-md-6 col-lg-3">
					<div class="tcard tcard-static">
						<div class="ico">
							<i class="fa-solid fa-school"></i>
						</div>
						<h4>
							<fmt:message key="publico.escolas.titulo" />
						</h4>
						<p>
							<fmt:message key="publico.escolas.desc" />
						</p>
					</div>
				</div>
				<div class="col-md-6 col-lg-3">
					<div class="tcard tcard-static">
						<div class="ico">
							<i class="fa-solid fa-building-columns"></i>
						</div>
						<h4>
							<fmt:message key="publico.gestao.titulo" />
						</h4>
						<p>
							<fmt:message key="publico.gestao.desc" />
						</p>
					</div>
				</div>
				<div class="col-md-6 col-lg-3">
					<div class="tcard tcard-static">
						<div class="ico">
							<i class="fa-solid fa-earth-americas"></i>
						</div>
						<h4>
							<fmt:message key="publico.externo.titulo" />
						</h4>
						<p>
							<fmt:message key="publico.externo.desc" />
						</p>
					</div>
				</div>
			</div>
		</div>
	</section>

</t:layout>
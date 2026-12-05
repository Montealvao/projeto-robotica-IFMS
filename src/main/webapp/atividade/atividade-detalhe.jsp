<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<%@ taglib prefix="t" tagdir="/WEB-INF/tags"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt"%>

<t:layout titulo="pagina-detalhe-atividade">

	<t:header secaoKey="label.atividade" paiKey="breadcrumb.atividades"
		paiUrl="/atividade?acao=atividade" atualTexto="${atividade.titulo}">
		<h1>
			<c:out value="${atividade.titulo}" />
		</h1>
		<p>
			<fmt:message key="page.atividade.desc" />
		</p>
	</t:header>

	<section class="block">
		<div class="container">
			<div class="row g-5">
				<div class="col-lg-7">
					<div class="d-flex gap-2 mb-3">
						<span class="badge badge-type px-2 py-1"> <c:choose>
								<c:when test="${atividade.tipo eq 'Projeto'}">
									<fmt:message key="badge.projeto" />
								</c:when>
								<c:when test="${atividade.tipo eq 'Estágio'}">
									<fmt:message key="badge.estagio" />
								</c:when>
								<c:when test="${atividade.tipo eq 'Tarefa'}">
									<fmt:message key="opcao.tarefa" />
								</c:when>
								<c:when test="${atividade.tipo eq 'Oficina'}">
									<fmt:message key="opcao.oficina" />
								</c:when>
								<c:when test="${atividade.tipo eq 'Palestra'}">
									<fmt:message key="opcao.palestra" />
								</c:when>
								<c:when test="${atividade.tipo eq 'Evento'}">
									<fmt:message key="opcao.evento" />
								</c:when>
								<c:when test="${atividade.tipo eq 'Competição'}">
									<fmt:message key="badge.competicao" />
								</c:when>
								<c:when test="${atividade.tipo eq 'Visita'}">
									<fmt:message key="opcao.visita" />
								</c:when>
								<c:otherwise>
									<c:out value="${atividade.tipo}" />
								</c:otherwise>
							</c:choose>
						</span>

						<c:choose>
							<c:when test="${atividade.situacao eq 'Concluída'}">
								<span class="badge badge-status px-2 py-1"
									style="color: var(- -neon); background: var(- -neon-dim); border-color: rgba(25, 230, 180, .35)">
									<fmt:message key="badge.concluida" />
								</span>
							</c:when>
							<c:when test="${atividade.situacao eq 'Em andamento'}">
								<span class="badge badge-status px-2 py-1"> <fmt:message
										key="badge.andamento" />
								</span>
							</c:when>
							<c:otherwise>
								<span class="badge badge-status px-2 py-1"> <fmt:message
										key="opcao.planejada" />
								</span>
							</c:otherwise>
						</c:choose>
					</div>

					<span class="sec-label"><fmt:message key="label.descricao" /></span>
					<h2 class="sec-title">
						<fmt:message key="titulo.sobre.atividade" />
					</h2>
					<p class="text-muted-2">
						<c:out value="${atividade.descricao}" />
					</p>
				</div>

				<div class="col-lg-5">
					<div class="tcard">
						<h3 class="mb-3">
							<fmt:message key="card.informacoes" />
						</h3>
						<ul class="meta-list">
							<li><span><fmt:message key="info.tipo" /></span> <span>
									<c:choose>
										<c:when test="${atividade.tipo eq 'Projeto'}">
											<fmt:message key="badge.projeto" />
										</c:when>
										<c:when test="${atividade.tipo eq 'Estágio'}">
											<fmt:message key="badge.estagio" />
										</c:when>
										<c:when test="${atividade.tipo eq 'Tarefa'}">
											<fmt:message key="opcao.tarefa" />
										</c:when>
										<c:when test="${atividade.tipo eq 'Oficina'}">
											<fmt:message key="opcao.oficina" />
										</c:when>
										<c:when test="${atividade.tipo eq 'Palestra'}">
											<fmt:message key="opcao.palestra" />
										</c:when>
										<c:when test="${atividade.tipo eq 'Evento'}">
											<fmt:message key="opcao.evento" />
										</c:when>
										<c:when test="${atividade.tipo eq 'Competição'}">
											<fmt:message key="badge.competicao" />
										</c:when>
										<c:when test="${atividade.tipo eq 'Visita'}">
											<fmt:message key="opcao.visita" />
										</c:when>
										<c:otherwise>
											<c:out value="${atividade.tipo}" />
										</c:otherwise>
									</c:choose>
							</span></li>
							<li><span><fmt:message key="info.situacao" /></span> <span>
									<c:choose>
										<c:when test="${atividade.situacao eq 'Planejada'}">
											<fmt:message key="opcao.planejada" />
										</c:when>
										<c:when test="${atividade.situacao eq 'Em andamento'}">
											<fmt:message key="badge.andamento" />
										</c:when>
										<c:when test="${atividade.situacao eq 'Concluída'}">
											<fmt:message key="badge.concluida" />
										</c:when>
										<c:otherwise>
											<c:out value="${atividade.situacao}" />
										</c:otherwise>
									</c:choose>
							</span></li>
							<li><span><fmt:message key="info.inicio" /></span> <span>
									<c:choose>
										<c:when test="${not empty atividade.dataInicio}">
											<fmt:formatDate value="${atividade.dataInicio}"
												pattern="dd/MM/yyyy" />
										</c:when>
										<c:otherwise>—</c:otherwise>
									</c:choose>
							</span></li>
							<li><span><fmt:message key="info.termino" /></span> <span>
									<c:choose>
										<c:when test="${not empty atividade.dataFim}">
											<fmt:formatDate value="${atividade.dataFim}"
												pattern="dd/MM/yyyy" />
										</c:when>
										<c:otherwise>—</c:otherwise>
									</c:choose>
							</span></li>
							<li><span><fmt:message key="info.coordenador" /></span> <span>
									<c:choose>
										<c:when test="${not empty coordenador}">
											<a
												href="${pageContext.request.contextPath}/coordenador?acao=detalhar&id=${coordenador.id}">
												<c:out value="${coordenador.nome}" />
											</a>
										</c:when>
										<c:otherwise>—</c:otherwise>
									</c:choose>
							</span></li>
							<li><span><fmt:message key="info.periodos" /></span> <span>
									<c:choose>
										<c:when test="${not empty listaPeriodos}">
											<c:forEach var="periodo" items="${listaPeriodos}"
												varStatus="status">
												<c:out value="${periodo.descricao}" />
												<c:if test="${not status.last}"> · </c:if>
											</c:forEach>
										</c:when>
										<c:otherwise>—</c:otherwise>
									</c:choose>
							</span></li>
						</ul>
					</div>
				</div>
			</div>
		</div>
	</section>

	<section class="block alt">
		<div class="container">
			<span class="sec-label"><fmt:message key="label.equipe" /></span>
			<h2 class="sec-title">
				<fmt:message key="titulo.participantes" />
			</h2>
			<div class="table-wrap mt-4 table-responsive">
				<table class="table table-tech table-hover">
					<thead>
						<tr>
							<th><fmt:message key="tabela.estudante" /></th>
							<th><fmt:message key="tabela.funcao" /></th>
							<th><fmt:message key="tabela.contribuicao" /></th>
						</tr>
					</thead>
					<tbody>
						<tr>
							<td><a href="#">Nome do estudante</a></td>
							<td>Função exercida</td>
							<td>Descrição da contribuição do estudante.</td>
						</tr>
						<tr>
							<td><a href="#">Nome do estudante</a></td>
							<td>Função exercida</td>
							<td>Descrição da contribuição do estudante.</td>
						</tr>
						<tr>
							<td><a href="#">Nome do estudante</a></td>
							<td>Função exercida</td>
							<td>Descrição da contribuição do estudante.</td>
						</tr>
					</tbody>
				</table>
			</div>
			<a href="${pageContext.request.contextPath}/atividade?acao=atividade"
				class="btn btn-ghost mt-4"> <i
				class="fa-solid fa-arrow-left me-2"></i> <fmt:message
					key="btn.voltar.atividades" />
			</a>
		</div>
	</section>

	<c:choose>
		<c:when test="${not empty listaConquistas}">
			<div class="row g-4 mt-1">
				<c:forEach var="conquista" items="${listaConquistas}">
					<div class="col-md-6">
						<div class="achievement h-100">
							<div class="d-flex gap-3 align-items-start">
								<div class="trophy">
									<i class="fa-solid fa-trophy"></i>
								</div>
								<div>
									<c:if test="${not empty conquista.data}">
										<span class="badge badge-status px-2 py-1 mb-2"> <fmt:formatDate
												value="${conquista.data}" pattern="dd/MM/yyyy" />
										</span>
									</c:if>
									<h3 class="h5 text-white">
										<c:out value="${conquista.titulo}" />
									</h3>
									<p class="text-muted-2 mb-0">
										<c:out value="${conquista.descricao}" />
									</p>
								</div>
							</div>
						</div>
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

</t:layout>
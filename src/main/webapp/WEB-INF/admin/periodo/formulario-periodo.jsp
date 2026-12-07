<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<%@ taglib prefix="t" tagdir="/WEB-INF/tags"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt"%>

<c:set var="tituloPaginaKey"
	value="${not empty periodo and not empty periodo.id ? 'periodo.titulo.editar' : 'navbar.novo.periodo'}" />

<t:layout titulo="${tituloPaginaKey}">

	<t:header secaoKey="breadcrumb.gerenciar"
		paiKey="breadcrumb.gerenciar" paiUrl="/coordenador?acao=painel"
		atualKey="${tituloPaginaKey}">
		<h1>
			<fmt:message key="${tituloPaginaKey}" />
		</h1>
		<p>
			<fmt:message key="page.novo.periodo.desc" />
		</p>
	</t:header>

	<section class="block">
		<div class="container">

			<jsp:include page="/WEB-INF/includes/mensagens.jsp" />

			<div class="row g-4">
				<div class="col-lg-8">
					<div class="form-panel">
						<form action="${pageContext.request.contextPath}/periodo" method="post">
							<input type="hidden" name="acao" value="salvar" />
							<c:if test="${not empty periodo and not empty periodo.id}">
								<input type="hidden" name="id" value="${periodo.id}" />
							</c:if>

							<div class="row g-3">
								<div class="col-md-6">
									<label for="ano" class="form-label">
										<fmt:message key="label.ano" /> *
									</label>
									<input type="number" class="form-control" id="ano" name="ano"
										min="2000" max="2100" placeholder="2026"
										value="${periodo.ano}" required />
								</div>

								<div class="col-md-6">
									<label for="semestre" class="form-label">
										<fmt:message key="label.semestre" /> *
									</label>
									<select class="form-select" id="semestre" name="semestre" required>
										<option value=""><fmt:message key="form.selecione" /></option>
										<option value="1" ${periodo.semestre eq 1 ? 'selected' : ''}>
											<fmt:message key="periodo.semestre.1" />
										</option>
										<option value="2" ${periodo.semestre eq 2 ? 'selected' : ''}>
											<fmt:message key="periodo.semestre.2" />
										</option>
									</select>
								</div>
							</div>

							<div class="d-flex gap-2 mt-4">
								<button type="submit" class="btn btn-neon px-4">
									<i class="fa-solid fa-floppy-disk me-2"></i>
									<fmt:message key="geral.salvar" />
								</button>
								<a href="${pageContext.request.contextPath}/periodo?acao=admin-periodo"
									class="btn btn-ghost px-4">
									<fmt:message key="geral.cancelar" />
								</a>
							</div>
						</form>
					</div>
				</div>

				<div class="col-lg-4">
					<div class="side-note">
						<strong><fmt:message key="sidenote.atencao" /></strong><br>
						<fmt:message key="sidenote.atencao.periodo" />
					</div>
				</div>
			</div>
		</div>
	</section>

</t:layout>
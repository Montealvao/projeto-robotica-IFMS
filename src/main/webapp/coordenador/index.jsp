<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<%@ taglib prefix="t" tagdir="/WEB-INF/tags"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/fmt" prefix="fmt"%>

<t:layout titulo="pagina-coordenadores">

	<t:header secaoKey="sec.pessoas.label"
		atualKey="breadcrumb.coordenadores">
		<h1>
			<fmt:message key="breadcrumb.coordenadores" />
		</h1>
		<p>
			<fmt:message key="page.coordenadores.desc" />
		</p>
	</t:header>

	<section class="block">
		<div class="container">
			<div class="row g-4">

				<c:choose>
					<c:when test="${not empty listaCoordenadores}">
						<c:forEach var="coordenador" items="${listaCoordenadores}">
							<div class="col-md-6 col-lg-4">
								<div class="tcard d-flex gap-3">
									<c:choose>
										<c:when test="${not empty coordenador.foto}">
											<img
												src="${pageContext.request.contextPath}/${coordenador.foto}"
												alt="<c:out value='${coordenador.nome}'/>"
												class="rounded-circle object-fit-cover border border-secondary"
												style="width: 50px; height: 50px;">
										</c:when>
										<c:otherwise>
											<div class="avatar flex-shrink-0">
												<i class="fa-solid fa-user"></i>
											</div>
										</c:otherwise>
									</c:choose>

									<div>
										<h4 class="clamp-3">
											<c:out value="${coordenador.nome }"></c:out>
										</h4>
										<p class="clamp-3">
											<c:out value="${coordenador.minibio }"></c:out>
										</p>
										<div class="mt-2">
											<span class="badge badge-type px-2 py-1">3 <fmt:message
													key="label.atividades.min" /></span>
										</div>
										<a
											href="${pageContext.request.contextPath}/coordenador?acao=detalhar&id=${coordenador.id}"
											class="small d-inline-block mt-2"><fmt:message
												key="btn.ver.perfil" /></a>
									</div>
								</div>
							</div>
						</c:forEach>
					</c:when>
					<c:otherwise>
						<div class="col-12">
							<jsp:include page="/WEB-INF/includes/lista-vazia.jsp" />
						</div>
					</c:otherwise>
				</c:choose>


			</div>
		</div>
	</section>

</t:layout>

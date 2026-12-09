<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="t" tagdir="/WEB-INF/tags" %>
<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt" %>

<fmt:message key="navbar.contato" var="tituloPagina" />
<t:layout titulo="${tituloPagina}">

  <header class="page-head circuit-bg">
    <div class="container">
      <nav aria-label="breadcrumb">
        <ol class="breadcrumb">
          <li class="breadcrumb-item">
            <a href="${pageContext.request.contextPath}/"><fmt:message key="navbar.inicio" /></a>
          </li>
          <li class="breadcrumb-item active" aria-current="page">
            <fmt:message key="navbar.contato" />
          </li>
        </ol>
      </nav>
      <span class="sec-label"><fmt:message key="contato.tag" /></span>
      <h1><fmt:message key="contato.titulo" /></h1>
      <p><fmt:message key="contato.subtitulo" /></p>
    </div>
  </header>

  <section class="block">
    <div class="container">
      <div class="row g-5">
        <div class="col-lg-6">
          <span class="sec-label"><fmt:message key="contato.onde.tag" /></span>
          <h2 class="sec-title"><fmt:message key="contato.onde.titulo" /></h2>
          <div class="info-row">
            <i class="fa-solid fa-building-columns"></i>
            <div>
              <strong><fmt:message key="contato.instituicao.label" /></strong>
              <span><fmt:message key="contato.instituicao.valor" /></span>
            </div>
          </div>
          <div class="info-row">
            <i class="fa-solid fa-location-dot"></i>
            <div>
              <strong><fmt:message key="contato.campus.label" /></strong>
              <span><fmt:message key="contato.campus.valor" /></span>
            </div>
          </div>
          <div class="info-row">
            <i class="fa-solid fa-door-open"></i>
            <div>
              <strong><fmt:message key="contato.lab.label" /></strong>
              <span><fmt:message key="contato.lab.valor" /></span>
            </div>
          </div>
          <div class="info-row">
            <i class="fa-solid fa-envelope"></i>
            <div>
              <strong><fmt:message key="login.email" /></strong>
              <span>robotica.cg@ifms.edu.br</span>
            </div>
          </div>
          <div class="info-row">
            <i class="fa-solid fa-clock"></i>
            <div>
              <strong><fmt:message key="contato.atendimento.label" /></strong>
              <span><fmt:message key="contato.atendimento.valor" /></span>
            </div>
          </div>
        </div>

        <div class="col-lg-6">
          <span class="sec-label"><fmt:message key="contato.redes.tag" /></span>
          <h2 class="sec-title"><fmt:message key="contato.redes.titulo" /></h2>
          <div class="achievement mt-4" style="border-color:rgba(25,230,180,.4);background:linear-gradient(135deg,rgba(25,230,180,.08),transparent 60%),var(--panel)">
            <div class="d-flex gap-3 align-items-start">
              <div class="trophy" style="color:var(--neon)"><i class="fa-brands fa-instagram"></i></div>
              <div>
                <h3 class="h5 text-white">@robotican.cg</h3>
                <p class="text-muted-2"><fmt:message key="contato.instagram.desc" /></p>
                <a href="https://www.instagram.com/robotican.cg" target="_blank" rel="noopener" class="btn btn-outline-neon btn-sm">
                  <fmt:message key="contato.instagram.btn" /> <i class="fa-solid fa-arrow-up-right-from-square ms-1"></i>
                </a>
              </div>
            </div>
          </div>
        </div>
      </div>
    </div>
  </section>

  <section class="block alt">
    <div class="container">
      <span class="sec-label"><fmt:message key="contato.creditos.tag" /></span>
      <h2 class="sec-title"><fmt:message key="contato.creditos.titulo" /></h2>
      <div class="row g-4 mt-2">
        <div class="col-md-6">
          <div class="tcard d-flex gap-3">
            <div class="avatar flex-shrink-0"><i class="fa-solid fa-code"></i></div>
            <div>
              <h4>Wellington Mariano Bragança</h4>
              <p><fmt:message key="contato.creditos.curso" /></p>
            </div>
          </div>
        </div>
        <div class="col-md-6">
          <div class="tcard d-flex gap-3">
            <div class="avatar flex-shrink-0"><i class="fa-solid fa-code"></i></div>
            <div>
              <h4>Guilherme Henrique Montealvão da Costa</h4>
              <p><fmt:message key="contato.creditos.curso" /></p>
            </div>
          </div>
        </div>
      </div>
      <p class="text-muted-2 mt-4 mb-0 small"><fmt:message key="contato.creditos.disciplina" /></p>
    </div>
  </section>

</t:layout>
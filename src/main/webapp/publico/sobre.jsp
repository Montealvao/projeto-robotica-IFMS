<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="t" tagdir="/WEB-INF/tags" %>
<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt" %>

<fmt:message key="navbar.sobre" var="tituloPagina" />
<t:layout titulo="${tituloPagina}">

  <header class="page-head circuit-bg">
    <div class="container">
      <nav aria-label="breadcrumb">
        <ol class="breadcrumb">
          <li class="breadcrumb-item">
            <a href="${pageContext.request.contextPath}/"><fmt:message key="navbar.inicio" /></a>
          </li>
          <li class="breadcrumb-item active" aria-current="page">
            <fmt:message key="navbar.sobre" />
          </li>
        </ol>
      </nav>
      <span class="sec-label"><fmt:message key="sobre.tag" /></span>
      <h1><fmt:message key="explore.sobre.titulo" /></h1>
      <p><fmt:message key="sobre.subtitulo" /></p>
    </div>
  </header>

  <section class="block">
    <div class="container">
      <div class="row g-5">
        <div class="col-lg-7">
          <span class="sec-label"><fmt:message key="sobre.historia.tag" /></span>
          <h2 class="sec-title"><fmt:message key="sobre.historia.titulo" /></h2>
          <p class="text-muted-2"><fmt:message key="sobre.historia.p1" /></p>
          <p class="text-muted-2"><fmt:message key="sobre.historia.p2" /></p>
        </div>
        <div class="col-lg-5">
          <div class="tcard">
            <h3 class="mb-3"><fmt:message key="sobre.dados.titulo" /></h3>
            <ul class="meta-list">
              <li><span><fmt:message key="contato.instituicao.label" /></span><span>IFMS</span></li>
              <li><span><fmt:message key="contato.campus.label" /></span><span>Campo Grande</span></li>
              <li><span><fmt:message key="sobre.dados.criacao" /></span><span><fmt:message key="sobre.dados.criacao.valor" /></span></li>
              <li><span><fmt:message key="navbar.coordenacao" /></span><span>Prof. Fábio Luiz Faria da Silva</span></li>
              <li><span>Instagram</span><span>@robotican.cg</span></li>
            </ul>
          </div>
        </div>
      </div>
    </div>
  </section>

  <section class="block alt">
    <div class="container">
      <span class="sec-label"><fmt:message key="sobre.objetivos.tag" /></span>
      <h2 class="sec-title"><fmt:message key="sobre.objetivos.titulo" /></h2>
      <div class="row g-4 mt-2">
        <div class="col-md-6 col-lg-3">
          <div class="tcard">
            <div class="ico"><i class="fa-solid fa-bullseye"></i></div>
            <h3><fmt:message key="sobre.obj1.titulo" /></h3>
            <p><fmt:message key="sobre.obj1.desc" /></p>
          </div>
        </div>
        <div class="col-md-6 col-lg-3">
          <div class="tcard">
            <div class="ico"><i class="fa-solid fa-bullseye"></i></div>
            <h3><fmt:message key="sobre.obj2.titulo" /></h3>
            <p><fmt:message key="sobre.obj2.desc" /></p>
          </div>
        </div>
        <div class="col-md-6 col-lg-3">
          <div class="tcard">
            <div class="ico"><i class="fa-solid fa-bullseye"></i></div>
            <h3><fmt:message key="sobre.obj3.titulo" /></h3>
            <p><fmt:message key="sobre.obj3.desc" /></p>
          </div>
        </div>
        <div class="col-md-6 col-lg-3">
          <div class="tcard">
            <div class="ico"><i class="fa-solid fa-bullseye"></i></div>
            <h3><fmt:message key="sobre.obj4.titulo" /></h3>
            <p><fmt:message key="sobre.obj4.desc" /></p>
          </div>
        </div>
      </div>
    </div>
  </section>

  <section class="block">
    <div class="container">
      <span class="sec-label"><fmt:message key="sobre.atuacao.tag" /></span>
      <h2 class="sec-title"><fmt:message key="sobre.atuacao.titulo" /></h2>
      <div class="row g-4 mt-2">
        <div class="col-md-6 col-lg-3">
          <div class="tcard">
            <div class="ico"><i class="fa-solid fa-graduation-cap"></i></div>
            <h3><fmt:message key="hero.chip.ensino" /></h3>
            <p><fmt:message key="sobre.atuacao.ensino.desc" /></p>
          </div>
        </div>
        <div class="col-md-6 col-lg-3">
          <div class="tcard">
            <div class="ico"><i class="fa-solid fa-flask"></i></div>
            <h3><fmt:message key="hero.chip.pesquisa" /></h3>
            <p><fmt:message key="sobre.atuacao.pesquisa.desc" /></p>
          </div>
        </div>
        <div class="col-md-6 col-lg-3">
          <div class="tcard">
            <div class="ico"><i class="fa-solid fa-handshake-angle"></i></div>
            <h3><fmt:message key="hero.chip.extensao" /></h3>
            <p><fmt:message key="sobre.atuacao.extensao.desc" /></p>
          </div>
        </div>
        <div class="col-md-6 col-lg-3">
          <div class="tcard">
            <div class="ico"><i class="fa-solid fa-lightbulb"></i></div>
            <h3><fmt:message key="hero.chip.inovacao" /></h3>
            <p><fmt:message key="sobre.atuacao.inovacao.desc" /></p>
          </div>
        </div>
      </div>
    </div>
  </section>

</t:layout>
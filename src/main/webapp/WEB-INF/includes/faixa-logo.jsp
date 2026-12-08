<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt"%>

<div class="inst-bar">
  <div class="container d-flex align-items-center gap-3">
    <a href="https://www.ifms.edu.br" target="_blank" rel="noopener" aria-label="IFMS">
      <span class="inst-logo-plate">
        <img src="${pageContext.request.contextPath}/resources/img/logo-ifms.png"
             alt="Instituto Federal de Mato Grosso do Sul" class="inst-logo">
      </span>
    </a>
    <span class="inst-text"><fmt:message key="inst.faixa.texto" /></span>
  </div>
</div>
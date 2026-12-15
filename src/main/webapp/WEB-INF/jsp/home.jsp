<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt" %>
<!DOCTYPE html>
<html lang="en">
<head>
  <meta charset="UTF-8">
  <title>Acme Billing</title>
  <link rel="stylesheet" href="${pageContext.request.contextPath}/static/css/style.css">
  <link rel="icon" type="image/svg+xml" href="${pageContext.request.contextPath}/static/img/logo.svg">
</head>
<body>
<%@ include file="header.jsp" %>
<main>
  <h1>Billing summary</h1>
  <div class="cards">
    <div class="card"><strong>${invoiceCount}</strong>Invoices</div>
    <div class="card"><strong>${paymentCount}</strong>Payments</div>
    <div class="card"><strong>$<fmt:formatNumber value="${outstanding}" minFractionDigits="2"/></strong>Still to be paid</div>
  </div>
</main>
</body>
</html>

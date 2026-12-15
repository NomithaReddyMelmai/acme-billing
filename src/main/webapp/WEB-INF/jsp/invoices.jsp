<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt" %>
<!DOCTYPE html>
<html lang="en">
<head>
  <meta charset="UTF-8">
  <title>Invoices - Acme Billing</title>
  <link rel="stylesheet" href="${pageContext.request.contextPath}/static/css/style.css">
  <link rel="icon" type="image/svg+xml" href="${pageContext.request.contextPath}/static/img/logo.svg">
</head>
<body>
<%@ include file="header.jsp" %>
<main>
  <h1>Invoices</h1>
  <c:choose>
    <c:when test="${empty invoices}"><p>No invoices yet. Place an order in the storefront to create one.</p></c:when>
    <c:otherwise>
      <table>
        <tr><th>Invoice</th><th>Order</th><th>Customer</th><th>Total</th><th>Status</th></tr>
        <c:forEach var="invoice" items="${invoices}">
          <tr>
            <td><a href="${pageContext.request.contextPath}/invoice?id=${invoice.id}">#${invoice.id}</a></td>
            <td>#${invoice.orderId}</td>
            <td><c:out value="${invoice.customer}"/></td>
            <td>$${invoice.total}</td>
            <td>${invoice.status}</td>
          </tr>
        </c:forEach>
      </table>
    </c:otherwise>
  </c:choose>
</main>
</body>
</html>

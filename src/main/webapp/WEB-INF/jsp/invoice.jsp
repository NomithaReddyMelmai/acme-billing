<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt" %>
<!DOCTYPE html>
<html lang="en">
<head>
  <meta charset="UTF-8">
  <title>Invoice - Acme Billing</title>
  <link rel="stylesheet" href="${pageContext.request.contextPath}/static/css/style.css">
  <link rel="icon" type="image/svg+xml" href="${pageContext.request.contextPath}/static/img/logo.svg">
</head>
<body>
<%@ include file="header.jsp" %>
<main>
  <h1>Invoice #${invoice.id}</h1>
  <table>
    <tr><th>Customer</th><td><c:out value="${invoice.customer}"/></td></tr>
    <tr><th>Order</th><td>#${invoice.orderId}</td></tr>
    <tr><th>Created</th><td><fmt:formatDate value="${invoice.createdAt}" pattern="yyyy-MM-dd HH:mm"/></td></tr>
    <tr><th>Subtotal</th><td>$${invoice.subtotal}</td></tr>
    <tr><th>Tax</th><td>$${invoice.tax}</td></tr>
    <tr><th>Total</th><td>$${invoice.total}</td></tr>
    <tr><th>Status</th><td>${invoice.status}</td></tr>
  </table>
  <c:if test="${not invoice.paid}">
    <form method="post" action="${pageContext.request.contextPath}/invoice">
      <input type="hidden" name="id" value="${invoice.id}">
      <p>
        <label>Pay by
          <select name="method">
            <option value="CARD">Card</option>
            <option value="BANK_TRANSFER">Bank transfer</option>
          </select>
        </label>
        <button type="submit">Pay $${invoice.total}</button>
      </p>
    </form>
  </c:if>
</main>
</body>
</html>

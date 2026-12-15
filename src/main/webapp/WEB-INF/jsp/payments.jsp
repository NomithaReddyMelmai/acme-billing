<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt" %>
<!DOCTYPE html>
<html lang="en">
<head>
  <meta charset="UTF-8">
  <title>Payments - Acme Billing</title>
  <link rel="stylesheet" href="${pageContext.request.contextPath}/static/css/style.css">
  <link rel="icon" type="image/svg+xml" href="${pageContext.request.contextPath}/static/img/logo.svg">
</head>
<body>
<%@ include file="header.jsp" %>
<main>
  <h1>Payments</h1>
  <c:choose>
    <c:when test="${empty payments}"><p>No payments yet.</p></c:when>
    <c:otherwise>
      <table>
        <tr><th>Payment</th><th>Invoice</th><th>Customer</th><th>Amount</th><th>Method</th><th>Paid</th></tr>
        <c:forEach var="payment" items="${payments}">
          <tr>
            <td>#${payment.id}</td>
            <td><a href="${pageContext.request.contextPath}/invoice?id=${payment.invoiceId}">#${payment.invoiceId}</a></td>
            <td><c:out value="${payment.customer}"/></td>
            <td>$${payment.amount}</td>
            <td>${payment.method}</td>
            <td><fmt:formatDate value="${payment.paidAt}" pattern="yyyy-MM-dd HH:mm"/></td>
          </tr>
        </c:forEach>
      </table>
    </c:otherwise>
  </c:choose>
</main>
</body>
</html>

<%@page contentType="text/html;charset=UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<html>
<head>
  <title>Shortlisted Packages - Compare</title>
  <link rel="stylesheet" href="${pageContext.request.contextPath}/static/styles.css" />
</head>
<body>
  <div class="container">
    <h1>Shortlisted Packages - Compare</h1>
    <c:if test="${empty shortlistedPackages}">
      <p>No packages shortlisted. <a href="${pageContext.request.contextPath}/packages">Back to list</a></p>
    </c:if>
    <c:if test="${not empty shortlistedPackages}">
      <table class="compare">
        <thead><tr>
          <th>Package</th><th>Location</th><th>Duration</th><th>Price</th><th>Theme</th><th>Available</th><th>Remove</th>
        </tr></thead>
        <tbody>
          <c:forEach var="p" items="${shortlistedPackages}">
            <tr>
              <td>${p.packageName}</td>
              <td>${p.location}</td>
              <td>${p.durationDays}</td>
              <td>${p.pricePerPerson}</td>
              <td>${p.theme}</td>
              <td>${p.availableFrom} to ${p.availableTo}</td>
              <td>
                <form method="post" action="${pageContext.request.contextPath}/shortlist">
                  <input type="hidden" name="action" value="remove"/>
                  <input type="hidden" name="id" value="${p.id}"/>
                  <button type="submit">Remove</button>
                </form>
              </td>
            </tr>
          </c:forEach>
        </tbody>
      </table>
      <a href="${pageContext.request.contextPath}/packages">Back to list</a>
    </c:if>
  </div>
</body>
</html>

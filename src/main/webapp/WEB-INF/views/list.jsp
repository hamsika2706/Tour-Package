<%@page contentType="text/html;charset=UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<html>
<head>
  <title>Tour Packages</title>
  <link rel="stylesheet" href="${pageContext.request.contextPath}/static/styles.css" />
</head>
<body>
  <div class="container">
    <h1>Tour Packages</h1>
    <div class="controls">
      <form method="get" action="${pageContext.request.contextPath}/packages">
        <input name="location" placeholder="Location" value="${param.location}" />
        <select name="theme">
          <option value="">--Theme--</option>
          <option value="Adventure">Adventure</option>
          <option value="Pilgrimage">Pilgrimage</option>
          <option value="Beach">Beach</option>
          <option value="Heritage">Heritage</option>
        </select>
        <input name="minDuration" placeholder="Min days" value="${param.minDuration}" size="6"/>
        <input name="maxDuration" placeholder="Max days" value="${param.maxDuration}" size="6"/>
        <button type="submit">Filter</button>
        <a href="${pageContext.request.contextPath}/package-form">Add New Package</a> |
        <a href="${pageContext.request.contextPath}/shortlist">View Shortlist</a>
      </form>
    </div>

    <table class="packages">
      <thead><tr><th>Name</th><th>Location</th><th>Days</th><th>Price</th><th>Theme</th><th>Actions</th></tr></thead>
      <tbody>
        <c:forEach var="p" items="${packages}">
          <tr>
            <td><a href="${pageContext.request.contextPath}/package-detail?id=${p.id}">${p.packageName}</a></td>
            <td>${p.location}</td>
            <td>${p.durationDays}</td>
            <td>${p.pricePerPerson}</td>
            <td>${p.theme}</td>
            <td>
              <a href="${pageContext.request.contextPath}/package-form?id=${p.id}">Edit</a>
              <form method="post" action="${pageContext.request.contextPath}/package-delete" style="display:inline;">
                <input type="hidden" name="id" value="${p.id}"/>
                <button type="submit" onclick="return confirm('Delete this package?')">Delete</button>
              </form>
              <form method="post" action="${pageContext.request.contextPath}/shortlist" style="display:inline;">
                <input type="hidden" name="action" value="add"/>
                <input type="hidden" name="id" value="${p.id}"/>
                <button type="submit">Add to Shortlist</button>
              </form>
            </td>
          </tr>
        </c:forEach>
      </tbody>
    </table>
  </div>
</body>
</html>

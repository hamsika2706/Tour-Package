<%@page contentType="text/html;charset=UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<html>
<head>
  <title>Package Detail</title>
  <link rel="stylesheet" href="${pageContext.request.contextPath}/static/styles.css" />
</head>
<body>
  <div class="container">
    <h1>${packageDetail.packageName}</h1>
    <p><strong>Location:</strong> ${packageDetail.location}</p>
    <p><strong>Duration:</strong> ${packageDetail.durationDays} days</p>
    <p><strong>Price per person:</strong> ${packageDetail.pricePerPerson}</p>
    <p><strong>Theme:</strong> ${packageDetail.theme}</p>
    <p><strong>Available:</strong> ${packageDetail.availableFrom} to ${packageDetail.availableTo}</p>
    <p><strong>Description:</strong><br/> ${packageDetail.description}</p>
    <a href="${pageContext.request.contextPath}/packages">Back to list</a>
  </div>
</body>
</html>

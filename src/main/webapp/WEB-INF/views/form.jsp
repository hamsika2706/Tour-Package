<%@page contentType="text/html;charset=UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<html>
<head>
  <title>${package != null ? 'Edit' : 'Add'} Tour Package</title>
  <link rel="stylesheet" href="${pageContext.request.contextPath}/static/styles.css" />
</head>
<body>
  <div class="container">
    <h1>${package != null ? 'Edit' : 'Add'} Tour Package</h1>
    <form method="post" action="${pageContext.request.contextPath}/package-form">
      <input type="hidden" name="id" value="${package.id}"/>
      <label>Package Name: <input name="packageName" value="${package.packageName}" required/></label><br/>
      <label>Location: <input name="location" value="${package.location}" required/></label><br/>
      <label>Duration (days): <input name="durationDays" value="${package.durationDays}" required/></label><br/>
      <label>Price Per Person: <input name="pricePerPerson" value="${package.pricePerPerson}" required/></label><br/>
      <label>Theme: 
        <select name="theme">
          <option value="Adventure" ${package.theme == 'Adventure' ? 'selected' : ''}>Adventure</option>
          <option value="Pilgrimage" ${package.theme == 'Pilgrimage' ? 'selected' : ''}>Pilgrimage</option>
          <option value="Beach" ${package.theme == 'Beach' ? 'selected' : ''}>Beach</option>
          <option value="Heritage" ${package.theme == 'Heritage' ? 'selected' : ''}>Heritage</option>
        </select>
      </label><br/>
      <label>Available From: <input type="date" name="availableFrom" value="${package.availableFrom}" /></label><br/>
      <label>Available To: <input type="date" name="availableTo" value="${package.availableTo}" /></label><br/>
      <label>Description:<br/>
        <textarea name="description" rows="6" cols="60">${package.description}</textarea>
      </label><br/>
      <button type="submit">Save</button>
      <a href="${pageContext.request.contextPath}/packages">Cancel</a>
    </form>
  </div>
</body>
</html>

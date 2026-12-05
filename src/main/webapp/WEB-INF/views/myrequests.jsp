<%@ include file="header.jspf" %>
<h2>My Requests</h2>
<c:if test="${empty requests}"><p>No requests submitted yet.</p></c:if>
<c:if test="${not empty requests}">
<table>
  <tr><th>ID</th><th>Date</th><th>Category</th><th>Description</th><th>Priority</th><th>Status</th><th>Manager Remarks</th></tr>
  <c:forEach var="r" items="${requests}">
    <tr>
      <td><c:out value="${r.id}"/></td>
      <td><c:out value="${r.submit_date}"/></td>
      <td><c:out value="${r.category}"/></td>
      <td><c:out value="${r.description}"/></td>
      <td><c:out value="${r.priority}"/></td>
      <td><c:out value="${r.status}"/></td>
      <td><c:out value="${r.remarks}"/></td>
    </tr>
  </c:forEach>
</table>
</c:if>
<p><a href="<c:url value='/home'/>">Back to Home</a> | <a href="<c:url value='/logout'/>">Logout</a></p>
</body></html>

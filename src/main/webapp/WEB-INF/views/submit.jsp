<%@ include file="header.jspf" %>
<h2>Submit Maintenance Request</h2>
<%@ include file="msg.jspf" %>
<form action="<c:url value='/submit'/>" method="post">
  Category:
  <select name="category" required>
    <option value="">-- Select --</option>
    <c:forEach var="c" items="${categories}"><option value="${c}">${c}</option></c:forEach>
  </select>
  Description: <textarea name="description" rows="4" cols="40" required></textarea>
  Priority:
  <select name="priority" required>
    <c:forEach var="p" items="${priorities}"><option value="${p}">${p}</option></c:forEach>
  </select>
  <button type="submit">Submit</button>
</form>
<p><a href="<c:url value='/home'/>">Back to Home</a></p>
</body></html>

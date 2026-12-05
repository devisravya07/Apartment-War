<%@ include file="header.jspf" %>
<h2>Manager - All Requests</h2>
<%@ include file="msg.jspf" %>
<form action="<c:url value='/manager'/>" method="get">
  Category:
  <select name="category"><option value="">All</option>
    <c:forEach var="c" items="${categories}"><option value="${c}" ${c == param.category ? 'selected' : ''}>${c}</option></c:forEach>
  </select>
  Priority:
  <select name="priority"><option value="">All</option>
    <c:forEach var="p" items="${priorities}"><option value="${p}" ${p == param.priority ? 'selected' : ''}>${p}</option></c:forEach>
  </select>
  Status:
  <select name="status"><option value="">All</option>
    <c:forEach var="s" items="${statuses}"><option value="${s}" ${s == param.status ? 'selected' : ''}>${s}</option></c:forEach>
  </select>
  <button type="submit">Filter</button>
</form>
<c:if test="${empty requests}"><p>No requests found.</p></c:if>
<c:if test="${not empty requests}">
<table>
  <tr><th>ID</th><th>Resident</th><th>Category</th><th>Description</th><th>Priority</th><th>Date</th><th>Status / Remarks</th></tr>
  <c:forEach var="r" items="${requests}">
    <tr>
      <td><c:out value="${r.id}"/></td>
      <td><c:out value="${r.name}"/></td>
      <td><c:out value="${r.category}"/></td>
      <td><c:out value="${r.description}"/></td>
      <td><c:out value="${r.priority}"/></td>
      <td><c:out value="${r.submit_date}"/></td>
      <td>
        <form action="<c:url value='/manager'/>" method="post">
          <input type="hidden" name="id" value="${r.id}">
          <select name="status">
            <c:forEach var="s" items="${statuses}"><option value="${s}" ${s == r.status ? 'selected' : ''}>${s}</option></c:forEach>
          </select>
          <input name="remarks" placeholder="Remarks" value="<c:out value='${r.remarks}'/>">
          <button type="submit">Update</button>
        </form>
      </td>
    </tr>
  </c:forEach>
</table>
</c:if>
<p><a href="<c:url value='/logout'/>">Logout</a></p>
</body></html>

<%@ include file="header.jspf" %>
<h2>Welcome, <c:out value="${sessionScope.name}"/></h2>
<ul>
  <li><a href="<c:url value='/submit'/>">Submit Maintenance Request</a></li>
  <li><a href="<c:url value='/myrequests'/>">View My Requests</a></li>
  <li><a href="<c:url value='/logout'/>">Logout</a></li>
</ul>
</body></html>

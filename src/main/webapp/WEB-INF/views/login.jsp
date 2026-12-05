<%@ include file="header.jspf" %>
<h2>Resident Login</h2>
<%@ include file="msg.jspf" %>
<form action="<c:url value='/login'/>" method="post">
  Resident ID / Email: <input name="id" required>
  Password: <input type="password" name="password" required>
  <button type="submit">Login</button>
</form>
<p>New resident? <a href="<c:url value='/register'/>">Register here</a></p>
</body></html>

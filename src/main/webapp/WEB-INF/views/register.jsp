<%@ include file="header.jspf" %>
<h2>Resident Registration</h2>
<%@ include file="msg.jspf" %>
<form action="<c:url value='/register'/>" method="post">
  Resident ID: <input name="residentId" required>
  Resident Name: <input name="name" required>
  Apartment Number: <input name="apartmentNo" required>
  Phone Number: <input name="phone" required>
  Email ID: <input type="email" name="email" required>
  Password: <input type="password" name="password" required>
  <button type="submit">Register</button>
</form>
<p><a href="<c:url value='/login'/>">Back to Login</a></p>
</body></html>

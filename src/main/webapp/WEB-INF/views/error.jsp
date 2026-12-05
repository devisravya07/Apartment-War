<%@ page isErrorPage="true" %>
<%@ include file="header.jspf" %>
<c:choose>
  <c:when test="${pageContext.errorData.statusCode == 404}">
    <h2>Page Not Found (404)</h2>
    <p class="error">The page you requested does not exist.</p>
  </c:when>
  <c:otherwise>
    <h2>Something went wrong</h2>
    <p class="error">An error occurred. Please try again.</p>
  </c:otherwise>
</c:choose>
<p><a href="<c:url value='/login'/>">Go to Login</a></p>
</body></html>

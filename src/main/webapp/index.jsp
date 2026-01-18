
<%-- 
    Document   : index
    Created on : 16-01-2026, 07:39:41
    Author     : tungi
--%>

<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
    <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
    <title>JSP Page</title>
</head>
<body>

<%
    String message = (String) request.getAttribute("SUCCESS_MESSAGE");
    if (message != null) {
%>
    <p style="color:green;"><%= message %></p>
<%
    }
%>
<a href="login.jsp">Login</a>
<br/>
<a href="Register.jsp">Register</a>
</body>
</html>

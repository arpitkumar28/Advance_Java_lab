<%@ page language="java"
contentType="text/html; charset=UTF-8"
pageEncoding="UTF-8"%>

<!DOCTYPE html>
<html>

<head>

<meta charset="UTF-8">

<title>SmartQueue | Register</title>

<link rel="stylesheet"
href="<%=request.getContextPath()%>/style.css">

</head>

<body>

<header>

<h1>SmartQueue</h1>

<p>Student Registration</p>

</header>

<div class="card">

<h2>Create Account</h2>

<%if(request.getAttribute("error")!=null){%>

<div class="error">
<%=request.getAttribute("error")%>
</div>

<%}%>

<form action="RegisterServlet" method="post">

<input
name="username"
placeholder="Roll Number"
required>

<input
type="password"
name="password"
placeholder="Create Password"
required>

<input
type="password"
name="confirm"
placeholder="Confirm Password"
required>

<button type="submit">
Create Account
</button>

</form>

<p style="text-align:center">

Already registered?

<a href="login.jsp">
Login
</a>

</p>

<div class="footer">
Developed by Arpit Kumar | 24EARIT011
</div>

</div>

</body>
</html>
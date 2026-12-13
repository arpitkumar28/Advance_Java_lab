<%@ page language="java"
contentType="text/html; charset=UTF-8"
pageEncoding="UTF-8"%>

<!DOCTYPE html>
<html>

<head>

<meta charset="UTF-8">

<title>SmartQueue | Student</title>

<link rel="stylesheet"
href="<%=request.getContextPath()%>/style.css">

</head>

<body>

<header>

<h1>SmartQueue</h1>

<p>Student Queue Portal</p>

</header>

<div class="top">

Logged in as
<b><%=session.getAttribute("user")%></b>

|

<a class="logout"
href="LogoutServlet">
Logout
</a>

</div>

<div class="card">

<h2>Get Your Token</h2>

<%if(request.getAttribute("error")!=null){%>

<div class="error">
<%=request.getAttribute("error")%>
</div>

<%}%>

<form action="QueueServlet"
method="post">

<input
name="name"
placeholder="Student Name"
required>

<input
value="<%=session.getAttribute("user")%>"
readonly>

<select name="department">

<option>Examination Cell</option>

<option>Accounts Section</option>

<option>Administration</option>

<option>Scholarship Cell</option>

</select>

<button type="submit">
Generate Token
</button>

</form>

<div class="footer">
Fast | Digital | Queue Free
</div>

</div>

</body>
</html>
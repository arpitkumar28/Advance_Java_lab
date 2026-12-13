<%@ page language="java"
contentType="text/html; charset=UTF-8"
pageEncoding="UTF-8"%>

<!DOCTYPE html>
<html>

<head>

<meta charset="UTF-8">

<title>SmartQueue | Token</title>

<link rel="stylesheet"
href="<%=request.getContextPath()%>/style.css">

</head>

<body>

<header>

<h1>SmartQueue</h1>

<p>Your Digital Token</p>

</header>

<div class="top">

<a class="logout"
href="LogoutServlet">
Logout
</a>

</div>

<div class="card">

<h2>Token Generated</h2>

<p style="text-align:center">

Welcome
<b><%=request.getAttribute("name")%></b>

</p>

<div class="token">

Q-<%=request.getAttribute("token")%>

</div>

<div class="info">

Queue Position

<br>

<b>
<%=request.getAttribute("position")%>
</b>

<br>

Please wait for your turn.

</div>

<p style="text-align:center">

<a href="index.jsp">
Back to Student Portal
</a>

</p>

<div class="footer">

SmartQueue © 2026 |
Arpit Kumar

</div>

</div>

</body>
</html>
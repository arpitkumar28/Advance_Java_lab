<%@ page language="java"
contentType="text/html; charset=UTF-8"
pageEncoding="UTF-8"%>

<%@ page import="java.util.*" %>

<!DOCTYPE html>
<html>

<head>

<meta charset="UTF-8">

<title>SmartQueue | Admin</title>

<link rel="stylesheet"
href="<%=request.getContextPath()%>/style.css">

</head>

<body>

<header>

<h1>SmartQueue</h1>

<p>Admin Queue Dashboard</p>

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

<div class="box">

<h2>Queue Control</h2>

<div class="info">

Currently Called

<div class="token">

Q-<%=request.getAttribute("current")%>

</div>

</div>

<div class="actions">

<form action="AdminServlet"
method="post">

<button
name="action"
value="next">

Call Next

</button>

<button
name="action"
value="serve">

Mark Served

</button>

</form>

</div>

<h3>Live Queue</h3>

<table>

<tr>

<th>Token</th>
<th>Name</th>
<th>Roll No.</th>
<th>Department</th>
<th>Status</th>

</tr>

<%

List<Map<String,Object>> q =
(List<Map<String,Object>>)
request.getAttribute("queue");

if(q!=null)

for(Map<String,Object> m:q){

%>

<tr>

<td>
<b>Q-<%=m.get("token")%></b>
</td>

<td>
<%=m.get("name")%>
</td>

<td>
<%=m.get("roll")%>
</td>

<td>
<%=m.get("department")%>
</td>

<td>

<span class="badge">

<%=m.get("status")%>

</span>

</td>

</tr>

<%}%>

</table>

<div class="footer">

SmartQueue © 2026

<br>

Developed by Arpit Kumar | 24EARIT011

</div>

</div>

</body>
</html>
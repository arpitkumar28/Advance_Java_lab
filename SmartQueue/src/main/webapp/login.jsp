<%@ page language="java"
contentType="text/html; charset=UTF-8"
pageEncoding="UTF-8"%>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>SmartQueue | Login</title>

<link rel="stylesheet"
href="<%=request.getContextPath()%>/style.css">

<script>
function selectLogin(role){
    document.getElementById("role").value=role;

    document.getElementById("loginTitle").innerText=
        role=="STUDENT" ? "Student Login" : "Admin Login";

    document.getElementById("studentBtn").classList.toggle(
        "active",role=="STUDENT");

    document.getElementById("adminBtn").classList.toggle(
        "active",role=="ADMIN");
}
</script>

</head>

<body>

<header>
<h1>SmartQueue</h1>
<p>Digital College Queue Management System</p>
</header>

<div class="card">

<h2 id="loginTitle">Student Login</h2>

<div class="loginChoice">

<button type="button"
id="studentBtn"
class="choice active"
onclick="selectLogin('STUDENT')">
Student Login
</button>

<button type="button"
id="adminBtn"
class="choice"
onclick="selectLogin('ADMIN')">
Admin Login
</button>

</div>

<%if(request.getAttribute("error")!=null){%>

<div class="error">
<%=request.getAttribute("error")%>
</div>

<%}%>

<%if(request.getAttribute("success")!=null){%>

<div class="success">
<%=request.getAttribute("success")%>
</div>

<%}%>

<form action="LoginServlet" method="post">

<input type="hidden"
name="role"
id="role"
value="STUDENT">

<input
name="username"
placeholder="Roll Number / Username"
required>

<input
type="password"
name="password"
placeholder="Password"
required>

<button type="submit">
Login
</button>

</form>

<p class="register">
New student?
<a href="register.jsp">Create Account</a>
</p>

<div class="footer">
Developed by Arpit Kumar | 24EARIT011
</div>

</div>

</body>
</html>
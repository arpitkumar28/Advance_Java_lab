<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>

<%
String username = request.getParameter("username");
String password = request.getParameter("password");

String title;
String message;
String icon;
String color;

if (username == null || username.trim().isEmpty()) {

    title = "Login Error";
    message = "Username cannot be empty.";
    icon = "!";
    color = "#e53935";

}
else if (password == null || password.trim().isEmpty()) {

    title = "Login Error";
    message = "Password cannot be empty.";
    icon = "!";
    color = "#e53935";

}
else if (username.equals("student") && password.equals("12345")) {

    title = "Login Successful!";
    message = "Welcome, Arpit Kumar<br>Roll No: 24EARIT011";
    icon = "OK";
    color = "#138a13";

}
else {

    title = "Login Failed!";
    message = "Invalid username or password.";
    icon = "X";
    color = "#e53935";
}
%>

<!DOCTYPE html>
<html>
<head>

<meta charset="UTF-8">

<title>Login Validation</title>

<style>

* {
    box-sizing: border-box;
}

body {
    margin: 0;
    background: #d9ecff;
    font-family: Arial, sans-serif;
    height: 100vh;

    display: flex;
    justify-content: center;
    align-items: center;
}

.popup {
    width: 395px;
    min-height: 285px;

    background: white;

    border-radius: 8px;

    padding: 30px;

    text-align: center;

    box-shadow: 0 5px 18px rgba(0,0,0,0.28);
}

.icon {
    width: 58px;
    height: 58px;

    margin: 0 auto 15px;

    border: 4px solid <%=color%>;

    border-radius: 50%;

    color: <%=color%>;

    font-size: 22px;
    font-weight: bold;

    display: flex;
    justify-content: center;
    align-items: center;
}

h2 {
    margin: 5px 0 15px;

    color: <%=color%>;

    font-size: 21px;
}

p {
    color: #444;

    font-size: 15px;

    line-height: 1.7;

    margin: 8px 0;
}

.btn {
    display: inline-block;

    margin-top: 18px;

    padding: 9px 27px;

    background: #123bb5;

    color: white;

    text-decoration: none;

    border-radius: 4px;

    font-size: 12px;
}

.btn:hover {
    background: #09298c;
}

</style>

</head>

<body>

<div class="popup">

    <div class="icon"><%=icon%></div>

    <h2><%=title%></h2>

    <p><%=message%></p>

    <a href="index.jsp" class="btn">Try Again</a>

</div>

</body>
</html>
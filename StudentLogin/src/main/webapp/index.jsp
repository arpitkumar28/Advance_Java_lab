<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Student Login Form</title>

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

.login-box {
    width: 340px;
    background: white;
    padding: 25px 20px;
    border-radius: 7px;
    box-shadow: 0 3px 12px #aaa;
}

h2 {
    text-align: center;
    font-size: 18px;
    margin: 5px 0 22px;
    color: #222;
}

label {
    display: block;
    font-size: 12px;
    font-weight: bold;
    margin-bottom: 5px;
}

input[type="text"],
input[type="password"] {
    width: 100%;
    height: 29px;
    padding: 5px 8px;
    margin-bottom: 15px;
    border: 1px solid #999;
    border-radius: 3px;
}

input[type="submit"] {
    width: 100%;
    height: 29px;
    background: #062eae;
    color: white;
    border: none;
    border-radius: 3px;
    font-size: 11px;
    cursor: pointer;
}

input[type="submit"]:hover {
    background: #041f7a;
}
</style>

</head>

<body>

<div class="login-box">

    <h2>Student Login By Arpit Kumar. 24EARIT011</h2>

    <form action="login.jsp" method="post">

        <label>Username:</label>
        <input type="text" name="username">

        <label>Password:</label>
        <input type="password" name="password">

        <input type="submit" value="Login">

    </form>

</div>

</body>
</html>

<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <title>CD Download</title>
        <link rel="stylesheet" href="styles/main.css">
    </head>
    <body>
        <h1>Download Registration</h1>
        <p>To register for our downloads, enter your name and email address below. Then, click on the Submit button.</p>
        <form action="download" method="POST">
            <input type="hidden" name="action" value="registerUser">
            <label class="pad-top">Email : </label>
            <input type="email" name="email" value="${user.email}"><br>
            <label class="pad-top">Username : </label>
            <input type="text" name="userName" value="${user.userName}"><br>
            <label class="pad-top">Password : </label>
            <input type="password" name="password" value="${user.password}"><br>
            <input type="submit" class="btn-submit" value="Register Now!">
        </form>
    </body>
</html>

<%@ page import="database.UserDatabase" %>

<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <title>Forgot Password</title>
</head>
<body>

<%
    String username = request.getParameter("uname");
    String newLoginPassword = request.getParameter("newlpass");

    UserDatabase userDatabase = new UserDatabase();

    boolean isNewPasswordUpdated =
            userDatabase.updateLoginPasswordByUsername(username, newLoginPassword);

    if (isNewPasswordUpdated) {
%>

    <h1>Password Successfully Updated!!!</h1>

    <a href="UserSignInForm.html">Sign In Now</a>

<%
    } else {
%>

    <h1>Invalid Username. Please Try Again.</h1>

    <a href="ForgotPasswordForm.html">Try Again</a>

<%
    }
%>

</body>
</html>
<%@ page import="database.UserDatabase" %>

<%
String username = request.getParameter("uname");
String newLoginPassword = request.getParameter("newlpass");

UserDatabase userDatabase = new UserDatabase();

boolean isPasswordUpdated =
        userDatabase.updateLoginPasswordByUsername(username, newLoginPassword);
%>

<!DOCTYPE html>
<html>
<head>
    <title>Forgot Password</title>
</head>
<body>

<%
if (isPasswordUpdated) {
%>

<h2>Password Updated Successfully.</h2>
<a href="UserSignInForm.html">Login Here</a>

<%
} else {
%>

<h2>Username Not Found.</h2>
<a href="ForgotPasswordForm.html">Try Again</a>

<%
}
%>

</body>
</html>
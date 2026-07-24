<%@ page import="database.UserDatabase" %>
<%@ page import="Entity.Credentials" %>
<%@ page import="Entity.User" %>

<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <title>User Sign Up</title>
</head>
<body>

<%
    String firstName = request.getParameter("fname");
    String lastName = request.getParameter("lname");
    String username = request.getParameter("uname");
    String loginPassword = request.getParameter("lpass");

    Credentials credentials = new Credentials();
    credentials.setUsername(username);
    credentials.setLoginPassword(loginPassword);

    User user = new User();
    user.setFirstName(firstName);
    user.setLastName(lastName);
    user.setCredentials(credentials);

    UserDatabase userDatabase = new UserDatabase();

    boolean isUserSaved = userDatabase.save(user);

    if (isUserSaved) {
%>

<h1>Congratulations!!! Sign Up Successful.</h1>

<p><a href="UserSignInForm.html">Click Here to Sign In</a></p>

<%
    } else {
%>

<h1>Apologies!!! Please Try Again Later.</h1>

<p><a href="UserSignUpForm.html">Back to Sign Up</a></p>

<%
    }
%>

</body>
</html>
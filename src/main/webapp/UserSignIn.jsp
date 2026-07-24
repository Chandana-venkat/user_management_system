<%@ page import="database.UserDatabase" %>
<%@ page import="Entity.User" %>

<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <title>User Sign In</title>
</head>
<body>

<%
    String username = request.getParameter("uname");
    String loginPassword = request.getParameter("lpass");

    UserDatabase userDatabase = new UserDatabase();

    User user = userDatabase.findByUsernameAndLoginPassword(username, loginPassword);

    if (user != null) {
%>

<h1>Welcome <%= user.getFirstName() %> <%= user.getLastName() %></h1>

<%
    } else {
%>

<h1>Invalid Username or Password</h1>

<a href="UserSignInForm.html">Try Again</a>

<%
    }
%>

</body>
</html>
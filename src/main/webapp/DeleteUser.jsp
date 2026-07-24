<%@ page import="database.UserDatabase" %>

<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <title>Delete User</title>
</head>

<body>

<%

String userid = request.getParameter("userid");

if(userid != null && !userid.isEmpty()) {

    int userId = Integer.parseInt(userid);

    UserDatabase userDatabase = new UserDatabase();

    boolean isUserDeleted = userDatabase.deleteByUserId(userId);

    if(isUserDeleted) {

%>

<h1>User successfully removed!!!</h1>

<a href="deleteUserForm.html">
    Delete Another User
</a>

<%

    } else {

%>

<h1>Invalid User ID. Please try again later</h1>

<a href="deleteUserForm.html">
    Try Again
</a>

<%

    }

} else {

%>

<h1>User ID cannot be empty</h1>

<a href="deleteUserForm.html">
    Try Again
</a>

<%

}

%>

</body>
</html>
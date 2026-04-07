<%@ page language="java" contentType="text/html; charset=UTF-8" %>
<!doctype html>
<html lang="en">
  <head>
    <meta charset="UTF-8" />
    <meta name="viewport" content="width=device-width, initial-scale=1.0" />
    <title>User Registration</title>
  </head>
  <body>
    <h2>User Registration</h2>
    <form action="register-save.jsp" method="post">
      <label>Username:</label>
      <input type="text" name="username" required />
      <br /><br />
      <label>Password:</label>
      <input type="password" name="password" required />
      <br /><br />
      <input type="submit" value="Register" />
    </form>
    <p><a href="index.jsp">Back to Login</a></p>
  </body>
</html>

<%@ page language="java" contentType="text/html; charset=UTF-8" %>
<!doctype html>
<html lang="en">
  <head>
    <meta charset="UTF-8" />
    <meta name="viewport" content="width=device-width, initial-scale=1.0" />
    <title>Login JDBC</title>
  </head>
  <body>
    <h2>User Login</h2>
    <form action="login.jsp" method="post">
      <label>Username:</label>
      <input type="text" name="username" required />
      <br /><br />
      <label>Password:</label>
      <input type="password" name="password" required />
      <br /><br />
      <input type="submit" value="Login" />
    </form>
    <p>New user? <a href="register.jsp">Register here</a></p>
  </body>
</html>

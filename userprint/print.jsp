<%@ page language="java" contentType="text/html; charset=UTF-8" %>
<!doctype html>
<html lang="en">
  <head>
    <meta charset="UTF-8" />
    <meta name="viewport" content="width=device-width, initial-scale=1.0" />
    <title>Printed Username</title>
  </head>
  <body>
    <h2>Result</h2>
    <%
      String username = request.getParameter("username");
      if (username == null || username.trim().isEmpty()) {
        out.print("No username provided");
      } else {
        out.print("User name: " + username);
      }
    %>
    <p><a href="index.html">Go Back</a></p>
  </body>
</html>

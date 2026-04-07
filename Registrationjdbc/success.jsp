<!-- <%@ page language="java" contentType="text/html; charset=UTF-8" %> -->
<!doctype html>
<html lang="en">
  <head>
    <meta charset="UTF-8" />
    <meta name="viewport" content="width=device-width, initial-scale=1.0" />
    <title>Registration Success</title>
  </head>
  <body>
    <h2>Registration Successful</h2>
    <p>Welcome, <%= request.getParameter("user") %></p>
    <p><a href="index.jsp">Back</a></p>
  </body>
</html>

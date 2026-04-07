<!-- <%@ page language="java" contentType="text/html; charset=UTF-8" %> -->
<!doctype html>
<html lang="en">
  <head>
    <meta charset="UTF-8" />
    <meta name="viewport" content="width=device-width, initial-scale=1.0" />
    <title>Registration Failed</title>
  </head>
  <body>
    <h2>Registration Failed</h2>
    <%
      String msg = request.getParameter("msg");
      if (msg != null && !msg.trim().isEmpty()) {
        out.print("<p>" + msg + "</p>");
      } else {
        out.print("<p>Could not register user</p>");
      }
    %>
    <p><a href="index.jsp">Try Again</a></p>
  </body>
</html>

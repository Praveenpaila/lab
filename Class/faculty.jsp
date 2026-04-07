<%@ page language="java" contentType="text/html;charset=UTF-8" %>
<html>
<head>
    <title>Book Details</title>
</head>
<body>

<h2>Book Details</h2>

<%
    String bookId = request.getParameter("t1");
    String title = request.getParameter("t2");
    String author = request.getParameter("t3");
    String price = request.getParameter("t4");
%>

<p><b>Book ID:</b> <%= bookId %></p>
<p><b>Title:</b> <%= title %></p>
<p><b>Author:</b> <%= author %></p>
<p><b>Price:</b> <%= price %></p>

</body>
</html>
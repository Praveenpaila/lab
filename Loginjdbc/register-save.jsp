<%@ page language="java" contentType="text/html; charset=UTF-8" import="java.sql.*" %>
<%
    request.setCharacterEncoding("UTF-8");
    String username = request.getParameter("username");
    String password = request.getParameter("password");

    boolean ok = false;
    String errorMsg = null;

    if (username != null) username = username.trim();
    if (password != null) password = password.trim();

    if (username != null && password != null && !username.isEmpty() && !password.isEmpty()) {
        Connection con = null;
        PreparedStatement ps = null;

        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            con = DriverManager.getConnection(
                "jdbc:mysql://localhost:3306/Validation",
                "root",
                "Jaanu@2175"
            );

            ps = con.prepareStatement(
                "insert into registration (username, password) values (?, ?)"
            );
            ps.setString(1, username);
            ps.setString(2, password);

            int rows = ps.executeUpdate();
            ok = rows > 0;
        } catch (Exception e) {
            e.printStackTrace();
            ok = false;
            errorMsg = e.getClass().getSimpleName() + ": " + e.getMessage();
        } finally {
            try { if (ps != null) ps.close(); } catch (Exception e) {}
            try { if (con != null) con.close(); } catch (Exception e) {}
        }
    } else {
        errorMsg = "Username or password is empty";
    }

    if (ok) {
        response.sendRedirect("register-success.jsp?user=" + java.net.URLEncoder.encode(username, "UTF-8"));
    } else {
        if (errorMsg == null) {
            errorMsg = "Registration failed";
        }
        response.sendRedirect("register-error.jsp?msg=" + java.net.URLEncoder.encode(errorMsg, "UTF-8"));
    }
%>

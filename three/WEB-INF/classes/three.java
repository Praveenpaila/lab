import java.io.*;
import javax.servlet.*;
import javax.servlet.http.*;
import java.sql.*;

public class three extends HttpServlet {

    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        response.setContentType("text/html");
        PrintWriter out = response.getWriter();

        String username = request.getParameter("username");
        String password = request.getParameter("password");
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");

            Connection con = DriverManager.getConnection(
                "jdbc:mysql://localhost:3306/Validation",
                "root",
                "Jaanu@2175"
            );

            // 🔹 Step 1: Check if username already exists
            PreparedStatement checkPs = con.prepareStatement(
                "SELECT * FROM registration WHERE username = ?"
            );
            checkPs.setString(1, username);

            ResultSet rs = checkPs.executeQuery();

            if (rs.next()) {
              response.sendRedirect("error.jsp");
              out.println("<h3 style='color:red;'>Username already exists!</h3>");
              return;
            } else {
                
                PreparedStatement ps = con.prepareStatement(
                    "INSERT INTO registration(username, password) VALUES (?, ?)"
                );

                ps.setString(1, username);
                ps.setString(2, password);

                ps.executeUpdate();

                response.sendRedirect("success.jsp");
            }

        } catch (Exception e) {
            e.printStackTrace();
            out.println("Error: " + e.getMessage());
        }
    }
}
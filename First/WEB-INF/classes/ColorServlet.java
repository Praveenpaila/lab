import java.io.*;
import javax.servlet.*;
import javax.servlet.http.*;

public class ColorServlet extends HttpServlet {
  public void doPost(HttpServletRequest request, HttpServletResponse response)
      throws ServletException, IOException {
    response.setContentType("text/html");
    PrintWriter out = response.getWriter();
    String color = request.getParameter("color");
    out.println("<html><body>");
    out.println("<h2>the selected color is " + color + "</h2>");
    out.println("</body></html>");

  }
}
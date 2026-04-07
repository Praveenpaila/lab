import java.io.*;
import javax.servlet.*;
import javax.servlet.http.*;
public class second extends HttpServlet {
public void doGet(HttpServletRequest request, HttpServletResponse response)
      throws ServletException, IOException {
  response.setContentType("text/html");
  PrintWriter out = response.getWriter();
  String fn = request.getParameter("fn");
  String ls = request.getParameter("ls");
  out.println("<html><body>");
  out.println("first name is " + fn);
  out.println("second name " + ls);
  out.println("</body></html>");
  
}
  
}

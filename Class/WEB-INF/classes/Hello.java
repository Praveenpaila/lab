import java.io.*;
import jakarta.servlet.*;
public class Hello extends GenericServlet 
{
    public void service(ServletRequest req, ServletResponse res)
            throws ServletException, IOException 
    {
        res.setContentType("text/html");
        PrintWriter pw = res.getWriter();
        pw.println("<html>");
        pw.println("<body>");
        pw.print("<h1>Hello</h1>");
        pw.print("<p>I am sudeepthi</p>");
        pw.println("</body>");
        pw.println("</html>");
        pw.close();
    }
}
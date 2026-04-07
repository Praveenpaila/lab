import java.io.*;
import javax.servlet.*;
import javax.servlet.http.*;

public class CalcServlet extends HttpServlet {

    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        response.setContentType("text/html");
        PrintWriter out = response.getWriter();

        // Display form
        out.println("<html><body>");
        out.println("<h2>Simple Calculator</h2>");
        out.println("<form method='post'>");

        out.println("Number 1: <input type='text' name='num1'><br><br>");
        out.println("Number 2: <input type='text' name='num2'><br><br>");

        out.println("<select name='operation'>");
        out.println("<option value='add'>Addition</option>");
        out.println("<option value='sub'>Subtraction</option>");
        out.println("<option value='mul'>Multiplication</option>");
        out.println("<option value='div'>Division</option>");
        out.println("</select><br><br>");

        out.println("<input type='submit' value='Calculate'>");
        out.println("</form>");
        out.println("</body></html>");
    }

    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        response.setContentType("text/html");
        PrintWriter out = response.getWriter();

        String n1 = request.getParameter("num1");
        String n2 = request.getParameter("num2");
        String op = request.getParameter("operation");

        double result = 0;
        String message = "";

        try {
            double num1 = Double.parseDouble(n1);
            double num2 = Double.parseDouble(n2);

            switch(op) {
                case "add": result = num1 + num2; break;
                case "sub": result = num1 - num2; break;
                case "mul": result = num1 * num2; break;
                case "div":
                    if (num2 == 0) {
                        message = "Cannot divide by zero";
                    } else {
                        result = num1 / num2;
                    }
                    break;
            }

        } catch (Exception e) {
            message = "Invalid input!";
        }

        // Output result
        out.println("<html><body>");
        out.println("<h2>Result</h2>");

        if (!message.isEmpty()) {
            out.println("<p>" + message + "</p>");
        } else {
            out.println("<p>Result: " + result + "</p>");
        }

        // Back link
        out.println("<a href='CalcServlet'>Go Back</a>");

        out.println("</body></html>");
    }
}
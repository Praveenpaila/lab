import java.io.*;
import javax.servlet.*;
import javax.servlet.http.*;
import java.util.*;

public class ListServlet extends HttpServlet {

    List<String> tasks = new ArrayList<>();

    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        response.setContentType("text/html");
        PrintWriter out = response.getWriter();

        out.println("<html><body>");
        out.println("<h2>Task Manager</h2>");

        // Form to add task
        out.println("<form method='post'>");
        out.println("<input type='text' name='task' placeholder='Enter task'>");
        out.println("<input type='submit' name='action' value='Add'>");
        out.println("</form>");

        // Display tasks
        out.println("<form method='post'>");
        for (int i = 0; i < tasks.size(); i++) {
            out.println("<input type='checkbox' name='complete' value='" + i + "'>");
            out.println(tasks.get(i));
            out.println("<button name='delete' value='" + i + "'>Delete</button><br>");
        }
        out.println("</form>");

        out.println("</body></html>");
    }

    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String action = request.getParameter("action");

        // Add task
        if ("Add".equals(action)) {
            String task = request.getParameter("task");
            if (task != null && !task.isEmpty()) {
                tasks.add(task);
            }
        }

        // Delete task
        String deleteIndex = request.getParameter("delete");
        if (deleteIndex != null) {
            int index = Integer.parseInt(deleteIndex);
            tasks.remove(index);
        }

        response.sendRedirect("TaskServlet");
    }
}
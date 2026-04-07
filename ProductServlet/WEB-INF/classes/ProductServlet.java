import java.io.*;
import javax.servlet.*;
import javax.servlet.http.*;
import java.util.*;

public class ProductServlet extends HttpServlet {

    List<String[]> products;

    public void init() {
        products = new ArrayList<>();
        products.add(new String[]{"Laptop", "60000"});
        products.add(new String[]{"Mobile", "20000"});
        products.add(new String[]{"Tablet", "15000"});
        products.add(new String[]{"Headphones", "2000"});
    }

    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        response.setContentType("text/html");
        PrintWriter out = response.getWriter();

        String search = request.getParameter("search");

        out.println("<html><body>");

        // Search Form
        out.println("<form method='get'>");
        out.println("Search Product: <input type='text' name='search'>");
        out.println("<input type='submit' value='Search'>");
        out.println("</form><br>");

        // Product List
        out.println("<h3>Product List</h3>");

        for (String[] product : products) {
            String name = product[0];
            String price = product[1];

            // Filter logic
            if (search == null || name.toLowerCase().contains(search.toLowerCase())) {
                out.println("Name: " + name + " | Price: " + price + "<br>");
            }
        }

        out.println("</body></html>");
    }
}
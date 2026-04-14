package src;

import tool.Page;
import java.io.IOException;
import java.io.PrintWriter;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.*;
import jakarta.servlet.annotation.WebServlet;

@WebServlet(urlPatterns = { "/java/include" })
public class Include extends HttpServlet {
    public void doGet(
            HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        response.setContentType("text/html; charset=UTF-8");
        PrintWriter out = response.getWriter();

        Page.header(out);
        request.getRequestDispatcher("/jsp/include1.jsp").include(request, response);
        request.getRequestDispatcher("/jsp/include2.jsp").include(request, response);
        Page.footer(out);
    }
}

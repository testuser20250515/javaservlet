package src;

import java.io.IOException;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.*;
import jakarta.servlet.annotation.WebServlet;

@WebServlet(urlPatterns = { "/java/redirect" })
public class Redirect extends HttpServlet {
    public void doGet(
            HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        response.sendRedirect("https://tomcat.apache.org");
    }
}

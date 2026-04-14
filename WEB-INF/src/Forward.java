package src;

import java.io.IOException;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.*;
import jakarta.servlet.annotation.WebServlet;

@WebServlet(urlPatterns = { "/java/forward" })
public class Forward extends HttpServlet {
    public void doGet(
            HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        request.getRequestDispatcher("/jsp/forward.jsp").forward(request, response);
    }

}

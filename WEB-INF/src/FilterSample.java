package src;

import java.io.IOException;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.*;
import jakarta.servlet.annotation.WebServlet;

@WebServlet(urlPatterns = { "/java/filter" })
public class FilterSample extends HttpServlet {
    public void doGet(
            HttpServletRequest request, HttpServletResponse response) throws IOException, ServletException {
        System.out.println("サーブレットの処理");
    }
}

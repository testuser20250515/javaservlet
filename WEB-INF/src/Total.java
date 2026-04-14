package src;

import tool.Page;
import java.io.IOException;
import java.io.PrintWriter;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.annotation.WebServlet;

@WebServlet(urlPatterns = { "/src/total" })
public class Total extends HttpServlet {
    public void doPost(
            HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        response.setContentType("text/html; charset=UTF-8");
        PrintWriter out = response.getWriter();

        try {
            request.setCharacterEncoding("UTF-8");
            int price = Integer.parseInt(request.getParameter("price"));
            int count = Integer.parseInt(request.getParameter("count"));

            Page.header(out);
            out.print(price + "円×");
            out.print(price + "個=");
            out.println(price * count + "円");
            Page.footer(out);
        } catch (NumberFormatException e) {
            out.println("数値を入力してください。");
        }
    }
}

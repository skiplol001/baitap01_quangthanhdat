package baitap;

import java.io.*;
import javax.servlet.*;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;

@WebServlet("/sum")
public class SumServlet extends HttpServlet {
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        response.setContentType("text/html;charset=UTF-8");
        PrintWriter out = response.getWriter();
        try {
            int a = Integer.parseInt(request.getParameter("a"));
            int b = Integer.parseInt(request.getParameter("b"));
            int sum = a + b;
            out.println("<h1>Tong cua " + a + " va " + b + " la: " + sum + "</h1>");
        } catch (NumberFormatException e) {
            out.println("<h1>Loi: Vui long nhap so hop le.</h1>");
        }
    }
}
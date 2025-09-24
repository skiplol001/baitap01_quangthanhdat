package baitap;

import java.io.*;
import javax.servlet.*;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;

@WebServlet("/users")
public class UsersServlet extends HttpServlet {
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        response.setContentType("text/html;charset=UTF-8");
        PrintWriter out = response.getWriter();

        String[][] users = {
            {"1", "An", "an@gmail.com"},
            {"2", "Binh", "binh@gmail.com"}
        };

        out.println("<h1>Danh sach nguoi dung</h1>");
        out.println("<table border='1'>");
        out.println("<tr><th>ID</th><th>Ten</th><th>Email</th></tr>");
        for (String[] user : users) {
            out.println("<tr>");
            out.println("<td>" + user[0] + "</td>");
            out.println("<td>" + user[1] + "</td>");
            out.println("<td>" + user[2] + "</td>");
            out.println("</tr>");
        }
        out.println("</table>");
    }
}
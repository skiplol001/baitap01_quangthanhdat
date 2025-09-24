package baitap;

import java.io.*;
import javax.servlet.*;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;

@WebServlet("/home")
public class HomeServlet extends HttpServlet {
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        response.setContentType("text/html;charset=UTF-8");
        PrintWriter out = response.getWriter();
        HttpSession session = request.getSession(false);
        
        if (session != null && session.getAttribute("username") != null) {
            String username = (String) session.getAttribute("username");
            out.println("<h1>Xin chao, " + username + "</h1>");
        } else {
            String contextPath = request.getContextPath();
            out.println("<h1>Ban chua dang nhap. <a href='" + contextPath + "/index.html'>Vui long dang nhap</a></h1>");
        }
    }
}
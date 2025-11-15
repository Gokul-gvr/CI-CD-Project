package com.example.web;

import java.io.*;
import javax.servlet.*;
import javax.servlet.http.*;
import javax.servlet.annotation.*;

@WebServlet("/hello")
public class HelloServlet extends HttpServlet {
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        response.setContentType("text/html");
        PrintWriter out = response.getWriter();
        out.println("<html><body>");
        out.println("<h1>Hello from CI/CD Pipeline!</h1>");
        out.println("<p>Servlet executed successfully</p>");
        out.println("<p>Server: " + getServletContext().getServerInfo() + "</p>");
        out.println("<p>Timestamp: " + new java.util.Date() + "</p>");
        out.println("</body></html>");
    }
}

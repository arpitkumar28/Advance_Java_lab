package com.experiment8;

import java.io.IOException;
import java.io.PrintWriter;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/UserServlet")
public class UserServlet extends HttpServlet {

    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String name = request.getParameter("name");
        String age = request.getParameter("age");

        response.setContentType("text/html");

        PrintWriter out = response.getWriter();

        out.println("<html>");
        out.println("<head>");
        out.println("<title>User Details</title>");
        out.println("<style>");
        out.println("body{font-family:Arial;background:#dff3ff;display:flex;justify-content:center;align-items:center;height:100vh;margin:0}");
        out.println(".card{background:white;padding:35px;width:350px;text-align:center;border-radius:10px;box-shadow:0 4px 15px rgba(0,0,0,.2)}");
        out.println("h2{color:#333}");
        out.println("p{font-size:18px;color:#555}");
        out.println("</style>");
        out.println("</head>");
        out.println("<body>");
        out.println("<div class='card'>");
        out.println("<h2>User Details Submitted</h2>");
        out.println("<p>Hello, " + name + "</p>");
        out.println("<p>You are " + age + " years old.</p>");
        out.println("</div>");
        out.println("</body>");
        out.println("</html>");
    }
}
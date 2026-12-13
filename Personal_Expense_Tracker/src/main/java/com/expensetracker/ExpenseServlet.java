package com.expensetracker;

import java.io.IOException;
import java.io.PrintWriter;

import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/expense")
public class ExpenseServlet extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest request,
                          HttpServletResponse response)
            throws IOException {

        String name = request.getParameter("name");
        double amount = Double.parseDouble(
                request.getParameter("amount"));

        response.setContentType("text/html;charset=UTF-8");

        PrintWriter out = response.getWriter();

        out.println("<html><body>");
        out.println("<h2>Expense Added Successfully!</h2>");
        out.println("<p>Expense: " + name + "</p>");
        out.println("<p>Amount: Rs. " + amount + "</p>");
        out.println("<a href='index.html'>Add Another Expense</a>");
        out.println("</body></html>");
    }
}
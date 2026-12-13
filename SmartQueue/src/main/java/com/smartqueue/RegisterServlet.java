package com.smartqueue;

import java.io.*;
import java.sql.*;
import jakarta.servlet.*;
import jakarta.servlet.annotation.*;
import jakarta.servlet.http.*;

@WebServlet("/RegisterServlet")
public class RegisterServlet extends HttpServlet {

    protected void doPost(HttpServletRequest r,
                           HttpServletResponse s)
            throws ServletException, IOException {

        String user = r.getParameter("username");
        String pass = r.getParameter("password");
        String confirm = r.getParameter("confirm");

        if(!pass.equals(confirm)) {

            r.setAttribute(
                "error",
                "Passwords do not match"
            );

            r.getRequestDispatcher("register.jsp")
             .forward(r,s);

            return;
        }

        try(Connection c = DB.get()) {

            PreparedStatement p = c.prepareStatement(
                "SELECT id FROM users WHERE username=?"
            );

            p.setString(1,user);

            ResultSet x = p.executeQuery();

            if(x.next()) {

                r.setAttribute(
                    "error",
                    "Roll number already registered"
                );

                r.getRequestDispatcher("register.jsp")
                 .forward(r,s);

                return;
            }

            p = c.prepareStatement(
                "INSERT INTO users(username,password,role) " +
                "VALUES(?,?,?)"
            );

            p.setString(1,user);
            p.setString(2,pass);
            p.setString(3,"STUDENT");

            p.executeUpdate();

            r.setAttribute(
                "success",
                "Registration successful. Please login."
            );

            r.getRequestDispatcher("login.jsp")
             .forward(r,s);

        } catch(Exception e) {

            throw new ServletException(
                "Registration failed",e
            );
        }
    }
}
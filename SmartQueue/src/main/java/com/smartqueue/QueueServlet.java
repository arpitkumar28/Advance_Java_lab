package com.smartqueue;

import java.io.*;
import java.sql.*;
import jakarta.servlet.*;
import jakarta.servlet.annotation.*;
import jakarta.servlet.http.*;

@WebServlet("/QueueServlet")
public class QueueServlet extends HttpServlet {

    protected void doPost(HttpServletRequest r,
                           HttpServletResponse s)
            throws ServletException, IOException {

        try(Connection c = DB.get()) {

            String roll =
                (String)r.getSession()
                .getAttribute("user");

            String name =
                r.getParameter("name");

            String dept =
                r.getParameter("department");

            // Check active token
            PreparedStatement p =
                c.prepareStatement(
                    "SELECT token FROM queue " +
                    "WHERE roll=? AND " +
                    "status IN('WAITING','CALLED')"
                );

            p.setString(1,roll);

            ResultSet x = p.executeQuery();

            if(x.next()) {

                r.setAttribute(
                    "error",
                    "Active Token: Q-"+x.getInt(1)
                );

                r.getRequestDispatcher(
                    "index.jsp"
                ).forward(r,s);

                return;
            }

            // Generate token
            x = c.createStatement()
                .executeQuery(
                    "SELECT COALESCE(MAX(token),0)+1 " +
                    "FROM queue"
                );

            x.next();

            int token = x.getInt(1);

            // Insert queue
            p = c.prepareStatement(
                "INSERT INTO queue" +
                "(name,roll,department,token) " +
                "VALUES(?,?,?,?)"
            );

            p.setString(1,name);
            p.setString(2,roll);
            p.setString(3,dept);
            p.setInt(4,token);

            p.executeUpdate();

            // Position
            p = c.prepareStatement(
                "SELECT COUNT(*) FROM queue " +
                "WHERE status='WAITING' " +
                "AND token<=?"
            );

            p.setInt(1,token);

            x = p.executeQuery();
            x.next();

            r.setAttribute("name",name);
            r.setAttribute("token",token);
            r.setAttribute(
                "position",
                x.getInt(1)
            );

            r.getRequestDispatcher(
                "token.jsp"
            ).forward(r,s);

        } catch(Exception e) {

            throw new ServletException(
                "Token generation failed",e
            );
        }
    }
}
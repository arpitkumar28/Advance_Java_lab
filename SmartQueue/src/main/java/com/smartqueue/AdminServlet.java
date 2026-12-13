package com.smartqueue;

import java.io.*;
import java.sql.*;
import java.util.*;
import jakarta.servlet.*;
import jakarta.servlet.annotation.*;
import jakarta.servlet.http.*;

@WebServlet("/AdminServlet")
public class AdminServlet extends HttpServlet {

    protected void doGet(HttpServletRequest r,
                         HttpServletResponse s)
            throws ServletException, IOException {

        try(Connection c = DB.get()) {

            List<Map<String,Object>> q =
                new ArrayList<>();

            ResultSet x =
                c.createStatement().executeQuery(
                    "SELECT token,name,roll," +
                    "department,status " +
                    "FROM queue ORDER BY token"
                );

            while(x.next()) {

                Map<String,Object> m =
                    new HashMap<>();

                m.put("token",x.getInt(1));
                m.put("name",x.getString(2));
                m.put("roll",x.getString(3));
                m.put("department",x.getString(4));
                m.put("status",x.getString(5));

                q.add(m);
            }

            r.setAttribute("queue",q);

            x = c.createStatement()
                .executeQuery(
                    "SELECT COALESCE(MAX(token),0) " +
                    "FROM queue WHERE status='CALLED'"
                );

            x.next();

            r.setAttribute(
                "current",
                x.getInt(1)
            );

            r.getRequestDispatcher(
                "admin.jsp"
            ).forward(r,s);

        } catch(Exception e) {

            throw new ServletException(e);
        }
    }

    protected void doPost(HttpServletRequest r,
                          HttpServletResponse s)
            throws ServletException, IOException {

        try(Connection c = DB.get()) {

            String action =
                r.getParameter("action");

            if("next".equals(action)) {

                ResultSet x =
                    c.createStatement()
                    .executeQuery(
                        "SELECT id FROM queue " +
                        "WHERE status='CALLED' " +
                        "LIMIT 1"
                    );

                if(!x.next()) {

                    c.createStatement()
                     .executeUpdate(
                        "UPDATE queue SET " +
                        "status='CALLED', " +
                        "called_at=NOW() " +
                        "WHERE id=(" +
                        "SELECT id FROM(" +
                        "SELECT id FROM queue " +
                        "WHERE status='WAITING' " +
                        "ORDER BY token LIMIT 1)x)"
                     );
                }

            } else if("serve".equals(action)) {

                c.createStatement()
                 .executeUpdate(
                    "UPDATE queue SET " +
                    "status='SERVED', " +
                    "served_at=NOW() " +
                    "WHERE status='CALLED' " +
                    "ORDER BY token LIMIT 1"
                 );
            }

            s.sendRedirect("AdminServlet");

        } catch(Exception e) {

            throw new ServletException(e);
        }
    }
}
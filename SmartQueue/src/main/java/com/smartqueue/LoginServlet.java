package com.smartqueue;

import java.io.*;
import java.sql.*;
import jakarta.servlet.*;
import jakarta.servlet.annotation.*;
import jakarta.servlet.http.*;

@WebServlet("/LoginServlet")
public class LoginServlet extends HttpServlet {

    protected void doPost(HttpServletRequest r,
                           HttpServletResponse s)
            throws ServletException, IOException {

        String user=r.getParameter("username");
        String pass=r.getParameter("password");
        String role=r.getParameter("role");

        try(Connection c=DB.get()){

            PreparedStatement p=c.prepareStatement(
                "SELECT role FROM users "+
                "WHERE username=? AND password=? AND role=?"
            );

            p.setString(1,user);
            p.setString(2,pass);
            p.setString(3,role);

            ResultSet x=p.executeQuery();

            if(x.next()){

                HttpSession h=r.getSession();

                h.setAttribute("user",user);
                h.setAttribute("role",role);
                h.setMaxInactiveInterval(1800);

                if("ADMIN".equals(role))
                    s.sendRedirect("AdminServlet");
                else
                    s.sendRedirect("index.jsp");

            }else{

                r.setAttribute(
                    "error",
                    "Invalid "+role.toLowerCase()+
                    " username or password"
                );

                r.getRequestDispatcher(
                    "login.jsp"
                ).forward(r,s);
            }

        }catch(Exception e){

            throw new ServletException(
                "Login failed",e
            );
        }
    }
}
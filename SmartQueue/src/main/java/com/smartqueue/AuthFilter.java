package com.smartqueue;

import java.io.*;
import jakarta.servlet.*;
import jakarta.servlet.annotation.*;
import jakarta.servlet.http.*;

@WebFilter("/*")
public class AuthFilter implements Filter {

    public void doFilter(ServletRequest a,
                          ServletResponse b,
                          FilterChain c)
            throws IOException, ServletException {

        HttpServletRequest r =
            (HttpServletRequest)a;

        HttpServletResponse s =
            (HttpServletResponse)b;

        String p = r.getRequestURI()
                    .substring(
                        r.getContextPath().length()
                    );

        // Public resources
        if(p.equals("/login.jsp") ||
           p.equals("/register.jsp") ||
           p.equals("/LoginServlet") ||
           p.equals("/RegisterServlet") ||
           p.equals("/LogoutServlet") ||
           p.equals("/style.css")) {

            c.doFilter(a,b);
            return;
        }

        // Check login
        HttpSession h = r.getSession(false);

        if(h == null ||
           h.getAttribute("user") == null) {

            s.sendRedirect(
                r.getContextPath()+"/login.jsp"
            );

            return;
        }

        String role =
            (String)h.getAttribute("role");

        // Student pages
        if(p.equals("/index.jsp") ||
           p.equals("/QueueServlet") ||
           p.equals("/token.jsp")) {

            if(!"STUDENT".equals(role)) {

                s.sendRedirect(
                    r.getContextPath()+
                    "/AdminServlet"
                );

                return;
            }
        }

        // Admin pages
        if(p.equals("/AdminServlet") ||
           p.equals("/admin.jsp")) {

            if(!"ADMIN".equals(role)) {

                s.sendRedirect(
                    r.getContextPath()+
                    "/index.jsp"
                );

                return;
            }
        }

        c.doFilter(a,b);
    }
}
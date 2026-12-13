package com.smartqueue;

import java.io.*;
import jakarta.servlet.annotation.*;
import jakarta.servlet.http.*;

@WebServlet("/LogoutServlet")
public class LogoutServlet extends HttpServlet {

    protected void doGet(HttpServletRequest r,
                         HttpServletResponse s)
            throws IOException {

        HttpSession h = r.getSession(false);

        if(h != null)
            h.invalidate();

        s.sendRedirect("login.jsp");
    }
}
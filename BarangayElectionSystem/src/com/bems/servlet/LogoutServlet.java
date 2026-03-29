package com.bems.servlet;

import com.bems.dao.AuditLogDAO;
import com.bems.model.User;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
import java.io.IOException;

public class LogoutServlet extends HttpServlet {

    private final AuditLogDAO auditLogDAO = new AuditLogDAO();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        HttpSession session = request.getSession(false);
        if (session != null) {
            User user = (User) session.getAttribute("adminUser");
            if (user != null) {
                auditLogDAO.log(user.getUsername(), user.getRole(), "LOGOUT", user.getRole() + " logged out: " + user.getUsername());
            }
            session.invalidate();
        }
        request.getRequestDispatcher("/WEB-INF/views/admin/logout.jsp").forward(request, response);
    }
}

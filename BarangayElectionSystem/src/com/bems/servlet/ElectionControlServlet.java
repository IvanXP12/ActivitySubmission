package com.bems.servlet;

import com.bems.dao.AuditLogDAO;
import com.bems.dao.ElectionDAO;
import com.bems.model.User;

import javax.servlet.ServletException;
import javax.servlet.http.*;
import java.io.IOException;

public class ElectionControlServlet extends HttpServlet {

    private final ElectionDAO electionDAO = new ElectionDAO();
    private final AuditLogDAO auditLogDAO = new AuditLogDAO();

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        if (!isAuthorized(request)) {
            response.sendRedirect(request.getContextPath() + "/login");
            return;
        }

        String action = request.getParameter("action");
        User adminUser = getAdminUser(request);

        if ("open".equals(action)) {
            boolean result = electionDAO.openElection();
            if (result && adminUser != null) {
                auditLogDAO.log(adminUser.getUsername(), adminUser.getRole(), "OPEN_ELECTION",
                        "Election opened by " + adminUser.getUsername());
            }
            response.sendRedirect(request.getContextPath() + "/dashboard?msg=electionOpened");
        } else if ("close".equals(action)) {
            boolean result = electionDAO.closeElection();
            if (result && adminUser != null) {
                auditLogDAO.log(adminUser.getUsername(), adminUser.getRole(), "CLOSE_ELECTION",
                        "Election closed by " + adminUser.getUsername());
            }
            response.sendRedirect(request.getContextPath() + "/dashboard?msg=electionClosed");
        } else {
            response.sendRedirect(request.getContextPath() + "/dashboard");
        }
    }

    private boolean isAuthorized(HttpServletRequest request) {
        HttpSession session = request.getSession(false);
        return session != null && session.getAttribute("adminUser") != null;
    }

    private User getAdminUser(HttpServletRequest request) {
        HttpSession session = request.getSession(false);
        if (session != null) return (User) session.getAttribute("adminUser");
        return null;
    }
}

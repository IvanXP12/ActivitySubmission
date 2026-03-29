package com.bems.servlet;

import com.bems.dao.AuditLogDAO;
import com.bems.model.Voter;

import javax.servlet.ServletException;
import javax.servlet.http.*;
import java.io.IOException;

public class VoterLogoutServlet extends HttpServlet {

    private final AuditLogDAO auditLogDAO = new AuditLogDAO();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        HttpSession session = request.getSession(false);
        if (session != null) {
            Voter voter = (Voter) session.getAttribute("voter");
            if (voter != null) {
                auditLogDAO.log(voter.getUsername(), "VOTER", "VOTER_LOGOUT",
                        "Voter logged out: " + voter.getFullName());
            }
            session.invalidate();
        }
        request.getRequestDispatcher("/WEB-INF/views/voter/voter_logout.jsp").forward(request, response);
    }
}

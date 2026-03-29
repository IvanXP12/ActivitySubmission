package com.bems.servlet;

import com.bems.dao.AuditLogDAO;
import com.bems.dao.VoterDAO;
import com.bems.model.Voter;

import javax.servlet.ServletException;
import javax.servlet.http.*;
import java.io.IOException;

public class VoterLoginServlet extends HttpServlet {

    private final VoterDAO voterDAO = new VoterDAO();
    private final AuditLogDAO auditLogDAO = new AuditLogDAO();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        HttpSession session = request.getSession(false);
        if (session != null && session.getAttribute("voter") != null) {
            response.sendRedirect(request.getContextPath() + "/ballot");
            return;
        }
        request.getRequestDispatcher("/voter_login.jsp").forward(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        String username = request.getParameter("username");
        String password = request.getParameter("password");

        if (username == null || password == null || username.trim().isEmpty()) {
            request.setAttribute("error", "Username and password are required.");
            request.getRequestDispatcher("/voter_login.jsp").forward(request, response);
            return;
        }

        Voter voter = voterDAO.authenticate(username.trim(), password);
        if (voter != null) {
            HttpSession session = request.getSession(true);
            session.setAttribute("voter", voter);
            auditLogDAO.log(voter.getUsername(), "VOTER", "VOTER_LOGIN",
                    "Voter logged in: " + voter.getFullName() + " (ID: " + voter.getVoterId() + ")");
            response.sendRedirect(request.getContextPath() + "/ballot");
        } else {
            // Check if user exists but not approved
            request.setAttribute("error", "Invalid credentials or your account is not yet approved. Please contact the barangay office.");
            request.getRequestDispatcher("/voter_login.jsp").forward(request, response);
        }
    }
}

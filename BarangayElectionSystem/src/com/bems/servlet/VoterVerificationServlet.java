package com.bems.servlet;

import com.bems.dao.AuditLogDAO;
import com.bems.dao.VoterDAO;
import com.bems.model.User;
import com.bems.model.Voter;

import javax.servlet.ServletException;
import javax.servlet.http.*;
import java.io.IOException;
import java.util.List;

public class VoterVerificationServlet extends HttpServlet {

    private final VoterDAO voterDAO = new VoterDAO();
    private final AuditLogDAO auditLogDAO = new AuditLogDAO();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        if (!isAuthorized(request)) {
            response.sendRedirect(request.getContextPath() + "/login");
            return;
        }

        String tab = request.getParameter("tab");
        if (tab == null || tab.isEmpty()) tab = "PENDING";

        String search = request.getParameter("search");

        List<Voter> pendingVoters = voterDAO.getAllVoters(search, "PENDING", null);
        List<Voter> approvedVoters = voterDAO.getAllVoters(search, "APPROVED", null);
        List<Voter> deniedVoters = voterDAO.getAllVoters(search, "DENIED", null);

        request.setAttribute("pendingVoters", pendingVoters);
        request.setAttribute("approvedVoters", approvedVoters);
        request.setAttribute("deniedVoters", deniedVoters);
        request.setAttribute("activeTab", tab);
        request.setAttribute("search", search);

        request.getRequestDispatcher("/WEB-INF/views/admin/voter_verification.jsp").forward(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        if (!isAuthorized(request)) {
            response.sendRedirect(request.getContextPath() + "/login");
            return;
        }

        String action = request.getParameter("action");
        int id = Integer.parseInt(request.getParameter("id"));
        User adminUser = getAdminUser(request);
        Voter voter = voterDAO.getVoterById(id);

        if ("approve".equals(action)) {
            voterDAO.updateVoterStatus(id, "APPROVED");
            if (adminUser != null && voter != null) {
                auditLogDAO.log(adminUser.getUsername(), adminUser.getRole(), "APPROVE_VOTER",
                        "Approved voter: " + voter.getFullName() + " (ID: " + voter.getVoterId() + ")");
            }
            response.sendRedirect(request.getContextPath() + "/voter-verification?tab=APPROVED&msg=approved");
        } else if ("deny".equals(action)) {
            voterDAO.updateVoterStatus(id, "DENIED");
            if (adminUser != null && voter != null) {
                auditLogDAO.log(adminUser.getUsername(), adminUser.getRole(), "DENY_VOTER",
                        "Denied voter: " + voter.getFullName() + " (ID: " + voter.getVoterId() + ")");
            }
            response.sendRedirect(request.getContextPath() + "/voter-verification?tab=DENIED&msg=denied");
        } else if ("view".equals(action)) {
            request.setAttribute("viewVoter", voter);
            doGet(request, response);
        } else {
            response.sendRedirect(request.getContextPath() + "/voter-verification");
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

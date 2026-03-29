package com.bems.servlet;

import com.bems.dao.AuditLogDAO;
import com.bems.dao.VoterDAO;
import com.bems.model.User;
import com.bems.model.Voter;

import javax.servlet.ServletException;
import javax.servlet.http.*;
import java.io.IOException;
import java.util.List;

public class VoterServlet extends HttpServlet {

    private final VoterDAO voterDAO = new VoterDAO();
    private final AuditLogDAO auditLogDAO = new AuditLogDAO();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        if (!isAuthorized(request)) {
            response.sendRedirect(request.getContextPath() + "/login");
            return;
        }

        String search = request.getParameter("search");
        String statusFilter = request.getParameter("statusFilter");
        String hasVotedFilter = request.getParameter("hasVotedFilter");

        List<Voter> voters = voterDAO.getAllVoters(search, statusFilter, hasVotedFilter);
        request.setAttribute("voters", voters);
        request.setAttribute("search", search);
        request.setAttribute("statusFilter", statusFilter);
        request.setAttribute("hasVotedFilter", hasVotedFilter);

        request.getRequestDispatcher("/WEB-INF/views/admin/voters.jsp").forward(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        if (!isAuthorized(request)) {
            response.sendRedirect(request.getContextPath() + "/login");
            return;
        }

        String action = request.getParameter("action");
        User adminUser = getAdminUser(request);

        if ("edit".equals(action)) {
            handleEdit(request, response, adminUser);
        } else if ("delete".equals(action)) {
            handleDelete(request, response, adminUser);
        } else if ("view".equals(action)) {
            handleView(request, response);
        } else {
            response.sendRedirect(request.getContextPath() + "/voters");
        }
    }

    private void handleView(HttpServletRequest request, HttpServletResponse response)
            throws IOException, ServletException {
        int id = Integer.parseInt(request.getParameter("id"));
        Voter voter = voterDAO.getVoterById(id);
        request.setAttribute("viewVoter", voter);
        String search = request.getParameter("search");
        String statusFilter = request.getParameter("statusFilter");
        String hasVotedFilter = request.getParameter("hasVotedFilter");
        List<Voter> voters = voterDAO.getAllVoters(search, statusFilter, hasVotedFilter);
        request.setAttribute("voters", voters);
        request.getRequestDispatcher("/WEB-INF/views/admin/voters.jsp").forward(request, response);
    }

    private void handleEdit(HttpServletRequest request, HttpServletResponse response, User adminUser)
            throws IOException {
        int id = Integer.parseInt(request.getParameter("id"));
        Voter voter = voterDAO.getVoterById(id);
        if (voter != null) {
            voter.setFullName(request.getParameter("fullName"));
            voter.setAddress(request.getParameter("address"));
            voter.setContactNumber(request.getParameter("contactNumber"));
            voter.setEmail(request.getParameter("email"));
            voter.setStatus(request.getParameter("status"));
            boolean result = voterDAO.updateVoter(voter);
            if (result && adminUser != null) {
                auditLogDAO.log(adminUser.getUsername(), adminUser.getRole(), "EDIT_VOTER",
                        "Edited voter: " + voter.getFullName() + " (ID: " + voter.getVoterId() + ")");
            }
            response.sendRedirect(request.getContextPath() + "/voters?msg=" + (result ? "updated" : "error"));
        } else {
            response.sendRedirect(request.getContextPath() + "/voters?msg=notfound");
        }
    }

    private void handleDelete(HttpServletRequest request, HttpServletResponse response, User adminUser)
            throws IOException {
        int id = Integer.parseInt(request.getParameter("id"));
        Voter voter = voterDAO.getVoterById(id);
        boolean result = voterDAO.deleteVoter(id);
        if (result && adminUser != null && voter != null) {
            auditLogDAO.log(adminUser.getUsername(), adminUser.getRole(), "DELETE_VOTER",
                    "Deleted voter: " + voter.getFullName() + " (ID: " + voter.getVoterId() + ")");
        }
        response.sendRedirect(request.getContextPath() + "/voters?msg=" + (result ? "deleted" : "error"));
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

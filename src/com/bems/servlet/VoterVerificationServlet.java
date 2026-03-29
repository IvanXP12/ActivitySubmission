package com.bems.servlet;

import com.bems.dao.AuditLogDAO;
import com.bems.dao.VoterDAO;
import com.bems.model.AuditLog;
import com.bems.model.Voter;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
import java.io.IOException;
import java.util.List;

@WebServlet("/admin/voter-verification")
public class VoterVerificationServlet extends HttpServlet {
    private VoterDAO voterDAO = new VoterDAO();
    private AuditLogDAO auditLogDAO = new AuditLogDAO();
    
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        
        HttpSession session = request.getSession(false);
        if (session == null || session.getAttribute("user") == null) {
            response.sendRedirect(request.getContextPath() + "/admin/login");
            return;
        }
        
        String tab = request.getParameter("tab");
        if (tab == null) {
            tab = "pending";
        }
        
        List<Voter> voters = voterDAO.getVotersByStatus(tab);
        
        request.setAttribute("voters", voters);
        request.setAttribute("currentTab", tab);
        
        request.getRequestDispatcher("/WEB-INF/views/admin/voter-verification.jsp").forward(request, response);
    }
    
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        
        HttpSession session = request.getSession(false);
        if (session == null || session.getAttribute("user") == null) {
            response.sendRedirect(request.getContextPath() + "/admin/login");
            return;
        }
        
        String action = request.getParameter("action");
        int voterId = Integer.parseInt(request.getParameter("voterId"));
        
        Voter voter = voterDAO.getVoterById(voterId);
        String newStatus = null;
        
        if ("approve".equals(action)) {
            newStatus = "approved";
            voterDAO.updateVoterStatus(voterId, newStatus);
            request.setAttribute("success", "Voter approved successfully");
        } else if ("deny".equals(action)) {
            newStatus = "denied";
            voterDAO.updateVoterStatus(voterId, newStatus);
            request.setAttribute("success", "Voter denied successfully");
        }
        
        // Log the action
        if (newStatus != null && voter != null) {
            String username = (String) session.getAttribute("username");
            AuditLog log = new AuditLog("admin", username, "Voter Verification", 
                "Changed voter status to " + newStatus + " for: " + voter.getFullName(), 
                request.getRemoteAddr());
            auditLogDAO.createLog(log);
        }
        
        response.sendRedirect(request.getContextPath() + "/admin/voter-verification?tab=pending");
    }
}

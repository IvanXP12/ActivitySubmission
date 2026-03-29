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
import java.sql.Date;
import java.util.List;

@WebServlet("/admin/voters")
public class VoterManagementServlet extends HttpServlet {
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
        
        String action = request.getParameter("action");
        
        if ("edit".equals(action)) {
            int voterId = Integer.parseInt(request.getParameter("id"));
            Voter voter = voterDAO.getVoterById(voterId);
            request.setAttribute("voter", voter);
        } else if ("delete".equals(action)) {
            int voterId = Integer.parseInt(request.getParameter("id"));
            Voter voter = voterDAO.getVoterById(voterId);
            
            if (voterDAO.deleteVoter(voterId)) {
                // Log the action
                String username = (String) session.getAttribute("username");
                AuditLog log = new AuditLog("admin", username, "Delete Voter", 
                    "Deleted voter: " + voter.getFullName(), request.getRemoteAddr());
                auditLogDAO.createLog(log);
                
                request.setAttribute("success", "Voter deleted successfully");
            }
        }
        
        List<Voter> voters = voterDAO.getAllVoters();
        request.setAttribute("voters", voters);
        
        request.getRequestDispatcher("/WEB-INF/views/admin/voters.jsp").forward(request, response);
    }
    
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        
        HttpSession session = request.getSession(false);
        if (session == null || session.getAttribute("user") == null) {
            response.sendRedirect(request.getContextPath() + "/admin/login");
            return;
        }
        
        int voterId = Integer.parseInt(request.getParameter("voterId"));
        String fullName = request.getParameter("fullName");
        String address = request.getParameter("address");
        String contactNumber = request.getParameter("contactNumber");
        String dateOfBirth = request.getParameter("dateOfBirth");
        String email = request.getParameter("email");
        
        Voter voter = voterDAO.getVoterById(voterId);
        voter.setFullName(fullName);
        voter.setAddress(address);
        voter.setContactNumber(contactNumber);
        voter.setDateOfBirth(Date.valueOf(dateOfBirth));
        voter.setEmail(email);
        
        if (voterDAO.updateVoter(voter)) {
            // Log the action
            String username = (String) session.getAttribute("username");
            AuditLog log = new AuditLog("admin", username, "Update Voter", 
                "Updated voter: " + fullName, request.getRemoteAddr());
            auditLogDAO.createLog(log);
            
            request.setAttribute("success", "Voter updated successfully");
        } else {
            request.setAttribute("error", "Failed to update voter");
        }
        
        List<Voter> voters = voterDAO.getAllVoters();
        request.setAttribute("voters", voters);
        
        request.getRequestDispatcher("/WEB-INF/views/admin/voters.jsp").forward(request, response);
    }
}

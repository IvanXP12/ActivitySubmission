package com.bems.servlet;

import com.bems.dao.AuditLogDAO;
import com.bems.dao.ElectionSettingsDAO;
import com.bems.model.AuditLog;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
import java.io.IOException;

@WebServlet("/admin/election-control")
public class ElectionControlServlet extends HttpServlet {
    private ElectionSettingsDAO settingsDAO = new ElectionSettingsDAO();
    private AuditLogDAO auditLogDAO = new AuditLogDAO();
    
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        
        HttpSession session = request.getSession(false);
        if (session == null || session.getAttribute("user") == null) {
            response.sendRedirect(request.getContextPath() + "/admin/login");
            return;
        }
        
        String action = request.getParameter("action");
        String username = (String) session.getAttribute("username");
        
        if ("open".equals(action)) {
            settingsDAO.openVoting();
            
            AuditLog log = new AuditLog("admin", username, "Open Voting", 
                "Opened voting", request.getRemoteAddr());
            auditLogDAO.createLog(log);
            
        } else if ("close".equals(action)) {
            settingsDAO.closeVoting();
            
            AuditLog log = new AuditLog("admin", username, "Close Voting", 
                "Closed voting", request.getRemoteAddr());
            auditLogDAO.createLog(log);
        }
        
        response.sendRedirect(request.getContextPath() + "/admin/dashboard");
    }
}

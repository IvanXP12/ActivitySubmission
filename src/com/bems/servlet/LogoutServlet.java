package com.bems.servlet;

import com.bems.dao.AuditLogDAO;
import com.bems.model.AuditLog;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
import java.io.IOException;

@WebServlet("/logout")
public class LogoutServlet extends HttpServlet {
    private AuditLogDAO auditLogDAO = new AuditLogDAO();
    
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        HttpSession session = request.getSession(false);
        
        if (session != null) {
            String username = (String) session.getAttribute("username");
            String userType = (String) session.getAttribute("userType");
            
            if (username != null && userType != null) {
                AuditLog log = new AuditLog(userType, username, "Logout", 
                    "User logged out", request.getRemoteAddr());
                auditLogDAO.createLog(log);
            }
            
            session.invalidate();
        }
        
        response.sendRedirect(request.getContextPath() + "/");
    }
}

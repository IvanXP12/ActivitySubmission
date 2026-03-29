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
import java.util.List;

@WebServlet("/admin/audit-logs")
public class AuditLogServlet extends HttpServlet {
    private AuditLogDAO auditLogDAO = new AuditLogDAO();
    
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        
        HttpSession session = request.getSession(false);
        if (session == null || session.getAttribute("user") == null) {
            response.sendRedirect(request.getContextPath() + "/admin/login");
            return;
        }
        
        List<AuditLog> logs = auditLogDAO.getAllLogs();
        request.setAttribute("logs", logs);
        
        request.getRequestDispatcher("/WEB-INF/views/admin/audit-logs.jsp").forward(request, response);
    }
}

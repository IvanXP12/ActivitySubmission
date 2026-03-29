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

@WebServlet("/voter/login")
public class VoterLoginServlet extends HttpServlet {
    private VoterDAO voterDAO = new VoterDAO();
    private AuditLogDAO auditLogDAO = new AuditLogDAO();
    
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        request.getRequestDispatcher("/voter_login.jsp").forward(request, response);
    }
    
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        String username = request.getParameter("username");
        String password = request.getParameter("password");
        
        Voter voter = voterDAO.authenticate(username, password);
        
        if (voter != null) {
            HttpSession session = request.getSession();
            session.setAttribute("voter", voter);
            session.setAttribute("userType", "voter");
            session.setAttribute("username", voter.getUsername());
            session.setAttribute("fullName", voter.getFullName());
            session.setAttribute("voterId", voter.getVoterId());
            session.setAttribute("hasVoted", voter.isHasVoted());
            
            // Log the login
            AuditLog log = new AuditLog("voter", username, "Login", 
                "Voter logged in", request.getRemoteAddr());
            auditLogDAO.createLog(log);
            
            response.sendRedirect(request.getContextPath() + "/voter/dashboard");
        } else {
            request.setAttribute("error", "Invalid username or password, or your account is not approved yet");
            request.getRequestDispatcher("/voter_login.jsp").forward(request, response);
        }
    }
}

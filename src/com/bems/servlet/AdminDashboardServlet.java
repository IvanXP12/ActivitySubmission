package com.bems.servlet;

import com.bems.dao.CandidateDAO;
import com.bems.dao.ElectionSettingsDAO;
import com.bems.dao.VoterDAO;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
import java.io.IOException;

@WebServlet("/admin/dashboard")
public class AdminDashboardServlet extends HttpServlet {
    private VoterDAO voterDAO = new VoterDAO();
    private CandidateDAO candidateDAO = new CandidateDAO();
    private ElectionSettingsDAO settingsDAO = new ElectionSettingsDAO();
    
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        
        HttpSession session = request.getSession(false);
        if (session == null || session.getAttribute("user") == null) {
            response.sendRedirect(request.getContextPath() + "/admin/login");
            return;
        }
        
        int totalVoters = voterDAO.getTotalVoters();
        int totalCandidates = candidateDAO.getTotalCandidates();
        int totalVotesCast = voterDAO.getTotalVotesCast();
        boolean votingOpen = settingsDAO.isVotingOpen();
        
        request.setAttribute("totalVoters", totalVoters);
        request.setAttribute("totalCandidates", totalCandidates);
        request.setAttribute("totalVotesCast", totalVotesCast);
        request.setAttribute("votingOpen", votingOpen);
        
        request.getRequestDispatcher("/WEB-INF/views/admin/dashboard.jsp").forward(request, response);
    }
}

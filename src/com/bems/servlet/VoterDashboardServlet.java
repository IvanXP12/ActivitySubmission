package com.bems.servlet;

import com.bems.dao.ElectionSettingsDAO;
import com.bems.model.Voter;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
import java.io.IOException;

@WebServlet("/voter/dashboard")
public class VoterDashboardServlet extends HttpServlet {
    private ElectionSettingsDAO settingsDAO = new ElectionSettingsDAO();
    
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        
        HttpSession session = request.getSession(false);
        if (session == null || session.getAttribute("voter") == null) {
            response.sendRedirect(request.getContextPath() + "/voter/login");
            return;
        }
        
        Voter voter = (Voter) session.getAttribute("voter");
        boolean votingOpen = settingsDAO.isVotingOpen();
        
        request.setAttribute("votingOpen", votingOpen);
        request.setAttribute("hasVoted", voter.isHasVoted());
        
        request.getRequestDispatcher("/WEB-INF/views/voter/dashboard.jsp").forward(request, response);
    }
}

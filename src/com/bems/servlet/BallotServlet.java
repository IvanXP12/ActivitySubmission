package com.bems.servlet;

import com.bems.dao.CandidateDAO;
import com.bems.dao.ElectionSettingsDAO;
import com.bems.model.Candidate;
import com.bems.model.Voter;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
import java.io.IOException;
import java.util.List;

@WebServlet("/voter/ballot")
public class BallotServlet extends HttpServlet {
    private CandidateDAO candidateDAO = new CandidateDAO();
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
        
        // Check if voting is open
        if (!settingsDAO.isVotingOpen()) {
            request.setAttribute("error", "Voting is currently closed");
            request.getRequestDispatcher("/WEB-INF/views/voter/dashboard.jsp").forward(request, response);
            return;
        }
        
        // Check if voter has already voted
        if (voter.isHasVoted()) {
            request.setAttribute("error", "You have already voted");
            request.getRequestDispatcher("/WEB-INF/views/voter/dashboard.jsp").forward(request, response);
            return;
        }
        
        // Get candidates by position
        List<Candidate> punongBarangay = candidateDAO.getCandidatesByPosition("Punong Barangay");
        List<Candidate> kagawad = candidateDAO.getCandidatesByPosition("Kagawad");
        List<Candidate> skChairperson = candidateDAO.getCandidatesByPosition("SK Chairperson");
        
        request.setAttribute("punongBarangay", punongBarangay);
        request.setAttribute("kagawad", kagawad);
        request.setAttribute("skChairperson", skChairperson);
        
        request.getRequestDispatcher("/WEB-INF/views/voter/ballot.jsp").forward(request, response);
    }
}

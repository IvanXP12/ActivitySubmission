package com.bems.servlet;

import com.bems.dao.CandidateDAO;
import com.bems.model.Candidate;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

@WebServlet("/admin/results")
public class AdminResultsServlet extends HttpServlet {
    private CandidateDAO candidateDAO = new CandidateDAO();
    
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        
        HttpSession session = request.getSession(false);
        if (session == null || session.getAttribute("user") == null) {
            response.sendRedirect(request.getContextPath() + "/admin/login");
            return;
        }
        
        // Get all candidates with vote counts
        List<Candidate> allCandidates = candidateDAO.getCandidatesWithVoteCount();
        
        // Separate by position
        List<Candidate> punongBarangay = new ArrayList<>();
        List<Candidate> kagawad = new ArrayList<>();
        List<Candidate> skChairperson = new ArrayList<>();
        
        for (Candidate candidate : allCandidates) {
            if ("Punong Barangay".equals(candidate.getPosition())) {
                punongBarangay.add(candidate);
            } else if ("Kagawad".equals(candidate.getPosition())) {
                kagawad.add(candidate);
            } else if ("SK Chairperson".equals(candidate.getPosition())) {
                skChairperson.add(candidate);
            }
        }
        
        request.setAttribute("punongBarangay", punongBarangay);
        request.setAttribute("kagawad", kagawad);
        request.setAttribute("skChairperson", skChairperson);
        
        request.getRequestDispatcher("/WEB-INF/views/admin/results.jsp").forward(request, response);
    }
}

package com.bems.servlet;

import com.bems.dao.AuditLogDAO;
import com.bems.dao.ElectionSettingsDAO;
import com.bems.dao.VoteDAO;
import com.bems.dao.VoterDAO;
import com.bems.model.AuditLog;
import com.bems.model.Vote;
import com.bems.model.Voter;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

@WebServlet("/voter/cast-vote")
public class CastVoteServlet extends HttpServlet {
    private VoteDAO voteDAO = new VoteDAO();
    private VoterDAO voterDAO = new VoterDAO();
    private ElectionSettingsDAO settingsDAO = new ElectionSettingsDAO();
    private AuditLogDAO auditLogDAO = new AuditLogDAO();
    
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) 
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
            response.sendRedirect(request.getContextPath() + "/voter/dashboard");
            return;
        }
        
        // Check if voter has already voted
        if (voter.isHasVoted() || voteDAO.hasVoted(voter.getVoterId())) {
            request.setAttribute("error", "You have already voted");
            response.sendRedirect(request.getContextPath() + "/voter/dashboard");
            return;
        }
        
        // Get selected candidates
        String punongBarangayId = request.getParameter("punongBarangay");
        String[] kagawadIds = request.getParameterValues("kagawad");
        String skChairpersonId = request.getParameter("skChairperson");
        
        // Validate selections
        if (punongBarangayId == null || punongBarangayId.isEmpty()) {
            request.setAttribute("error", "Please select a Punong Barangay");
            request.getRequestDispatcher("/voter/ballot").forward(request, response);
            return;
        }
        
        if (kagawadIds == null || kagawadIds.length < 1 || kagawadIds.length > 7) {
            request.setAttribute("error", "Please select 1 to 7 Kagawad");
            request.getRequestDispatcher("/voter/ballot").forward(request, response);
            return;
        }
        
        if (skChairpersonId == null || skChairpersonId.isEmpty()) {
            request.setAttribute("error", "Please select an SK Chairperson");
            request.getRequestDispatcher("/voter/ballot").forward(request, response);
            return;
        }
        
        // Create vote records
        List<Vote> votes = new ArrayList<>();
        
        // Punong Barangay vote
        votes.add(new Vote(voter.getVoterId(), Integer.parseInt(punongBarangayId), "Punong Barangay"));
        
        // Kagawad votes
        for (String kagawadId : kagawadIds) {
            votes.add(new Vote(voter.getVoterId(), Integer.parseInt(kagawadId), "Kagawad"));
        }
        
        // SK Chairperson vote
        votes.add(new Vote(voter.getVoterId(), Integer.parseInt(skChairpersonId), "SK Chairperson"));
        
        // Cast all votes
        if (voteDAO.castMultipleVotes(votes)) {
            // Mark voter as voted
            voterDAO.markAsVoted(voter.getVoterId());
            voter.setHasVoted(true);
            session.setAttribute("voter", voter);
            session.setAttribute("hasVoted", true);
            
            // Log the action
            AuditLog log = new AuditLog("voter", voter.getUsername(), "Cast Vote", 
                "Voter cast their ballot", request.getRemoteAddr());
            auditLogDAO.createLog(log);
            
            request.setAttribute("success", "Your vote has been successfully cast!");
            response.sendRedirect(request.getContextPath() + "/voter/results");
        } else {
            request.setAttribute("error", "Failed to cast vote. Please try again.");
            request.getRequestDispatcher("/voter/ballot").forward(request, response);
        }
    }
}

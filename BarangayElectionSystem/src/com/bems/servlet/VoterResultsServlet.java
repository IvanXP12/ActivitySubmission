package com.bems.servlet;

import com.bems.dao.CandidateDAO;
import com.bems.dao.ElectionDAO;
import com.bems.dao.VoteDAO;
import com.bems.model.Candidate;
import com.bems.model.ElectionSettings;
import com.bems.model.Voter;

import javax.servlet.ServletException;
import javax.servlet.http.*;
import java.io.IOException;
import java.util.List;

public class VoterResultsServlet extends HttpServlet {

    private final CandidateDAO candidateDAO = new CandidateDAO();
    private final ElectionDAO electionDAO = new ElectionDAO();
    private final VoteDAO voteDAO = new VoteDAO();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        if (!isVoterLoggedIn(request)) {
            response.sendRedirect(request.getContextPath() + "/voter-login");
            return;
        }

        List<Candidate> results = candidateDAO.getCandidatesWithVotes();
        ElectionSettings es = electionDAO.getElectionSettings();
        int totalVotes = voteDAO.getTotalVotesCast();

        int maxVotes = 0;
        for (Candidate c : results) {
            if (c.getVoteCount() > maxVotes) maxVotes = c.getVoteCount();
        }

        Voter voter = getVoter(request);

        request.setAttribute("results", results);
        request.setAttribute("electionSettings", es);
        request.setAttribute("totalVotesCast", totalVotes);
        request.setAttribute("maxVotes", maxVotes);
        request.setAttribute("voter", voter);

        request.getRequestDispatcher("/WEB-INF/views/voter/voter_results.jsp").forward(request, response);
    }

    private boolean isVoterLoggedIn(HttpServletRequest request) {
        HttpSession session = request.getSession(false);
        return session != null && session.getAttribute("voter") != null;
    }

    private Voter getVoter(HttpServletRequest request) {
        HttpSession session = request.getSession(false);
        if (session != null) return (Voter) session.getAttribute("voter");
        return null;
    }
}

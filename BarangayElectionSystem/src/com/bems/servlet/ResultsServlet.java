package com.bems.servlet;

import com.bems.dao.CandidateDAO;
import com.bems.dao.ElectionDAO;
import com.bems.dao.VoteDAO;
import com.bems.model.Candidate;
import com.bems.model.ElectionSettings;

import javax.servlet.ServletException;
import javax.servlet.http.*;
import java.io.IOException;
import java.util.List;

public class ResultsServlet extends HttpServlet {

    private final CandidateDAO candidateDAO = new CandidateDAO();
    private final ElectionDAO electionDAO = new ElectionDAO();
    private final VoteDAO voteDAO = new VoteDAO();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        if (!isAuthorized(request)) {
            response.sendRedirect(request.getContextPath() + "/login");
            return;
        }

        List<Candidate> results = candidateDAO.getCandidatesWithVotes();
        ElectionSettings es = electionDAO.getElectionSettings();
        int totalVotes = voteDAO.getTotalVotesCast();

        // Find max vote count for progress bar calculation
        int maxVotes = 0;
        for (Candidate c : results) {
            if (c.getVoteCount() > maxVotes) maxVotes = c.getVoteCount();
        }

        request.setAttribute("results", results);
        request.setAttribute("electionSettings", es);
        request.setAttribute("totalVotesCast", totalVotes);
        request.setAttribute("maxVotes", maxVotes);

        request.getRequestDispatcher("/WEB-INF/views/admin/results.jsp").forward(request, response);
    }

    private boolean isAuthorized(HttpServletRequest request) {
        HttpSession session = request.getSession(false);
        return session != null && session.getAttribute("adminUser") != null;
    }
}

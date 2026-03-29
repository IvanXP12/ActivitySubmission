package com.bems.servlet;

import com.bems.dao.AuditLogDAO;
import com.bems.dao.CandidateDAO;
import com.bems.dao.ElectionDAO;
import com.bems.dao.VoteDAO;
import com.bems.dao.VoterDAO;
import com.bems.model.Candidate;
import com.bems.model.ElectionSettings;
import com.bems.model.Voter;

import javax.servlet.ServletException;
import javax.servlet.http.*;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public class BallotServlet extends HttpServlet {

    private final CandidateDAO candidateDAO = new CandidateDAO();
    private final ElectionDAO electionDAO = new ElectionDAO();
    private final VoteDAO voteDAO = new VoteDAO();
    private final VoterDAO voterDAO = new VoterDAO();
    private final AuditLogDAO auditLogDAO = new AuditLogDAO();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        if (!isVoterLoggedIn(request)) {
            response.sendRedirect(request.getContextPath() + "/voter-login");
            return;
        }

        Voter voter = getVoter(request);
        ElectionSettings es = electionDAO.getElectionSettings();
        List<Candidate> candidates = candidateDAO.getActiveCandidates();

        List<Candidate> punongList = new ArrayList<>();
        List<Candidate> kagawadList = new ArrayList<>();
        List<Candidate> skList = new ArrayList<>();

        for (Candidate c : candidates) {
            if ("Punong Barangay".equals(c.getPosition())) punongList.add(c);
            else if ("Kagawad".equals(c.getPosition())) kagawadList.add(c);
            else if ("SK Chairperson".equals(c.getPosition())) skList.add(c);
        }

        request.setAttribute("voter", voter);
        request.setAttribute("electionSettings", es);
        request.setAttribute("punongList", punongList);
        request.setAttribute("kagawadList", kagawadList);
        request.setAttribute("skList", skList);

        request.getRequestDispatcher("/WEB-INF/views/voter/ballot.jsp").forward(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        if (!isVoterLoggedIn(request)) {
            response.sendRedirect(request.getContextPath() + "/voter-login");
            return;
        }

        Voter voter = getVoter(request);
        ElectionSettings es = electionDAO.getElectionSettings();

        // Refresh voter from DB to get latest status
        Voter freshVoter = voterDAO.getVoterById(voter.getId());

        if (freshVoter == null || freshVoter.isHasVoted()) {
            request.setAttribute("error", "You have already voted or your account is invalid.");
            doGet(request, response);
            return;
        }

        if (es == null || !"OPEN".equals(es.getElectionStatus())) {
            request.setAttribute("error", "Election is currently closed. You cannot submit your vote.");
            doGet(request, response);
            return;
        }

        // Get selected candidates
        String punongStr = request.getParameter("punong");
        String[] kagawadStrs = request.getParameterValues("kagawad");
        String skStr = request.getParameter("sk");

        // Validate
        if (punongStr == null || punongStr.isEmpty()) {
            request.setAttribute("error", "You must select exactly 1 Punong Barangay.");
            doGet(request, response);
            return;
        }
        if (skStr == null || skStr.isEmpty()) {
            request.setAttribute("error", "You must select exactly 1 SK Chairperson.");
            doGet(request, response);
            return;
        }
        if (kagawadStrs == null || kagawadStrs.length < 1 || kagawadStrs.length > 7) {
            request.setAttribute("error", "You must select between 1 and 7 Kagawad candidates.");
            doGet(request, response);
            return;
        }

        List<Integer> candidateIds = new ArrayList<>();
        candidateIds.add(Integer.parseInt(punongStr));
        for (String id : kagawadStrs) {
            candidateIds.add(Integer.parseInt(id));
        }
        candidateIds.add(Integer.parseInt(skStr));

        boolean result = voteDAO.submitVotes(voter.getId(), candidateIds);
        if (result) {
            auditLogDAO.log(voter.getUsername(), "VOTER", "VOTE_SUBMITTED",
                    "Vote submitted by: " + voter.getFullName() + " (ID: " + voter.getVoterId() + ")");
            // Update session voter
            freshVoter.setHasVoted(true);
            HttpSession session = request.getSession(false);
            if (session != null) session.setAttribute("voter", freshVoter);
            response.sendRedirect(request.getContextPath() + "/voter-results?voted=1");
        } else {
            request.setAttribute("error", "Failed to submit vote. Please try again.");
            doGet(request, response);
        }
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

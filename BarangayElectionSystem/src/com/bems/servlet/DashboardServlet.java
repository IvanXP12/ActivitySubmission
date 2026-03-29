package com.bems.servlet;

import com.bems.dao.AuditLogDAO;
import com.bems.dao.CandidateDAO;
import com.bems.dao.ElectionDAO;
import com.bems.dao.VoteDAO;
import com.bems.dao.VoterDAO;
import com.bems.model.ElectionSettings;
import com.bems.model.User;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
import java.io.IOException;

public class DashboardServlet extends HttpServlet {

    private final VoterDAO voterDAO = new VoterDAO();
    private final CandidateDAO candidateDAO = new CandidateDAO();
    private final VoteDAO voteDAO = new VoteDAO();
    private final ElectionDAO electionDAO = new ElectionDAO();
    private final AuditLogDAO auditLogDAO = new AuditLogDAO();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        HttpSession session = request.getSession(false);
        if (session == null || session.getAttribute("adminUser") == null) {
            response.sendRedirect(request.getContextPath() + "/login");
            return;
        }

        ElectionSettings es = electionDAO.getElectionSettings();
        request.setAttribute("totalVoters", voterDAO.getTotalVoters());
        request.setAttribute("totalCandidates", candidateDAO.getTotalCandidates());
        request.setAttribute("totalVotesCast", voteDAO.getTotalVotesCast());
        request.setAttribute("electionSettings", es);
        request.setAttribute("recentLogs", auditLogDAO.getRecentLogs(10));

        request.getRequestDispatcher("/WEB-INF/views/admin/dashboard.jsp").forward(request, response);
    }
}

package com.bems.servlet;

import com.bems.dao.AuditLogDAO;
import com.bems.dao.CandidateDAO;
import com.bems.model.Candidate;
import com.bems.model.User;

import javax.servlet.ServletException;
import javax.servlet.annotation.MultipartConfig;
import javax.servlet.http.*;
import java.io.*;
import java.nio.file.*;
import java.util.List;

@MultipartConfig(
    location = "/tmp",
    maxFileSize = 5 * 1024 * 1024,
    maxRequestSize = 10 * 1024 * 1024
)
public class CandidateServlet extends HttpServlet {

    private final CandidateDAO candidateDAO = new CandidateDAO();
    private final AuditLogDAO auditLogDAO = new AuditLogDAO();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        if (!isAuthorized(request)) {
            response.sendRedirect(request.getContextPath() + "/login");
            return;
        }
        List<Candidate> candidates = candidateDAO.getAllCandidates();
        request.setAttribute("candidates", candidates);
        request.getRequestDispatcher("/WEB-INF/views/admin/candidates.jsp").forward(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        if (!isAuthorized(request)) {
            response.sendRedirect(request.getContextPath() + "/login");
            return;
        }

        String action = request.getParameter("action");
        User adminUser = getAdminUser(request);

        if ("add".equals(action)) {
            handleAdd(request, response, adminUser);
        } else if ("edit".equals(action)) {
            handleEdit(request, response, adminUser);
        } else if ("delete".equals(action)) {
            handleDelete(request, response, adminUser);
        } else {
            response.sendRedirect(request.getContextPath() + "/candidates");
        }
    }

    private void handleAdd(HttpServletRequest request, HttpServletResponse response, User adminUser)
            throws IOException, ServletException {
        String fullName = request.getParameter("fullName");
        String position = request.getParameter("position");
        String partylist = request.getParameter("partylist");
        String status = request.getParameter("status");

        String photoPath = "assets/uploads/candidates/default.png";
        Part photoPart = request.getPart("photo");
        if (photoPart != null && photoPart.getSize() > 0) {
            photoPath = savePhoto(request, photoPart);
        }

        Candidate c = new Candidate();
        c.setFullName(fullName);
        c.setPosition(position);
        c.setPartylist(partylist);
        c.setPhotoPath(photoPath);
        c.setStatus(status != null ? status : "ACTIVE");

        boolean result = candidateDAO.addCandidate(c);
        if (result && adminUser != null) {
            auditLogDAO.log(adminUser.getUsername(), adminUser.getRole(), "ADD_CANDIDATE",
                    "Added candidate: " + fullName + " (" + position + ")");
        }
        response.sendRedirect(request.getContextPath() + "/candidates?msg=" + (result ? "added" : "error"));
    }

    private void handleEdit(HttpServletRequest request, HttpServletResponse response, User adminUser)
            throws IOException, ServletException {
        int id = Integer.parseInt(request.getParameter("id"));
        String fullName = request.getParameter("fullName");
        String position = request.getParameter("position");
        String partylist = request.getParameter("partylist");
        String status = request.getParameter("status");

        Candidate existing = candidateDAO.getCandidateById(id);
        String photoPath = existing != null ? existing.getPhotoPath() : "assets/uploads/candidates/default.png";

        Part photoPart = request.getPart("photo");
        if (photoPart != null && photoPart.getSize() > 0) {
            photoPath = savePhoto(request, photoPart);
        }

        Candidate c = new Candidate();
        c.setId(id);
        c.setFullName(fullName);
        c.setPosition(position);
        c.setPartylist(partylist);
        c.setPhotoPath(photoPath);
        c.setStatus(status != null ? status : "ACTIVE");

        boolean result = candidateDAO.updateCandidate(c);
        if (result && adminUser != null) {
            auditLogDAO.log(adminUser.getUsername(), adminUser.getRole(), "EDIT_CANDIDATE",
                    "Edited candidate ID " + id + ": " + fullName);
        }
        response.sendRedirect(request.getContextPath() + "/candidates?msg=" + (result ? "updated" : "error"));
    }

    private void handleDelete(HttpServletRequest request, HttpServletResponse response, User adminUser)
            throws IOException {
        int id = Integer.parseInt(request.getParameter("id"));
        Candidate c = candidateDAO.getCandidateById(id);
        boolean result = candidateDAO.deleteCandidate(id);
        if (result && adminUser != null && c != null) {
            auditLogDAO.log(adminUser.getUsername(), adminUser.getRole(), "DELETE_CANDIDATE",
                    "Deleted candidate: " + c.getFullName());
        }
        response.sendRedirect(request.getContextPath() + "/candidates?msg=" + (result ? "deleted" : "error"));
    }

    private String savePhoto(HttpServletRequest request, Part part) throws IOException {
        String uploadDir = getServletContext().getRealPath("/assets/uploads/candidates");
        File uploadFolder = new File(uploadDir);
        if (!uploadFolder.exists()) uploadFolder.mkdirs();

        String originalName = Paths.get(part.getSubmittedFileName()).getFileName().toString();
        String extension = originalName.substring(originalName.lastIndexOf('.'));
        String fileName = "cand_" + System.currentTimeMillis() + extension;
        part.write(uploadDir + File.separator + fileName);
        return "assets/uploads/candidates/" + fileName;
    }

    private boolean isAuthorized(HttpServletRequest request) {
        HttpSession session = request.getSession(false);
        return session != null && session.getAttribute("adminUser") != null;
    }

    private User getAdminUser(HttpServletRequest request) {
        HttpSession session = request.getSession(false);
        if (session != null) return (User) session.getAttribute("adminUser");
        return null;
    }
}

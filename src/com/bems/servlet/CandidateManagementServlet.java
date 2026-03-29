package com.bems.servlet;

import com.bems.dao.AuditLogDAO;
import com.bems.dao.CandidateDAO;
import com.bems.model.AuditLog;
import com.bems.model.Candidate;
import com.bems.util.FileUploadUtil;

import javax.servlet.ServletException;
import javax.servlet.annotation.MultipartConfig;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
import javax.servlet.http.Part;
import java.io.IOException;
import java.util.List;

@WebServlet("/admin/candidates")
@MultipartConfig(maxFileSize = 5242880) // 5MB
public class CandidateManagementServlet extends HttpServlet {
    private CandidateDAO candidateDAO = new CandidateDAO();
    private AuditLogDAO auditLogDAO = new AuditLogDAO();
    
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        
        HttpSession session = request.getSession(false);
        if (session == null || session.getAttribute("user") == null) {
            response.sendRedirect(request.getContextPath() + "/admin/login");
            return;
        }
        
        String action = request.getParameter("action");
        
        if ("edit".equals(action)) {
            int candidateId = Integer.parseInt(request.getParameter("id"));
            Candidate candidate = candidateDAO.getCandidateById(candidateId);
            request.setAttribute("candidate", candidate);
        } else if ("delete".equals(action)) {
            int candidateId = Integer.parseInt(request.getParameter("id"));
            Candidate candidate = candidateDAO.getCandidateById(candidateId);
            
            if (candidate != null && candidateDAO.deleteCandidate(candidateId)) {
                // Delete photo file if exists
                if (candidate.getPhotoPath() != null) {
                    String uploadPath = getServletContext().getRealPath("") + "assets/uploads";
                    FileUploadUtil.deleteFile(uploadPath, candidate.getPhotoPath());
                }
                
                // Log the action
                String username = (String) session.getAttribute("username");
                AuditLog log = new AuditLog("admin", username, "Delete Candidate", 
                    "Deleted candidate: " + candidate.getName(), request.getRemoteAddr());
                auditLogDAO.createLog(log);
                
                request.setAttribute("success", "Candidate deleted successfully");
            }
        }
        
        List<Candidate> candidates = candidateDAO.getAllCandidates();
        request.setAttribute("candidates", candidates);
        
        request.getRequestDispatcher("/WEB-INF/views/admin/candidates.jsp").forward(request, response);
    }
    
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        
        HttpSession session = request.getSession(false);
        if (session == null || session.getAttribute("user") == null) {
            response.sendRedirect(request.getContextPath() + "/admin/login");
            return;
        }
        
        String action = request.getParameter("action");
        String uploadPath = getServletContext().getRealPath("") + "assets/uploads";
        
        if ("add".equals(action)) {
            String name = request.getParameter("name");
            String position = request.getParameter("position");
            String partylist = request.getParameter("partylist");
            String agenda = request.getParameter("agenda");
            
            Part photoPart = request.getPart("photo");
            String photoFileName = FileUploadUtil.uploadFile(photoPart, uploadPath, "candidate_" + name.replaceAll("\\s+", "_"));
            
            Candidate candidate = new Candidate();
            candidate.setName(name);
            candidate.setPosition(position);
            candidate.setPartylist(partylist);
            candidate.setAgenda(agenda);
            candidate.setPhotoPath(photoFileName);
            
            if (candidateDAO.createCandidate(candidate)) {
                // Log the action
                String username = (String) session.getAttribute("username");
                AuditLog log = new AuditLog("admin", username, "Add Candidate", 
                    "Added candidate: " + name, request.getRemoteAddr());
                auditLogDAO.createLog(log);
                
                request.setAttribute("success", "Candidate added successfully");
            } else {
                request.setAttribute("error", "Failed to add candidate");
            }
            
        } else if ("update".equals(action)) {
            int candidateId = Integer.parseInt(request.getParameter("candidateId"));
            String name = request.getParameter("name");
            String position = request.getParameter("position");
            String partylist = request.getParameter("partylist");
            String agenda = request.getParameter("agenda");
            
            Candidate candidate = candidateDAO.getCandidateById(candidateId);
            candidate.setName(name);
            candidate.setPosition(position);
            candidate.setPartylist(partylist);
            candidate.setAgenda(agenda);
            
            Part photoPart = request.getPart("photo");
            if (photoPart != null && photoPart.getSize() > 0) {
                // Delete old photo
                if (candidate.getPhotoPath() != null) {
                    FileUploadUtil.deleteFile(uploadPath, candidate.getPhotoPath());
                }
                String photoFileName = FileUploadUtil.uploadFile(photoPart, uploadPath, "candidate_" + name.replaceAll("\\s+", "_"));
                candidate.setPhotoPath(photoFileName);
            }
            
            if (candidateDAO.updateCandidate(candidate)) {
                // Log the action
                String username = (String) session.getAttribute("username");
                AuditLog log = new AuditLog("admin", username, "Update Candidate", 
                    "Updated candidate: " + name, request.getRemoteAddr());
                auditLogDAO.createLog(log);
                
                request.setAttribute("success", "Candidate updated successfully");
            } else {
                request.setAttribute("error", "Failed to update candidate");
            }
        }
        
        List<Candidate> candidates = candidateDAO.getAllCandidates();
        request.setAttribute("candidates", candidates);
        
        request.getRequestDispatcher("/WEB-INF/views/admin/candidates.jsp").forward(request, response);
    }
}

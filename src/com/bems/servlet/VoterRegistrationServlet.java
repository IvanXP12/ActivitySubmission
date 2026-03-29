package com.bems.servlet;

import com.bems.dao.VoterDAO;
import com.bems.model.Voter;
import com.bems.util.FileUploadUtil;

import javax.servlet.ServletException;
import javax.servlet.annotation.MultipartConfig;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.Part;
import java.io.IOException;
import java.sql.Date;

@WebServlet("/register")
@MultipartConfig(maxFileSize = 5242880) // 5MB
public class VoterRegistrationServlet extends HttpServlet {
    private VoterDAO voterDAO = new VoterDAO();
    
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        request.getRequestDispatcher("/register.jsp").forward(request, response);
    }
    
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        
        String username = request.getParameter("username");
        String password = request.getParameter("password");
        String fullName = request.getParameter("fullName");
        String address = request.getParameter("address");
        String contactNumber = request.getParameter("contactNumber");
        String dateOfBirth = request.getParameter("dateOfBirth");
        String email = request.getParameter("email");
        
        // Check if username already exists
        if (voterDAO.usernameExists(username)) {
            request.setAttribute("error", "Username already exists");
            request.getRequestDispatcher("/register.jsp").forward(request, response);
            return;
        }
        
        // Handle file upload
        Part idProofPart = request.getPart("idProof");
        String uploadPath = getServletContext().getRealPath("") + "assets/uploads";
        String idProofFileName = FileUploadUtil.uploadFile(idProofPart, uploadPath, "id_" + username);
        
        // Create voter object
        Voter voter = new Voter();
        voter.setUsername(username);
        voter.setPassword(password);
        voter.setFullName(fullName);
        voter.setAddress(address);
        voter.setContactNumber(contactNumber);
        voter.setDateOfBirth(Date.valueOf(dateOfBirth));
        voter.setEmail(email);
        voter.setIdProofPath(idProofFileName);
        
        boolean success = voterDAO.registerVoter(voter);
        
        if (success) {
            request.setAttribute("success", "Registration successful! Please wait for admin approval.");
            request.getRequestDispatcher("/register.jsp").forward(request, response);
        } else {
            request.setAttribute("error", "Registration failed. Please try again.");
            request.getRequestDispatcher("/register.jsp").forward(request, response);
        }
    }
}

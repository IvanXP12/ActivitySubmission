package com.bems.servlet;

import com.bems.dao.AuditLogDAO;
import com.bems.dao.VoterDAO;
import com.bems.model.Voter;

import javax.servlet.ServletException;
import javax.servlet.http.*;
import java.io.IOException;
import java.sql.Date;

public class RegisterServlet extends HttpServlet {

    private final VoterDAO voterDAO = new VoterDAO();
    private final AuditLogDAO auditLogDAO = new AuditLogDAO();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        request.getRequestDispatcher("/register.jsp").forward(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        String fullName = request.getParameter("fullName");
        String address = request.getParameter("address");
        String contactNumber = request.getParameter("contactNumber");
        String dobStr = request.getParameter("dateOfBirth");
        String email = request.getParameter("email");
        String username = request.getParameter("username");
        String password = request.getParameter("password");
        String confirmPassword = request.getParameter("confirmPassword");

        // Validation
        if (fullName == null || fullName.trim().isEmpty() ||
            address == null || address.trim().isEmpty() ||
            contactNumber == null || contactNumber.trim().isEmpty() ||
            dobStr == null || dobStr.trim().isEmpty() ||
            username == null || username.trim().isEmpty() ||
            password == null || password.trim().isEmpty()) {
            request.setAttribute("error", "All required fields must be filled.");
            request.getRequestDispatcher("/register.jsp").forward(request, response);
            return;
        }

        if (!password.equals(confirmPassword)) {
            request.setAttribute("error", "Passwords do not match.");
            request.getRequestDispatcher("/register.jsp").forward(request, response);
            return;
        }

        if (voterDAO.usernameExists(username.trim())) {
            request.setAttribute("error", "Username already exists. Please choose another.");
            request.getRequestDispatcher("/register.jsp").forward(request, response);
            return;
        }

        Voter voter = new Voter();
        voter.setFullName(fullName.trim());
        voter.setAddress(address.trim());
        voter.setContactNumber(contactNumber.trim());
        voter.setDateOfBirth(Date.valueOf(dobStr));
        voter.setEmail(email != null ? email.trim() : "");
        voter.setUsername(username.trim());
        voter.setPassword(password);

        boolean result = voterDAO.registerVoter(voter);
        if (result) {
            auditLogDAO.log(voter.getUsername(), "VOTER", "REGISTER",
                    "Voter registered: " + voter.getFullName() + " (ID: " + voter.getVoterId() + ")");
            request.setAttribute("success", "Your registration is pending approval by the barangay administrator.");
            request.setAttribute("voterId", voter.getVoterId());
            request.getRequestDispatcher("/register.jsp").forward(request, response);
        } else {
            request.setAttribute("error", "Registration failed. Please try again.");
            request.getRequestDispatcher("/register.jsp").forward(request, response);
        }
    }
}

package com.bems.servlet;

import com.bems.dao.AuditLogDAO;
import com.bems.dao.UserDAO;
import com.bems.model.AuditLog;
import com.bems.model.User;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
import java.io.IOException;
import java.util.List;

@WebServlet("/admin/users")
public class UserManagementServlet extends HttpServlet {
    private UserDAO userDAO = new UserDAO();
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
            int userId = Integer.parseInt(request.getParameter("id"));
            User user = userDAO.getUserById(userId);
            request.setAttribute("editUser", user);
        } else if ("delete".equals(action)) {
            int userId = Integer.parseInt(request.getParameter("id"));
            User user = userDAO.getUserById(userId);
            
            if (userDAO.deleteUser(userId)) {
                // Log the action
                String username = (String) session.getAttribute("username");
                AuditLog log = new AuditLog("admin", username, "Delete User", 
                    "Deleted user: " + user.getFullName(), request.getRemoteAddr());
                auditLogDAO.createLog(log);
                
                request.setAttribute("success", "User deleted successfully");
            }
        }
        
        List<User> users = userDAO.getAllUsers();
        request.setAttribute("users", users);
        
        request.getRequestDispatcher("/WEB-INF/views/admin/users.jsp").forward(request, response);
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
        
        if ("add".equals(action)) {
            String username = request.getParameter("username");
            String password = request.getParameter("password");
            String fullName = request.getParameter("fullName");
            String role = request.getParameter("role");
            String email = request.getParameter("email");
            
            User user = new User();
            user.setUsername(username);
            user.setPassword(password);
            user.setFullName(fullName);
            user.setRole(role);
            user.setEmail(email);
            
            if (userDAO.createUser(user)) {
                // Log the action
                String currentUsername = (String) session.getAttribute("username");
                AuditLog log = new AuditLog("admin", currentUsername, "Add User", 
                    "Added user: " + fullName, request.getRemoteAddr());
                auditLogDAO.createLog(log);
                
                request.setAttribute("success", "User added successfully");
            } else {
                request.setAttribute("error", "Failed to add user");
            }
            
        } else if ("update".equals(action)) {
            int userId = Integer.parseInt(request.getParameter("userId"));
            String fullName = request.getParameter("fullName");
            String role = request.getParameter("role");
            String email = request.getParameter("email");
            
            User user = userDAO.getUserById(userId);
            user.setFullName(fullName);
            user.setRole(role);
            user.setEmail(email);
            
            if (userDAO.updateUser(user)) {
                // Log the action
                String username = (String) session.getAttribute("username");
                AuditLog log = new AuditLog("admin", username, "Update User", 
                    "Updated user: " + fullName, request.getRemoteAddr());
                auditLogDAO.createLog(log);
                
                request.setAttribute("success", "User updated successfully");
            } else {
                request.setAttribute("error", "Failed to update user");
            }
            
        } else if ("resetPassword".equals(action)) {
            int userId = Integer.parseInt(request.getParameter("userId"));
            String newPassword = request.getParameter("newPassword");
            
            User user = userDAO.getUserById(userId);
            
            if (userDAO.updatePassword(userId, newPassword)) {
                // Log the action
                String username = (String) session.getAttribute("username");
                AuditLog log = new AuditLog("admin", username, "Reset Password", 
                    "Reset password for user: " + user.getFullName(), request.getRemoteAddr());
                auditLogDAO.createLog(log);
                
                request.setAttribute("success", "Password reset successfully");
            } else {
                request.setAttribute("error", "Failed to reset password");
            }
        }
        
        List<User> users = userDAO.getAllUsers();
        request.setAttribute("users", users);
        
        request.getRequestDispatcher("/WEB-INF/views/admin/users.jsp").forward(request, response);
    }
}

package com.bems.servlet;

import com.bems.dao.AuditLogDAO;
import com.bems.dao.UserDAO;
import com.bems.model.User;

import javax.servlet.ServletException;
import javax.servlet.http.*;
import java.io.IOException;
import java.util.List;

public class UserManagementServlet extends HttpServlet {

    private final UserDAO userDAO = new UserDAO();
    private final AuditLogDAO auditLogDAO = new AuditLogDAO();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        if (!isAdmin(request)) {
            response.sendRedirect(request.getContextPath() + "/login");
            return;
        }
        List<User> users = userDAO.getAllUsers();
        request.setAttribute("users", users);
        request.getRequestDispatcher("/WEB-INF/views/admin/users.jsp").forward(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        if (!isAdmin(request)) {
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
        } else if ("resetPassword".equals(action)) {
            handleResetPassword(request, response, adminUser);
        } else {
            response.sendRedirect(request.getContextPath() + "/users");
        }
    }

    private void handleAdd(HttpServletRequest request, HttpServletResponse response, User adminUser) throws IOException {
        String username = request.getParameter("username");
        if (userDAO.usernameExists(username)) {
            response.sendRedirect(request.getContextPath() + "/users?msg=usernameExists");
            return;
        }
        User user = new User();
        user.setFullName(request.getParameter("fullName"));
        user.setUsername(username);
        user.setPassword(request.getParameter("password"));
        user.setRole(request.getParameter("role"));
        user.setStatus(request.getParameter("status") != null ? request.getParameter("status") : "ACTIVE");
        boolean result = userDAO.addUser(user);
        if (result && adminUser != null) {
            auditLogDAO.log(adminUser.getUsername(), adminUser.getRole(), "ADD_USER",
                    "Added user: " + username + " (" + user.getRole() + ")");
        }
        response.sendRedirect(request.getContextPath() + "/users?msg=" + (result ? "added" : "error"));
    }

    private void handleEdit(HttpServletRequest request, HttpServletResponse response, User adminUser) throws IOException {
        int id = Integer.parseInt(request.getParameter("id"));
        User user = userDAO.getUserById(id);
        if (user != null) {
            user.setFullName(request.getParameter("fullName"));
            user.setUsername(request.getParameter("username"));
            user.setRole(request.getParameter("role"));
            user.setStatus(request.getParameter("status"));
            boolean result = userDAO.updateUser(user);
            if (result && adminUser != null) {
                auditLogDAO.log(adminUser.getUsername(), adminUser.getRole(), "EDIT_USER",
                        "Edited user: " + user.getUsername());
            }
            response.sendRedirect(request.getContextPath() + "/users?msg=" + (result ? "updated" : "error"));
        } else {
            response.sendRedirect(request.getContextPath() + "/users?msg=notfound");
        }
    }

    private void handleDelete(HttpServletRequest request, HttpServletResponse response, User adminUser) throws IOException {
        int id = Integer.parseInt(request.getParameter("id"));
        User user = userDAO.getUserById(id);
        // Prevent deleting self
        if (adminUser != null && adminUser.getId() == id) {
            response.sendRedirect(request.getContextPath() + "/users?msg=cannotDeleteSelf");
            return;
        }
        boolean result = userDAO.deleteUser(id);
        if (result && adminUser != null && user != null) {
            auditLogDAO.log(adminUser.getUsername(), adminUser.getRole(), "DELETE_USER",
                    "Deleted user: " + user.getUsername());
        }
        response.sendRedirect(request.getContextPath() + "/users?msg=" + (result ? "deleted" : "error"));
    }

    private void handleResetPassword(HttpServletRequest request, HttpServletResponse response, User adminUser) throws IOException {
        int id = Integer.parseInt(request.getParameter("id"));
        String newPassword = request.getParameter("newPassword");
        boolean result = userDAO.updatePassword(id, newPassword);
        User user = userDAO.getUserById(id);
        if (result && adminUser != null && user != null) {
            auditLogDAO.log(adminUser.getUsername(), adminUser.getRole(), "RESET_PASSWORD",
                    "Reset password for user: " + user.getUsername());
        }
        response.sendRedirect(request.getContextPath() + "/users?msg=" + (result ? "passwordReset" : "error"));
    }

    private boolean isAdmin(HttpServletRequest request) {
        HttpSession session = request.getSession(false);
        if (session == null) return false;
        User user = (User) session.getAttribute("adminUser");
        return user != null && ("ADMIN".equals(user.getRole()) || "STAFF".equals(user.getRole()));
    }

    private User getAdminUser(HttpServletRequest request) {
        HttpSession session = request.getSession(false);
        if (session != null) return (User) session.getAttribute("adminUser");
        return null;
    }
}

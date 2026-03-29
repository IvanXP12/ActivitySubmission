<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page import="java.util.List" %>
<%@ page import="com.bems.model.User" %>
<% request.setAttribute("pageTitle", "User Management - BEMS"); %>
<jsp:include page="../common/header.jsp" />

<div class="container-fluid">
    <div class="row">
        <div class="col-md-2 sidebar p-0">
            <nav class="nav flex-column py-3">
                <a class="nav-link" href="<%= request.getContextPath() %>/admin/dashboard">Dashboard</a>
                <a class="nav-link" href="<%= request.getContextPath() %>/admin/candidates">Candidates</a>
                <a class="nav-link" href="<%= request.getContextPath() %>/admin/voter-verification">Voter Verification</a>
                <a class="nav-link" href="<%= request.getContextPath() %>/admin/voters">Voter Management</a>
                <a class="nav-link active" href="<%= request.getContextPath() %>/admin/users">User Management</a>
                <a class="nav-link" href="<%= request.getContextPath() %>/admin/results">Election Results</a>
                <a class="nav-link" href="<%= request.getContextPath() %>/admin/audit-logs">Audit Logs</a>
            </nav>
        </div>
        
        <div class="col-md-10 main-content">
            <h2 class="mb-4">User Management</h2>
            
            <% if (request.getAttribute("success") != null) { %>
                <div class="alert alert-success"><%= request.getAttribute("success") %></div>
            <% } %>
            
            <% if (request.getAttribute("error") != null) { %>
                <div class="alert alert-danger"><%= request.getAttribute("error") %></div>
            <% } %>
            
            <button class="btn btn-primary mb-3" data-bs-toggle="modal" data-bs-target="#addUserModal">Add User</button>
            
            <div class="card">
                <div class="card-body">
                    <table class="table table-striped">
                        <thead>
                            <tr>
                                <th>Username</th>
                                <th>Full Name</th>
                                <th>Role</th>
                                <th>Email</th>
                                <th>Actions</th>
                            </tr>
                        </thead>
                        <tbody>
                            <% 
                            List<User> users = (List<User>) request.getAttribute("users");
                            if (users != null && !users.isEmpty()) {
                                for (User user : users) {
                            %>
                            <tr>
                                <td><%= user.getUsername() %></td>
                                <td><%= user.getFullName() %></td>
                                <td><span class="badge bg-<%= "admin".equals(user.getRole()) ? "danger" : "info" %>"><%= user.getRole().toUpperCase() %></span></td>
                                <td><%= user.getEmail() %></td>
                                <td>
                                    <a href="<%= request.getContextPath() %>/admin/users?action=edit&id=<%= user.getUserId() %>" 
                                       class="btn btn-sm btn-warning">Edit</a>
                                    <button class="btn btn-sm btn-info" data-bs-toggle="modal" 
                                            data-bs-target="#resetPasswordModal<%= user.getUserId() %>">Reset Password</button>
                                    <a href="<%= request.getContextPath() %>/admin/users?action=delete&id=<%= user.getUserId() %>" 
                                       class="btn btn-sm btn-danger" onclick="return confirm('Are you sure?')">Delete</a>
                                </td>
                            </tr>
                            
                            <!-- Reset Password Modal -->
                            <div class="modal fade" id="resetPasswordModal<%= user.getUserId() %>" tabindex="-1">
                                <div class="modal-dialog">
                                    <div class="modal-content">
                                        <form method="post" action="<%= request.getContextPath() %>/admin/users">
                                            <input type="hidden" name="action" value="resetPassword">
                                            <input type="hidden" name="userId" value="<%= user.getUserId() %>">
                                            <div class="modal-header">
                                                <h5 class="modal-title">Reset Password for <%= user.getUsername() %></h5>
                                                <button type="button" class="btn-close" data-bs-dismiss="modal"></button>
                                            </div>
                                            <div class="modal-body">
                                                <div class="mb-3">
                                                    <label class="form-label">New Password *</label>
                                                    <input type="password" class="form-control" name="newPassword" required>
                                                </div>
                                            </div>
                                            <div class="modal-footer">
                                                <button type="button" class="btn btn-secondary" data-bs-dismiss="modal">Close</button>
                                                <button type="submit" class="btn btn-primary">Reset Password</button>
                                            </div>
                                        </form>
                                    </div>
                                </div>
                            </div>
                            <% 
                                }
                            } else {
                            %>
                            <tr>
                                <td colspan="5" class="text-center">No users found</td>
                            </tr>
                            <% } %>
                        </tbody>
                    </table>
                </div>
            </div>
        </div>
    </div>
</div>

<!-- Add User Modal -->
<div class="modal fade" id="addUserModal" tabindex="-1">
    <div class="modal-dialog">
        <div class="modal-content">
            <form method="post" action="<%= request.getContextPath() %>/admin/users">
                <input type="hidden" name="action" value="add">
                <div class="modal-header">
                    <h5 class="modal-title">Add User</h5>
                    <button type="button" class="btn-close" data-bs-dismiss="modal"></button>
                </div>
                <div class="modal-body">
                    <div class="mb-3">
                        <label class="form-label">Username *</label>
                        <input type="text" class="form-control" name="username" required>
                    </div>
                    <div class="mb-3">
                        <label class="form-label">Password *</label>
                        <input type="password" class="form-control" name="password" required>
                    </div>
                    <div class="mb-3">
                        <label class="form-label">Full Name *</label>
                        <input type="text" class="form-control" name="fullName" required>
                    </div>
                    <div class="mb-3">
                        <label class="form-label">Role *</label>
                        <select class="form-select" name="role" required>
                            <option value="staff">Staff</option>
                            <option value="admin">Admin</option>
                        </select>
                    </div>
                    <div class="mb-3">
                        <label class="form-label">Email</label>
                        <input type="email" class="form-control" name="email">
                    </div>
                </div>
                <div class="modal-footer">
                    <button type="button" class="btn btn-secondary" data-bs-dismiss="modal">Close</button>
                    <button type="submit" class="btn btn-primary">Add User</button>
                </div>
            </form>
        </div>
    </div>
</div>

<% 
User editUser = (User) request.getAttribute("editUser");
if (editUser != null) {
%>
<div class="modal fade show" id="editUserModal" tabindex="-1" style="display: block;">
    <div class="modal-dialog">
        <div class="modal-content">
            <form method="post" action="<%= request.getContextPath() %>/admin/users">
                <input type="hidden" name="action" value="update">
                <input type="hidden" name="userId" value="<%= editUser.getUserId() %>">
                <div class="modal-header">
                    <h5 class="modal-title">Edit User</h5>
                    <a href="<%= request.getContextPath() %>/admin/users" class="btn-close"></a>
                </div>
                <div class="modal-body">
                    <div class="mb-3">
                        <label class="form-label">Full Name *</label>
                        <input type="text" class="form-control" name="fullName" value="<%= editUser.getFullName() %>" required>
                    </div>
                    <div class="mb-3">
                        <label class="form-label">Role *</label>
                        <select class="form-select" name="role" required>
                            <option value="staff" <%= "staff".equals(editUser.getRole()) ? "selected" : "" %>>Staff</option>
                            <option value="admin" <%= "admin".equals(editUser.getRole()) ? "selected" : "" %>>Admin</option>
                        </select>
                    </div>
                    <div class="mb-3">
                        <label class="form-label">Email</label>
                        <input type="email" class="form-control" name="email" value="<%= editUser.getEmail() != null ? editUser.getEmail() : "" %>">
                    </div>
                </div>
                <div class="modal-footer">
                    <a href="<%= request.getContextPath() %>/admin/users" class="btn btn-secondary">Close</a>
                    <button type="submit" class="btn btn-primary">Update User</button>
                </div>
            </form>
        </div>
    </div>
</div>
<div class="modal-backdrop fade show"></div>
<% } %>

<jsp:include page="../common/footer.jsp" />

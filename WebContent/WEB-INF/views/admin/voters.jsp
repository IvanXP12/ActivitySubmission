<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page import="java.util.List" %>
<%@ page import="com.bems.model.Voter" %>
<% request.setAttribute("pageTitle", "Voter Management - BEMS"); %>
<jsp:include page="../common/header.jsp" />

<div class="container-fluid">
    <div class="row">
        <div class="col-md-2 sidebar p-0">
            <nav class="nav flex-column py-3">
                <a class="nav-link" href="<%= request.getContextPath() %>/admin/dashboard">Dashboard</a>
                <a class="nav-link" href="<%= request.getContextPath() %>/admin/candidates">Candidates</a>
                <a class="nav-link" href="<%= request.getContextPath() %>/admin/voter-verification">Voter Verification</a>
                <a class="nav-link active" href="<%= request.getContextPath() %>/admin/voters">Voter Management</a>
                <a class="nav-link" href="<%= request.getContextPath() %>/admin/users">User Management</a>
                <a class="nav-link" href="<%= request.getContextPath() %>/admin/results">Election Results</a>
                <a class="nav-link" href="<%= request.getContextPath() %>/admin/audit-logs">Audit Logs</a>
            </nav>
        </div>
        
        <div class="col-md-10 main-content">
            <h2 class="mb-4">Voter Management</h2>
            
            <% if (request.getAttribute("success") != null) { %>
                <div class="alert alert-success"><%= request.getAttribute("success") %></div>
            <% } %>
            
            <div class="card">
                <div class="card-body">
                    <table class="table table-striped">
                        <thead>
                            <tr>
                                <th>Full Name</th>
                                <th>Username</th>
                                <th>Email</th>
                                <th>Contact</th>
                                <th>Status</th>
                                <th>Has Voted</th>
                                <th>Actions</th>
                            </tr>
                        </thead>
                        <tbody>
                            <% 
                            List<Voter> voters = (List<Voter>) request.getAttribute("voters");
                            if (voters != null && !voters.isEmpty()) {
                                for (Voter voter : voters) {
                            %>
                            <tr>
                                <td><%= voter.getFullName() %></td>
                                <td><%= voter.getUsername() %></td>
                                <td><%= voter.getEmail() %></td>
                                <td><%= voter.getContactNumber() %></td>
                                <td><span class="badge bg-<%= "approved".equals(voter.getStatus()) ? "success" : ("denied".equals(voter.getStatus()) ? "danger" : "warning") %>"><%= voter.getStatus().toUpperCase() %></span></td>
                                <td><%= voter.isHasVoted() ? "Yes" : "No" %></td>
                                <td>
                                    <a href="<%= request.getContextPath() %>/admin/voters?action=edit&id=<%= voter.getVoterId() %>" 
                                       class="btn btn-sm btn-warning">Edit</a>
                                    <a href="<%= request.getContextPath() %>/admin/voters?action=delete&id=<%= voter.getVoterId() %>" 
                                       class="btn btn-sm btn-danger" onclick="return confirm('Are you sure?')">Delete</a>
                                </td>
                            </tr>
                            <% 
                                }
                            } else {
                            %>
                            <tr>
                                <td colspan="7" class="text-center">No voters found</td>
                            </tr>
                            <% } %>
                        </tbody>
                    </table>
                </div>
            </div>
        </div>
    </div>
</div>

<% 
Voter editVoter = (Voter) request.getAttribute("voter");
if (editVoter != null) {
%>
<div class="modal fade show" id="editVoterModal" tabindex="-1" style="display: block;">
    <div class="modal-dialog">
        <div class="modal-content">
            <form method="post" action="<%= request.getContextPath() %>/admin/voters">
                <input type="hidden" name="voterId" value="<%= editVoter.getVoterId() %>">
                <div class="modal-header">
                    <h5 class="modal-title">Edit Voter</h5>
                    <a href="<%= request.getContextPath() %>/admin/voters" class="btn-close"></a>
                </div>
                <div class="modal-body">
                    <div class="mb-3">
                        <label class="form-label">Full Name *</label>
                        <input type="text" class="form-control" name="fullName" value="<%= editVoter.getFullName() %>" required>
                    </div>
                    <div class="mb-3">
                        <label class="form-label">Address *</label>
                        <textarea class="form-control" name="address" required><%= editVoter.getAddress() %></textarea>
                    </div>
                    <div class="mb-3">
                        <label class="form-label">Contact Number *</label>
                        <input type="text" class="form-control" name="contactNumber" value="<%= editVoter.getContactNumber() %>" required>
                    </div>
                    <div class="mb-3">
                        <label class="form-label">Date of Birth *</label>
                        <input type="date" class="form-control" name="dateOfBirth" value="<%= editVoter.getDateOfBirth() %>" required>
                    </div>
                    <div class="mb-3">
                        <label class="form-label">Email *</label>
                        <input type="email" class="form-control" name="email" value="<%= editVoter.getEmail() %>" required>
                    </div>
                </div>
                <div class="modal-footer">
                    <a href="<%= request.getContextPath() %>/admin/voters" class="btn btn-secondary">Close</a>
                    <button type="submit" class="btn btn-primary">Update Voter</button>
                </div>
            </form>
        </div>
    </div>
</div>
<div class="modal-backdrop fade show"></div>
<% } %>

<jsp:include page="../common/footer.jsp" />

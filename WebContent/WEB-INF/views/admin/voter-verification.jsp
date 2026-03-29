<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page import="java.util.List" %>
<%@ page import="com.bems.model.Voter" %>
<% request.setAttribute("pageTitle", "Voter Verification - BEMS"); %>
<jsp:include page="../common/header.jsp" />

<div class="container-fluid">
    <div class="row">
        <div class="col-md-2 sidebar p-0">
            <nav class="nav flex-column py-3">
                <a class="nav-link" href="<%= request.getContextPath() %>/admin/dashboard">Dashboard</a>
                <a class="nav-link" href="<%= request.getContextPath() %>/admin/candidates">Candidates</a>
                <a class="nav-link active" href="<%= request.getContextPath() %>/admin/voter-verification">Voter Verification</a>
                <a class="nav-link" href="<%= request.getContextPath() %>/admin/voters">Voter Management</a>
                <a class="nav-link" href="<%= request.getContextPath() %>/admin/users">User Management</a>
                <a class="nav-link" href="<%= request.getContextPath() %>/admin/results">Election Results</a>
                <a class="nav-link" href="<%= request.getContextPath() %>/admin/audit-logs">Audit Logs</a>
            </nav>
        </div>
        
        <div class="col-md-10 main-content">
            <h2 class="mb-4">Voter Verification</h2>
            
            <% if (request.getAttribute("success") != null) { %>
                <div class="alert alert-success"><%= request.getAttribute("success") %></div>
            <% } %>
            
            <ul class="nav nav-tabs mb-3">
                <li class="nav-item">
                    <a class="nav-link <%= "pending".equals(request.getAttribute("currentTab")) ? "active" : "" %>" 
                       href="<%= request.getContextPath() %>/admin/voter-verification?tab=pending">Pending</a>
                </li>
                <li class="nav-item">
                    <a class="nav-link <%= "approved".equals(request.getAttribute("currentTab")) ? "active" : "" %>" 
                       href="<%= request.getContextPath() %>/admin/voter-verification?tab=approved">Approved</a>
                </li>
                <li class="nav-item">
                    <a class="nav-link <%= "denied".equals(request.getAttribute("currentTab")) ? "active" : "" %>" 
                       href="<%= request.getContextPath() %>/admin/voter-verification?tab=denied">Denied</a>
                </li>
            </ul>
            
            <div class="card">
                <div class="card-body">
                    <table class="table table-striped">
                        <thead>
                            <tr>
                                <th>Full Name</th>
                                <th>Username</th>
                                <th>Email</th>
                                <th>Contact</th>
                                <th>Date of Birth</th>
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
                                <td><%= voter.getDateOfBirth() %></td>
                                <td>
                                    <button class="btn btn-sm btn-info" data-bs-toggle="modal" 
                                            data-bs-target="#viewModal<%= voter.getVoterId() %>">View</button>
                                    <% if ("pending".equals(request.getAttribute("currentTab"))) { %>
                                        <form method="post" action="<%= request.getContextPath() %>/admin/voter-verification" class="d-inline">
                                            <input type="hidden" name="voterId" value="<%= voter.getVoterId() %>">
                                            <input type="hidden" name="action" value="approve">
                                            <button type="submit" class="btn btn-sm btn-success">Approve</button>
                                        </form>
                                        <form method="post" action="<%= request.getContextPath() %>/admin/voter-verification" class="d-inline">
                                            <input type="hidden" name="voterId" value="<%= voter.getVoterId() %>">
                                            <input type="hidden" name="action" value="deny">
                                            <button type="submit" class="btn btn-sm btn-danger">Deny</button>
                                        </form>
                                    <% } %>
                                </td>
                            </tr>
                            
                            <!-- View Modal -->
                            <div class="modal fade" id="viewModal<%= voter.getVoterId() %>" tabindex="-1">
                                <div class="modal-dialog">
                                    <div class="modal-content">
                                        <div class="modal-header">
                                            <h5 class="modal-title">Voter Details</h5>
                                            <button type="button" class="btn-close" data-bs-dismiss="modal"></button>
                                        </div>
                                        <div class="modal-body">
                                            <p><strong>Full Name:</strong> <%= voter.getFullName() %></p>
                                            <p><strong>Username:</strong> <%= voter.getUsername() %></p>
                                            <p><strong>Email:</strong> <%= voter.getEmail() %></p>
                                            <p><strong>Contact:</strong> <%= voter.getContactNumber() %></p>
                                            <p><strong>Date of Birth:</strong> <%= voter.getDateOfBirth() %></p>
                                            <p><strong>Address:</strong> <%= voter.getAddress() %></p>
                                            <p><strong>Status:</strong> <span class="badge bg-<%= "approved".equals(voter.getStatus()) ? "success" : ("denied".equals(voter.getStatus()) ? "danger" : "warning") %>"><%= voter.getStatus().toUpperCase() %></span></p>
                                            <% if (voter.getIdProofPath() != null) { %>
                                                <p><strong>ID Proof:</strong></p>
                                                <img src="<%= request.getContextPath() %>/assets/uploads/<%= voter.getIdProofPath() %>" 
                                                     alt="ID Proof" class="img-fluid">
                                            <% } %>
                                        </div>
                                        <div class="modal-footer">
                                            <button type="button" class="btn btn-secondary" data-bs-dismiss="modal">Close</button>
                                        </div>
                                    </div>
                                </div>
                            </div>
                            <% 
                                }
                            } else {
                            %>
                            <tr>
                                <td colspan="6" class="text-center">No voters found</td>
                            </tr>
                            <% } %>
                        </tbody>
                    </table>
                </div>
            </div>
        </div>
    </div>
</div>

<jsp:include page="../common/footer.jsp" />

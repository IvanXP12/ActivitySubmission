<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page import="java.util.List" %>
<%@ page import="com.bems.model.Candidate" %>
<% request.setAttribute("pageTitle", "Candidate Management - BEMS"); %>
<jsp:include page="../common/header.jsp" />

<div class="container-fluid">
    <div class="row">
        <div class="col-md-2 sidebar p-0">
            <nav class="nav flex-column py-3">
                <a class="nav-link" href="<%= request.getContextPath() %>/admin/dashboard">Dashboard</a>
                <a class="nav-link active" href="<%= request.getContextPath() %>/admin/candidates">Candidates</a>
                <a class="nav-link" href="<%= request.getContextPath() %>/admin/voter-verification">Voter Verification</a>
                <a class="nav-link" href="<%= request.getContextPath() %>/admin/voters">Voter Management</a>
                <a class="nav-link" href="<%= request.getContextPath() %>/admin/users">User Management</a>
                <a class="nav-link" href="<%= request.getContextPath() %>/admin/results">Election Results</a>
                <a class="nav-link" href="<%= request.getContextPath() %>/admin/audit-logs">Audit Logs</a>
            </nav>
        </div>
        
        <div class="col-md-10 main-content">
            <h2 class="mb-4">Candidate Management</h2>
            
            <% if (request.getAttribute("success") != null) { %>
                <div class="alert alert-success"><%= request.getAttribute("success") %></div>
            <% } %>
            
            <% if (request.getAttribute("error") != null) { %>
                <div class="alert alert-danger"><%= request.getAttribute("error") %></div>
            <% } %>
            
            <button class="btn btn-primary mb-3" data-bs-toggle="modal" data-bs-target="#addCandidateModal">Add Candidate</button>
            
            <div class="card">
                <div class="card-body">
                    <table class="table table-striped">
                        <thead>
                            <tr>
                                <th>Photo</th>
                                <th>Name</th>
                                <th>Position</th>
                                <th>Partylist</th>
                                <th>Agenda</th>
                                <th>Actions</th>
                            </tr>
                        </thead>
                        <tbody>
                            <% 
                            List<Candidate> candidates = (List<Candidate>) request.getAttribute("candidates");
                            if (candidates != null && !candidates.isEmpty()) {
                                for (Candidate candidate : candidates) {
                            %>
                            <tr>
                                <td>
                                    <% if (candidate.getPhotoPath() != null) { %>
                                        <img src="<%= request.getContextPath() %>/assets/uploads/<%= candidate.getPhotoPath() %>" 
                                             alt="Photo" style="width: 50px; height: 50px; object-fit: cover; border-radius: 5px;">
                                    <% } else { %>
                                        <span class="badge bg-secondary">No Photo</span>
                                    <% } %>
                                </td>
                                <td><%= candidate.getName() %></td>
                                <td><%= candidate.getPosition() %></td>
                                <td><%= candidate.getPartylist() %></td>
                                <td><%= candidate.getAgenda() != null ? candidate.getAgenda().substring(0, Math.min(50, candidate.getAgenda().length())) + "..." : "" %></td>
                                <td>
                                    <a href="<%= request.getContextPath() %>/admin/candidates?action=edit&id=<%= candidate.getCandidateId() %>" 
                                       class="btn btn-sm btn-warning">Edit</a>
                                    <a href="<%= request.getContextPath() %>/admin/candidates?action=delete&id=<%= candidate.getCandidateId() %>" 
                                       class="btn btn-sm btn-danger" onclick="return confirm('Are you sure?')">Delete</a>
                                </td>
                            </tr>
                            <% 
                                }
                            } else {
                            %>
                            <tr>
                                <td colspan="6" class="text-center">No candidates found</td>
                            </tr>
                            <% } %>
                        </tbody>
                    </table>
                </div>
            </div>
        </div>
    </div>
</div>

<!-- Add Candidate Modal -->
<div class="modal fade" id="addCandidateModal" tabindex="-1">
    <div class="modal-dialog">
        <div class="modal-content">
            <form method="post" action="<%= request.getContextPath() %>/admin/candidates" enctype="multipart/form-data">
                <input type="hidden" name="action" value="add">
                <div class="modal-header">
                    <h5 class="modal-title">Add Candidate</h5>
                    <button type="button" class="btn-close" data-bs-dismiss="modal"></button>
                </div>
                <div class="modal-body">
                    <div class="mb-3">
                        <label class="form-label">Name *</label>
                        <input type="text" class="form-control" name="name" required>
                    </div>
                    <div class="mb-3">
                        <label class="form-label">Position *</label>
                        <select class="form-select" name="position" required>
                            <option value="">Select Position</option>
                            <option value="Punong Barangay">Punong Barangay</option>
                            <option value="Kagawad">Kagawad</option>
                            <option value="SK Chairperson">SK Chairperson</option>
                        </select>
                    </div>
                    <div class="mb-3">
                        <label class="form-label">Partylist</label>
                        <input type="text" class="form-control" name="partylist">
                    </div>
                    <div class="mb-3">
                        <label class="form-label">Agenda</label>
                        <textarea class="form-control" name="agenda" rows="3"></textarea>
                    </div>
                    <div class="mb-3">
                        <label class="form-label">Photo</label>
                        <input type="file" class="form-control" name="photo" accept="image/*">
                    </div>
                </div>
                <div class="modal-footer">
                    <button type="button" class="btn btn-secondary" data-bs-dismiss="modal">Close</button>
                    <button type="submit" class="btn btn-primary">Add Candidate</button>
                </div>
            </form>
        </div>
    </div>
</div>

<% 
Candidate editCandidate = (Candidate) request.getAttribute("candidate");
if (editCandidate != null) {
%>
<!-- Edit Candidate Modal -->
<div class="modal fade show" id="editCandidateModal" tabindex="-1" style="display: block;">
    <div class="modal-dialog">
        <div class="modal-content">
            <form method="post" action="<%= request.getContextPath() %>/admin/candidates" enctype="multipart/form-data">
                <input type="hidden" name="action" value="update">
                <input type="hidden" name="candidateId" value="<%= editCandidate.getCandidateId() %>">
                <div class="modal-header">
                    <h5 class="modal-title">Edit Candidate</h5>
                    <a href="<%= request.getContextPath() %>/admin/candidates" class="btn-close"></a>
                </div>
                <div class="modal-body">
                    <div class="mb-3">
                        <label class="form-label">Name *</label>
                        <input type="text" class="form-control" name="name" value="<%= editCandidate.getName() %>" required>
                    </div>
                    <div class="mb-3">
                        <label class="form-label">Position *</label>
                        <select class="form-select" name="position" required>
                            <option value="Punong Barangay" <%= "Punong Barangay".equals(editCandidate.getPosition()) ? "selected" : "" %>>Punong Barangay</option>
                            <option value="Kagawad" <%= "Kagawad".equals(editCandidate.getPosition()) ? "selected" : "" %>>Kagawad</option>
                            <option value="SK Chairperson" <%= "SK Chairperson".equals(editCandidate.getPosition()) ? "selected" : "" %>>SK Chairperson</option>
                        </select>
                    </div>
                    <div class="mb-3">
                        <label class="form-label">Partylist</label>
                        <input type="text" class="form-control" name="partylist" value="<%= editCandidate.getPartylist() != null ? editCandidate.getPartylist() : "" %>">
                    </div>
                    <div class="mb-3">
                        <label class="form-label">Agenda</label>
                        <textarea class="form-control" name="agenda" rows="3"><%= editCandidate.getAgenda() != null ? editCandidate.getAgenda() : "" %></textarea>
                    </div>
                    <div class="mb-3">
                        <label class="form-label">Photo (leave empty to keep current)</label>
                        <input type="file" class="form-control" name="photo" accept="image/*">
                        <% if (editCandidate.getPhotoPath() != null) { %>
                            <img src="<%= request.getContextPath() %>/assets/uploads/<%= editCandidate.getPhotoPath() %>" 
                                 alt="Current Photo" class="mt-2" style="max-width: 200px;">
                        <% } %>
                    </div>
                </div>
                <div class="modal-footer">
                    <a href="<%= request.getContextPath() %>/admin/candidates" class="btn btn-secondary">Close</a>
                    <button type="submit" class="btn btn-primary">Update Candidate</button>
                </div>
            </form>
        </div>
    </div>
</div>
<div class="modal-backdrop fade show"></div>
<% } %>

<jsp:include page="../common/footer.jsp" />

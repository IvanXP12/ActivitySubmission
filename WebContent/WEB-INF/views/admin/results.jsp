<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page import="java.util.List" %>
<%@ page import="com.bems.model.Candidate" %>
<% request.setAttribute("pageTitle", "Election Results - BEMS"); %>
<jsp:include page="../common/header.jsp" />

<div class="container-fluid">
    <div class="row">
        <div class="col-md-2 sidebar p-0">
            <nav class="nav flex-column py-3">
                <a class="nav-link" href="<%= request.getContextPath() %>/admin/dashboard">Dashboard</a>
                <a class="nav-link" href="<%= request.getContextPath() %>/admin/candidates">Candidates</a>
                <a class="nav-link" href="<%= request.getContextPath() %>/admin/voter-verification">Voter Verification</a>
                <a class="nav-link" href="<%= request.getContextPath() %>/admin/voters">Voter Management</a>
                <a class="nav-link" href="<%= request.getContextPath() %>/admin/users">User Management</a>
                <a class="nav-link active" href="<%= request.getContextPath() %>/admin/results">Election Results</a>
                <a class="nav-link" href="<%= request.getContextPath() %>/admin/audit-logs">Audit Logs</a>
            </nav>
        </div>
        
        <div class="col-md-10 main-content">
            <div class="d-flex justify-content-between align-items-center mb-4">
                <h2>Election Results</h2>
                <button class="btn btn-primary" onclick="window.print()">Print Results</button>
            </div>
            
            <!-- Punong Barangay Results -->
            <div class="card mb-4">
                <div class="card-header bg-primary text-white">
                    <h4 class="mb-0">Punong Barangay</h4>
                </div>
                <div class="card-body">
                    <div class="row">
                        <% 
                        List<Candidate> punongBarangay = (List<Candidate>) request.getAttribute("punongBarangay");
                        if (punongBarangay != null && !punongBarangay.isEmpty()) {
                            for (Candidate candidate : punongBarangay) {
                        %>
                        <div class="col-md-6 mb-3">
                            <div class="card">
                                <div class="card-body">
                                    <div class="row">
                                        <div class="col-md-3">
                                            <% if (candidate.getPhotoPath() != null) { %>
                                                <img src="<%= request.getContextPath() %>/assets/uploads/<%= candidate.getPhotoPath() %>" 
                                                     alt="Photo" class="img-fluid rounded">
                                            <% } else { %>
                                                <div class="bg-secondary text-white text-center p-4 rounded">No Photo</div>
                                            <% } %>
                                        </div>
                                        <div class="col-md-9">
                                            <h5><%= candidate.getName() %></h5>
                                            <p class="mb-1"><strong>Partylist:</strong> <%= candidate.getPartylist() %></p>
                                            <p class="mb-1"><strong>Agenda:</strong> <%= candidate.getAgenda() %></p>
                                            <h3 class="text-primary mt-2">Votes: <%= candidate.getVoteCount() %></h3>
                                        </div>
                                    </div>
                                </div>
                            </div>
                        </div>
                        <% 
                            }
                        } else {
                        %>
                        <p>No candidates found</p>
                        <% } %>
                    </div>
                </div>
            </div>
            
            <!-- Kagawad Results -->
            <div class="card mb-4">
                <div class="card-header bg-success text-white">
                    <h4 class="mb-0">Kagawad</h4>
                </div>
                <div class="card-body">
                    <div class="row">
                        <% 
                        List<Candidate> kagawad = (List<Candidate>) request.getAttribute("kagawad");
                        if (kagawad != null && !kagawad.isEmpty()) {
                            for (Candidate candidate : kagawad) {
                        %>
                        <div class="col-md-4 mb-3">
                            <div class="card">
                                <div class="card-body text-center">
                                    <% if (candidate.getPhotoPath() != null) { %>
                                        <img src="<%= request.getContextPath() %>/assets/uploads/<%= candidate.getPhotoPath() %>" 
                                             alt="Photo" class="img-fluid rounded mb-2" style="max-height: 150px;">
                                    <% } else { %>
                                        <div class="bg-secondary text-white p-3 rounded mb-2">No Photo</div>
                                    <% } %>
                                    <h5><%= candidate.getName() %></h5>
                                    <p class="mb-1"><small><%= candidate.getPartylist() %></small></p>
                                    <h4 class="text-success">Votes: <%= candidate.getVoteCount() %></h4>
                                </div>
                            </div>
                        </div>
                        <% 
                            }
                        } else {
                        %>
                        <p>No candidates found</p>
                        <% } %>
                    </div>
                </div>
            </div>
            
            <!-- SK Chairperson Results -->
            <div class="card mb-4">
                <div class="card-header bg-info text-white">
                    <h4 class="mb-0">SK Chairperson</h4>
                </div>
                <div class="card-body">
                    <div class="row">
                        <% 
                        List<Candidate> skChairperson = (List<Candidate>) request.getAttribute("skChairperson");
                        if (skChairperson != null && !skChairperson.isEmpty()) {
                            for (Candidate candidate : skChairperson) {
                        %>
                        <div class="col-md-6 mb-3">
                            <div class="card">
                                <div class="card-body">
                                    <div class="row">
                                        <div class="col-md-3">
                                            <% if (candidate.getPhotoPath() != null) { %>
                                                <img src="<%= request.getContextPath() %>/assets/uploads/<%= candidate.getPhotoPath() %>" 
                                                     alt="Photo" class="img-fluid rounded">
                                            <% } else { %>
                                                <div class="bg-secondary text-white text-center p-4 rounded">No Photo</div>
                                            <% } %>
                                        </div>
                                        <div class="col-md-9">
                                            <h5><%= candidate.getName() %></h5>
                                            <p class="mb-1"><strong>Partylist:</strong> <%= candidate.getPartylist() %></p>
                                            <p class="mb-1"><strong>Agenda:</strong> <%= candidate.getAgenda() %></p>
                                            <h3 class="text-info mt-2">Votes: <%= candidate.getVoteCount() %></h3>
                                        </div>
                                    </div>
                                </div>
                            </div>
                        </div>
                        <% 
                            }
                        } else {
                        %>
                        <p>No candidates found</p>
                        <% } %>
                    </div>
                </div>
            </div>
        </div>
    </div>
</div>

<jsp:include page="../common/footer.jsp" />

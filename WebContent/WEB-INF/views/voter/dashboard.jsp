<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<% request.setAttribute("pageTitle", "Voter Dashboard - BEMS"); %>
<jsp:include page="../common/header.jsp" />

<div class="container-fluid">
    <div class="row">
        <div class="col-md-2 sidebar p-0">
            <nav class="nav flex-column py-3">
                <a class="nav-link active" href="<%= request.getContextPath() %>/voter/dashboard">Dashboard</a>
                <a class="nav-link" href="<%= request.getContextPath() %>/voter/ballot">Cast Vote</a>
                <a class="nav-link" href="<%= request.getContextPath() %>/voter/results">View Results</a>
            </nav>
        </div>
        
        <div class="col-md-10 main-content">
            <h2 class="mb-4">Voter Dashboard</h2>
            
            <% if (request.getAttribute("error") != null) { %>
                <div class="alert alert-danger"><%= request.getAttribute("error") %></div>
            <% } %>
            
            <div class="row">
                <div class="col-md-6">
                    <div class="card">
                        <div class="card-body">
                            <h5 class="card-title">Voting Status</h5>
                            <% if ((Boolean)request.getAttribute("votingOpen")) { %>
                                <div class="alert alert-success">
                                    <h4>Voting is OPEN</h4>
                                    <p>You can now cast your vote.</p>
                                </div>
                            <% } else { %>
                                <div class="alert alert-danger">
                                    <h4>Voting is CLOSED</h4>
                                    <p>Voting is currently not available.</p>
                                </div>
                            <% } %>
                        </div>
                    </div>
                </div>
                
                <div class="col-md-6">
                    <div class="card">
                        <div class="card-body">
                            <h5 class="card-title">Your Voting Status</h5>
                            <% if ((Boolean)request.getAttribute("hasVoted")) { %>
                                <div class="alert alert-info">
                                    <h4>You have already voted</h4>
                                    <p>Thank you for participating in the election!</p>
                                    <a href="<%= request.getContextPath() %>/voter/results" class="btn btn-primary">View Results</a>
                                </div>
                            <% } else { %>
                                <div class="alert alert-warning">
                                    <h4>You have not voted yet</h4>
                                    <% if ((Boolean)request.getAttribute("votingOpen")) { %>
                                        <p>Click the button below to cast your vote.</p>
                                        <a href="<%= request.getContextPath() %>/voter/ballot" class="btn btn-success">Cast Your Vote</a>
                                    <% } else { %>
                                        <p>Please wait for voting to open.</p>
                                    <% } %>
                                </div>
                            <% } %>
                        </div>
                    </div>
                </div>
            </div>
            
            <div class="card mt-4">
                <div class="card-body">
                    <h5 class="card-title">Election Information</h5>
                    <p>Welcome to the Barangay Election Management System. This platform allows you to participate in the democratic process by casting your vote for the following positions:</p>
                    <ul>
                        <li><strong>Punong Barangay</strong> - Select 1 candidate</li>
                        <li><strong>Kagawad</strong> - Select 1 to 7 candidates</li>
                        <li><strong>SK Chairperson</strong> - Select 1 candidate</li>
                    </ul>
                    <p class="text-muted">Please ensure you make your selections carefully. Once you submit your vote, it cannot be changed.</p>
                </div>
            </div>
        </div>
    </div>
</div>

<jsp:include page="../common/footer.jsp" />

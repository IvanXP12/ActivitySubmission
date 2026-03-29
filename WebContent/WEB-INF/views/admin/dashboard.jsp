<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<% request.setAttribute("pageTitle", "Admin Dashboard - BEMS"); %>
<jsp:include page="../common/header.jsp" />

<div class="container-fluid">
    <div class="row">
        <div class="col-md-2 sidebar p-0">
            <nav class="nav flex-column py-3">
                <a class="nav-link active" href="<%= request.getContextPath() %>/admin/dashboard">Dashboard</a>
                <a class="nav-link" href="<%= request.getContextPath() %>/admin/candidates">Candidates</a>
                <a class="nav-link" href="<%= request.getContextPath() %>/admin/voter-verification">Voter Verification</a>
                <a class="nav-link" href="<%= request.getContextPath() %>/admin/voters">Voter Management</a>
                <a class="nav-link" href="<%= request.getContextPath() %>/admin/users">User Management</a>
                <a class="nav-link" href="<%= request.getContextPath() %>/admin/results">Election Results</a>
                <a class="nav-link" href="<%= request.getContextPath() %>/admin/audit-logs">Audit Logs</a>
            </nav>
        </div>
        
        <div class="col-md-10 main-content">
            <h2 class="mb-4">Dashboard</h2>
            
            <div class="row">
                <div class="col-md-3">
                    <div class="card text-white bg-primary">
                        <div class="card-body">
                            <h5 class="card-title">Total Voters</h5>
                            <h2><%= request.getAttribute("totalVoters") %></h2>
                        </div>
                    </div>
                </div>
                
                <div class="col-md-3">
                    <div class="card text-white bg-success">
                        <div class="card-body">
                            <h5 class="card-title">Total Candidates</h5>
                            <h2><%= request.getAttribute("totalCandidates") %></h2>
                        </div>
                    </div>
                </div>
                
                <div class="col-md-3">
                    <div class="card text-white bg-info">
                        <div class="card-body">
                            <h5 class="card-title">Votes Cast</h5>
                            <h2><%= request.getAttribute("totalVotesCast") %></h2>
                        </div>
                    </div>
                </div>
                
                <div class="col-md-3">
                    <div class="card text-white <%= (Boolean)request.getAttribute("votingOpen") ? "bg-success" : "bg-danger" %>">
                        <div class="card-body">
                            <h5 class="card-title">Voting Status</h5>
                            <h2><%= (Boolean)request.getAttribute("votingOpen") ? "OPEN" : "CLOSED" %></h2>
                        </div>
                    </div>
                </div>
            </div>
            
            <div class="card mt-4">
                <div class="card-body">
                    <h5 class="card-title">Election Control</h5>
                    <p class="card-text">Control the voting process by opening or closing the election.</p>
                    
                    <form method="post" action="<%= request.getContextPath() %>/admin/election-control" class="d-inline">
                        <input type="hidden" name="action" value="open">
                        <button type="submit" class="btn btn-success" <%= (Boolean)request.getAttribute("votingOpen") ? "disabled" : "" %>>
                            Open Voting
                        </button>
                    </form>
                    
                    <form method="post" action="<%= request.getContextPath() %>/admin/election-control" class="d-inline">
                        <input type="hidden" name="action" value="close">
                        <button type="submit" class="btn btn-danger" <%= !(Boolean)request.getAttribute("votingOpen") ? "disabled" : "" %>>
                            Close Voting
                        </button>
                    </form>
                </div>
            </div>
        </div>
    </div>
</div>

<jsp:include page="../common/footer.jsp" />

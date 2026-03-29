<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page import="java.util.List" %>
<%@ page import="com.bems.model.AuditLog" %>
<%@ page import="java.text.SimpleDateFormat" %>
<% request.setAttribute("pageTitle", "Audit Logs - BEMS"); %>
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
                <a class="nav-link" href="<%= request.getContextPath() %>/admin/results">Election Results</a>
                <a class="nav-link active" href="<%= request.getContextPath() %>/admin/audit-logs">Audit Logs</a>
            </nav>
        </div>
        
        <div class="col-md-10 main-content">
            <h2 class="mb-4">Audit Logs</h2>
            
            <div class="card">
                <div class="card-body">
                    <table class="table table-striped table-sm">
                        <thead>
                            <tr>
                                <th>Timestamp</th>
                                <th>User Type</th>
                                <th>Username</th>
                                <th>Action</th>
                                <th>Details</th>
                                <th>IP Address</th>
                            </tr>
                        </thead>
                        <tbody>
                            <% 
                            List<AuditLog> logs = (List<AuditLog>) request.getAttribute("logs");
                            SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
                            if (logs != null && !logs.isEmpty()) {
                                for (AuditLog log : logs) {
                            %>
                            <tr>
                                <td><%= sdf.format(log.getCreatedAt()) %></td>
                                <td><span class="badge bg-<%= "admin".equals(log.getUserType()) ? "danger" : ("staff".equals(log.getUserType()) ? "info" : "success") %>"><%= log.getUserType().toUpperCase() %></span></td>
                                <td><%= log.getUsername() %></td>
                                <td><%= log.getAction() %></td>
                                <td><%= log.getDetails() != null ? log.getDetails() : "" %></td>
                                <td><%= log.getIpAddress() %></td>
                            </tr>
                            <% 
                                }
                            } else {
                            %>
                            <tr>
                                <td colspan="6" class="text-center">No logs found</td>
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

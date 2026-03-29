<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%
    com.bems.model.User adminUser = (com.bems.model.User) session.getAttribute("adminUser");
    String currentPage = request.getAttribute("currentPage") != null ? (String) request.getAttribute("currentPage") : "";
%>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>BEMS - Barangay Election Management System</title>
    <link rel="stylesheet" href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.2/dist/css/bootstrap.min.css">
    <link rel="stylesheet" href="https://cdn.jsdelivr.net/npm/bootstrap-icons@1.11.3/font/bootstrap-icons.min.css">
    <link rel="stylesheet" href="<%= request.getContextPath() %>/assets/css/style.css">
</head>
<body>
<div class="d-flex" id="wrapper">
    <!-- Sidebar -->
    <nav class="sidebar" id="sidebar">
        <div class="sidebar-brand">
            <i class="bi bi-shield-fill-check me-2"></i>
            <span>BEMS</span>
        </div>
        <div class="sidebar-user">
            <div class="sidebar-user-avatar">
                <i class="bi bi-person-fill"></i>
            </div>
            <div class="sidebar-user-info">
                <div class="fw-bold"><%= adminUser != null ? adminUser.getFullName() : "Unknown" %></div>
                <div class="small opacity-75"><%= adminUser != null ? adminUser.getRole() : "" %></div>
            </div>
        </div>
        <ul class="sidebar-nav">
            <li class="sidebar-nav-item">
                <a href="<%= request.getContextPath() %>/dashboard"
                   class="sidebar-nav-link <%= "dashboard".equals(currentPage) ? "active" : "" %>">
                    <i class="bi bi-speedometer2"></i> Dashboard
                </a>
            </li>
            <li class="sidebar-nav-item">
                <a href="<%= request.getContextPath() %>/candidates"
                   class="sidebar-nav-link <%= "candidates".equals(currentPage) ? "active" : "" %>">
                    <i class="bi bi-person-badge"></i> Candidates
                </a>
            </li>
            <li class="sidebar-nav-item">
                <a href="<%= request.getContextPath() %>/voters"
                   class="sidebar-nav-link <%= "voters".equals(currentPage) ? "active" : "" %>">
                    <i class="bi bi-people-fill"></i> Voters
                </a>
            </li>
            <li class="sidebar-nav-item">
                <a href="<%= request.getContextPath() %>/voter-verification"
                   class="sidebar-nav-link <%= "verification".equals(currentPage) ? "active" : "" %>">
                    <i class="bi bi-person-check-fill"></i> Voter Verification
                </a>
            </li>
            <li class="sidebar-nav-item">
                <a href="<%= request.getContextPath() %>/results"
                   class="sidebar-nav-link <%= "results".equals(currentPage) ? "active" : "" %>">
                    <i class="bi bi-bar-chart-fill"></i> Results
                </a>
            </li>
            <% if (adminUser != null && "ADMIN".equals(adminUser.getRole())) { %>
            <li class="sidebar-nav-item">
                <a href="<%= request.getContextPath() %>/users"
                   class="sidebar-nav-link <%= "users".equals(currentPage) ? "active" : "" %>">
                    <i class="bi bi-person-gear"></i> User Management
                </a>
            </li>
            <% } %>
            <li class="sidebar-nav-divider"></li>
            <li class="sidebar-nav-item">
                <a href="<%= request.getContextPath() %>/logout" class="sidebar-nav-link text-danger-light">
                    <i class="bi bi-box-arrow-right"></i> Logout
                </a>
            </li>
        </ul>
    </nav>
    <!-- Page Content -->
    <div class="main-content" id="page-content-wrapper">
        <!-- Top Navbar -->
        <nav class="top-navbar">
            <button class="btn btn-sm sidebar-toggle" id="sidebarToggle">
                <i class="bi bi-list fs-5"></i>
            </button>
            <div class="top-navbar-title">Barangay Election Management System</div>
            <div class="ms-auto d-flex align-items-center gap-2">
                <span class="badge bg-primary-dark"><i class="bi bi-person-fill me-1"></i><%= adminUser != null ? adminUser.getUsername() : "" %></span>
                <a href="<%= request.getContextPath() %>/logout" class="btn btn-sm btn-outline-danger">
                    <i class="bi bi-box-arrow-right"></i> Logout
                </a>
            </div>
        </nav>
        <div class="content-area">

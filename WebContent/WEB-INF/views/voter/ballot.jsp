<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page import="java.util.List" %>
<%@ page import="com.bems.model.Candidate" %>
<% request.setAttribute("pageTitle", "Cast Vote - BEMS"); %>
<jsp:include page="../common/header.jsp" />

<div class="container-fluid">
    <div class="row">
        <div class="col-md-2 sidebar p-0">
            <nav class="nav flex-column py-3">
                <a class="nav-link" href="<%= request.getContextPath() %>/voter/dashboard">Dashboard</a>
                <a class="nav-link active" href="<%= request.getContextPath() %>/voter/ballot">Cast Vote</a>
                <a class="nav-link" href="<%= request.getContextPath() %>/voter/results">View Results</a>
            </nav>
        </div>
        
        <div class="col-md-10 main-content">
            <h2 class="mb-4">Official Ballot</h2>
            
            <% if (request.getAttribute("error") != null) { %>
                <div class="alert alert-danger"><%= request.getAttribute("error") %></div>
            <% } %>
            
            <div class="alert alert-warning">
                <strong>Important:</strong> Please review your selections carefully before submitting. You can only vote once.
            </div>
            
            <form method="post" action="<%= request.getContextPath() %>/voter/cast-vote" id="ballotForm">
                <!-- Punong Barangay -->
                <div class="card mb-4">
                    <div class="card-header bg-primary text-white">
                        <h4 class="mb-0">Punong Barangay (Select 1)</h4>
                    </div>
                    <div class="card-body">
                        <div class="row">
                            <% 
                            List<Candidate> punongBarangay = (List<Candidate>) request.getAttribute("punongBarangay");
                            if (punongBarangay != null && !punongBarangay.isEmpty()) {
                                for (Candidate candidate : punongBarangay) {
                            %>
                            <div class="col-md-6 mb-3">
                                <div class="card h-100">
                                    <div class="card-body">
                                        <div class="form-check">
                                            <input class="form-check-input" type="radio" name="punongBarangay" 
                                                   id="pb<%= candidate.getCandidateId() %>" 
                                                   value="<%= candidate.getCandidateId() %>" required>
                                            <label class="form-check-label w-100" for="pb<%= candidate.getCandidateId() %>">
                                                <div class="row">
                                                    <div class="col-md-3">
                                                        <% if (candidate.getPhotoPath() != null) { %>
                                                            <img src="<%= request.getContextPath() %>/assets/uploads/<%= candidate.getPhotoPath() %>" 
                                                                 alt="Photo" class="img-fluid rounded">
                                                        <% } else { %>
                                                            <div class="bg-secondary text-white text-center p-3 rounded">No Photo</div>
                                                        <% } %>
                                                    </div>
                                                    <div class="col-md-9">
                                                        <h5><%= candidate.getName() %></h5>
                                                        <p class="mb-1"><strong>Partylist:</strong> <%= candidate.getPartylist() %></p>
                                                        <p class="mb-0"><strong>Agenda:</strong> <%= candidate.getAgenda() %></p>
                                                    </div>
                                                </div>
                                            </label>
                                        </div>
                                    </div>
                                </div>
                            </div>
                            <% 
                                }
                            }
                            %>
                        </div>
                    </div>
                </div>
                
                <!-- Kagawad -->
                <div class="card mb-4">
                    <div class="card-header bg-success text-white">
                        <h4 class="mb-0">Kagawad (Select 1 to 7)</h4>
                    </div>
                    <div class="card-body">
                        <div class="row">
                            <% 
                            List<Candidate> kagawad = (List<Candidate>) request.getAttribute("kagawad");
                            if (kagawad != null && !kagawad.isEmpty()) {
                                for (Candidate candidate : kagawad) {
                            %>
                            <div class="col-md-4 mb-3">
                                <div class="card h-100">
                                    <div class="card-body">
                                        <div class="form-check">
                                            <input class="form-check-input kagawad-checkbox" type="checkbox" name="kagawad" 
                                                   id="kg<%= candidate.getCandidateId() %>" 
                                                   value="<%= candidate.getCandidateId() %>">
                                            <label class="form-check-label w-100" for="kg<%= candidate.getCandidateId() %>">
                                                <div class="text-center">
                                                    <% if (candidate.getPhotoPath() != null) { %>
                                                        <img src="<%= request.getContextPath() %>/assets/uploads/<%= candidate.getPhotoPath() %>" 
                                                             alt="Photo" class="img-fluid rounded mb-2" style="max-height: 150px;">
                                                    <% } else { %>
                                                        <div class="bg-secondary text-white p-3 rounded mb-2">No Photo</div>
                                                    <% } %>
                                                    <h5><%= candidate.getName() %></h5>
                                                    <p class="mb-1"><small><%= candidate.getPartylist() %></small></p>
                                                    <p class="mb-0"><small><%= candidate.getAgenda() %></small></p>
                                                </div>
                                            </label>
                                        </div>
                                    </div>
                                </div>
                            </div>
                            <% 
                                }
                            }
                            %>
                        </div>
                        <div id="kagawadError" class="text-danger mt-2" style="display: none;">
                            Please select between 1 and 7 Kagawad candidates.
                        </div>
                    </div>
                </div>
                
                <!-- SK Chairperson -->
                <div class="card mb-4">
                    <div class="card-header bg-info text-white">
                        <h4 class="mb-0">SK Chairperson (Select 1)</h4>
                    </div>
                    <div class="card-body">
                        <div class="row">
                            <% 
                            List<Candidate> skChairperson = (List<Candidate>) request.getAttribute("skChairperson");
                            if (skChairperson != null && !skChairperson.isEmpty()) {
                                for (Candidate candidate : skChairperson) {
                            %>
                            <div class="col-md-6 mb-3">
                                <div class="card h-100">
                                    <div class="card-body">
                                        <div class="form-check">
                                            <input class="form-check-input" type="radio" name="skChairperson" 
                                                   id="sk<%= candidate.getCandidateId() %>" 
                                                   value="<%= candidate.getCandidateId() %>" required>
                                            <label class="form-check-label w-100" for="sk<%= candidate.getCandidateId() %>">
                                                <div class="row">
                                                    <div class="col-md-3">
                                                        <% if (candidate.getPhotoPath() != null) { %>
                                                            <img src="<%= request.getContextPath() %>/assets/uploads/<%= candidate.getPhotoPath() %>" 
                                                                 alt="Photo" class="img-fluid rounded">
                                                        <% } else { %>
                                                            <div class="bg-secondary text-white text-center p-3 rounded">No Photo</div>
                                                        <% } %>
                                                    </div>
                                                    <div class="col-md-9">
                                                        <h5><%= candidate.getName() %></h5>
                                                        <p class="mb-1"><strong>Partylist:</strong> <%= candidate.getPartylist() %></p>
                                                        <p class="mb-0"><strong>Agenda:</strong> <%= candidate.getAgenda() %></p>
                                                    </div>
                                                </div>
                                            </label>
                                        </div>
                                    </div>
                                </div>
                            </div>
                            <% 
                                }
                            }
                            %>
                        </div>
                    </div>
                </div>
                
                <div class="text-center">
                    <button type="submit" class="btn btn-primary btn-lg">Submit Vote</button>
                </div>
            </form>
        </div>
    </div>
</div>

<script>
document.getElementById('ballotForm').addEventListener('submit', function(e) {
    var kagawadCheckboxes = document.querySelectorAll('.kagawad-checkbox:checked');
    var kagawadCount = kagawadCheckboxes.length;
    
    if (kagawadCount < 1 || kagawadCount > 7) {
        e.preventDefault();
        document.getElementById('kagawadError').style.display = 'block';
        alert('Please select between 1 and 7 Kagawad candidates.');
        return false;
    }
    
    return confirm('Are you sure you want to submit your vote? This action cannot be undone.');
});

document.querySelectorAll('.kagawad-checkbox').forEach(function(checkbox) {
    checkbox.addEventListener('change', function() {
        var checkedCount = document.querySelectorAll('.kagawad-checkbox:checked').length;
        if (checkedCount > 7) {
            this.checked = false;
            alert('You can only select up to 7 Kagawad candidates.');
        }
    });
});
</script>

<jsp:include page="../common/footer.jsp" />

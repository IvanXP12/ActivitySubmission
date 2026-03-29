package com.bems.dao;

import com.bems.model.Candidate;
import com.bems.util.DatabaseConnection;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class CandidateDAO {
    
    public boolean createCandidate(Candidate candidate) {
        String sql = "INSERT INTO candidates (name, position, partylist, agenda, photo_path) VALUES (?, ?, ?, ?, ?)";
        
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            stmt.setString(1, candidate.getName());
            stmt.setString(2, candidate.getPosition());
            stmt.setString(3, candidate.getPartylist());
            stmt.setString(4, candidate.getAgenda());
            stmt.setString(5, candidate.getPhotoPath());
            
            return stmt.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }
    
    public List<Candidate> getAllCandidates() {
        List<Candidate> candidates = new ArrayList<>();
        String sql = "SELECT * FROM candidates ORDER BY position, name";
        
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {
            
            while (rs.next()) {
                candidates.add(extractCandidateFromResultSet(rs));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return candidates;
    }
    
    public List<Candidate> getCandidatesByPosition(String position) {
        List<Candidate> candidates = new ArrayList<>();
        String sql = "SELECT * FROM candidates WHERE position = ? ORDER BY name";
        
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            stmt.setString(1, position);
            ResultSet rs = stmt.executeQuery();
            
            while (rs.next()) {
                candidates.add(extractCandidateFromResultSet(rs));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return candidates;
    }
    
    public Candidate getCandidateById(int candidateId) {
        String sql = "SELECT * FROM candidates WHERE candidate_id = ?";
        
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            stmt.setInt(1, candidateId);
            ResultSet rs = stmt.executeQuery();
            
            if (rs.next()) {
                return extractCandidateFromResultSet(rs);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null;
    }
    
    public boolean updateCandidate(Candidate candidate) {
        String sql = "UPDATE candidates SET name = ?, position = ?, partylist = ?, agenda = ?, photo_path = ? WHERE candidate_id = ?";
        
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            stmt.setString(1, candidate.getName());
            stmt.setString(2, candidate.getPosition());
            stmt.setString(3, candidate.getPartylist());
            stmt.setString(4, candidate.getAgenda());
            stmt.setString(5, candidate.getPhotoPath());
            stmt.setInt(6, candidate.getCandidateId());
            
            return stmt.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }
    
    public boolean deleteCandidate(int candidateId) {
        String sql = "DELETE FROM candidates WHERE candidate_id = ?";
        
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            stmt.setInt(1, candidateId);
            return stmt.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }
    
    public int getTotalCandidates() {
        String sql = "SELECT COUNT(*) FROM candidates";
        
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {
            
            if (rs.next()) {
                return rs.getInt(1);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return 0;
    }
    
    public List<Candidate> getCandidatesWithVoteCount() {
        List<Candidate> candidates = new ArrayList<>();
        String sql = "SELECT c.*, COUNT(v.vote_id) as vote_count " +
                     "FROM candidates c " +
                     "LEFT JOIN votes v ON c.candidate_id = v.candidate_id " +
                     "GROUP BY c.candidate_id " +
                     "ORDER BY c.position, vote_count DESC, c.name";
        
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {
            
            while (rs.next()) {
                Candidate candidate = extractCandidateFromResultSet(rs);
                candidate.setVoteCount(rs.getInt("vote_count"));
                candidates.add(candidate);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return candidates;
    }
    
    private Candidate extractCandidateFromResultSet(ResultSet rs) throws SQLException {
        Candidate candidate = new Candidate();
        candidate.setCandidateId(rs.getInt("candidate_id"));
        candidate.setName(rs.getString("name"));
        candidate.setPosition(rs.getString("position"));
        candidate.setPartylist(rs.getString("partylist"));
        candidate.setAgenda(rs.getString("agenda"));
        candidate.setPhotoPath(rs.getString("photo_path"));
        candidate.setCreatedAt(rs.getTimestamp("created_at"));
        candidate.setUpdatedAt(rs.getTimestamp("updated_at"));
        return candidate;
    }
}

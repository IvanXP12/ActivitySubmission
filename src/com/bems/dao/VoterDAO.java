package com.bems.dao;

import com.bems.model.Voter;
import com.bems.util.DatabaseConnection;
import com.bems.util.PasswordUtil;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class VoterDAO {
    
    public Voter authenticate(String username, String password) {
        String sql = "SELECT * FROM voters WHERE username = ? AND status = 'approved'";
        
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            stmt.setString(1, username);
            ResultSet rs = stmt.executeQuery();
            
            if (rs.next()) {
                String hashedPassword = rs.getString("password");
                if (PasswordUtil.verifyPassword(password, hashedPassword)) {
                    return extractVoterFromResultSet(rs);
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null;
    }
    
    public boolean registerVoter(Voter voter) {
        String sql = "INSERT INTO voters (username, password, full_name, address, contact_number, " +
                     "date_of_birth, email, id_proof_path, status) VALUES (?, ?, ?, ?, ?, ?, ?, ?, 'pending')";
        
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            stmt.setString(1, voter.getUsername());
            stmt.setString(2, PasswordUtil.hashPassword(voter.getPassword()));
            stmt.setString(3, voter.getFullName());
            stmt.setString(4, voter.getAddress());
            stmt.setString(5, voter.getContactNumber());
            stmt.setDate(6, voter.getDateOfBirth());
            stmt.setString(7, voter.getEmail());
            stmt.setString(8, voter.getIdProofPath());
            
            return stmt.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }
    
    public List<Voter> getVotersByStatus(String status) {
        List<Voter> voters = new ArrayList<>();
        String sql = "SELECT * FROM voters WHERE status = ? ORDER BY created_at DESC";
        
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            stmt.setString(1, status);
            ResultSet rs = stmt.executeQuery();
            
            while (rs.next()) {
                voters.add(extractVoterFromResultSet(rs));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return voters;
    }
    
    public List<Voter> getAllVoters() {
        List<Voter> voters = new ArrayList<>();
        String sql = "SELECT * FROM voters ORDER BY created_at DESC";
        
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {
            
            while (rs.next()) {
                voters.add(extractVoterFromResultSet(rs));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return voters;
    }
    
    public Voter getVoterById(int voterId) {
        String sql = "SELECT * FROM voters WHERE voter_id = ?";
        
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            stmt.setInt(1, voterId);
            ResultSet rs = stmt.executeQuery();
            
            if (rs.next()) {
                return extractVoterFromResultSet(rs);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null;
    }
    
    public boolean updateVoterStatus(int voterId, String status) {
        String sql = "UPDATE voters SET status = ? WHERE voter_id = ?";
        
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            stmt.setString(1, status);
            stmt.setInt(2, voterId);
            
            return stmt.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }
    
    public boolean updateVoter(Voter voter) {
        String sql = "UPDATE voters SET full_name = ?, address = ?, contact_number = ?, " +
                     "date_of_birth = ?, email = ? WHERE voter_id = ?";
        
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            stmt.setString(1, voter.getFullName());
            stmt.setString(2, voter.getAddress());
            stmt.setString(3, voter.getContactNumber());
            stmt.setDate(4, voter.getDateOfBirth());
            stmt.setString(5, voter.getEmail());
            stmt.setInt(6, voter.getVoterId());
            
            return stmt.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }
    
    public boolean deleteVoter(int voterId) {
        String sql = "DELETE FROM voters WHERE voter_id = ?";
        
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            stmt.setInt(1, voterId);
            return stmt.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }
    
    public boolean markAsVoted(int voterId) {
        String sql = "UPDATE voters SET has_voted = TRUE WHERE voter_id = ?";
        
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            stmt.setInt(1, voterId);
            return stmt.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }
    
    public int getTotalVoters() {
        String sql = "SELECT COUNT(*) FROM voters WHERE status = 'approved'";
        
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
    
    public int getTotalVotesCast() {
        String sql = "SELECT COUNT(*) FROM voters WHERE has_voted = TRUE";
        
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
    
    public boolean usernameExists(String username) {
        String sql = "SELECT COUNT(*) FROM voters WHERE username = ?";
        
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            stmt.setString(1, username);
            ResultSet rs = stmt.executeQuery();
            
            if (rs.next()) {
                return rs.getInt(1) > 0;
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return false;
    }
    
    private Voter extractVoterFromResultSet(ResultSet rs) throws SQLException {
        Voter voter = new Voter();
        voter.setVoterId(rs.getInt("voter_id"));
        voter.setUsername(rs.getString("username"));
        voter.setFullName(rs.getString("full_name"));
        voter.setAddress(rs.getString("address"));
        voter.setContactNumber(rs.getString("contact_number"));
        voter.setDateOfBirth(rs.getDate("date_of_birth"));
        voter.setEmail(rs.getString("email"));
        voter.setIdProofPath(rs.getString("id_proof_path"));
        voter.setStatus(rs.getString("status"));
        voter.setHasVoted(rs.getBoolean("has_voted"));
        voter.setCreatedAt(rs.getTimestamp("created_at"));
        voter.setUpdatedAt(rs.getTimestamp("updated_at"));
        return voter;
    }
}

package com.bems.dao;

import com.bems.model.Vote;
import com.bems.util.DatabaseConnection;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class VoteDAO {
    
    public boolean castVote(Vote vote) {
        String sql = "INSERT INTO votes (voter_id, candidate_id, position) VALUES (?, ?, ?)";
        
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            stmt.setInt(1, vote.getVoterId());
            stmt.setInt(2, vote.getCandidateId());
            stmt.setString(3, vote.getPosition());
            
            return stmt.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }
    
    public boolean castMultipleVotes(List<Vote> votes) {
        Connection conn = null;
        PreparedStatement stmt = null;
        
        try {
            conn = DatabaseConnection.getConnection();
            conn.setAutoCommit(false);
            
            String sql = "INSERT INTO votes (voter_id, candidate_id, position) VALUES (?, ?, ?)";
            stmt = conn.prepareStatement(sql);
            
            for (Vote vote : votes) {
                stmt.setInt(1, vote.getVoterId());
                stmt.setInt(2, vote.getCandidateId());
                stmt.setString(3, vote.getPosition());
                stmt.addBatch();
            }
            
            stmt.executeBatch();
            conn.commit();
            return true;
            
        } catch (SQLException e) {
            e.printStackTrace();
            if (conn != null) {
                try {
                    conn.rollback();
                } catch (SQLException ex) {
                    ex.printStackTrace();
                }
            }
            return false;
        } finally {
            try {
                if (stmt != null) stmt.close();
                if (conn != null) {
                    conn.setAutoCommit(true);
                    conn.close();
                }
            } catch (SQLException e) {
                e.printStackTrace();
            }
        }
    }
    
    public boolean hasVoted(int voterId) {
        String sql = "SELECT COUNT(*) FROM votes WHERE voter_id = ?";
        
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            stmt.setInt(1, voterId);
            ResultSet rs = stmt.executeQuery();
            
            if (rs.next()) {
                return rs.getInt(1) > 0;
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return false;
    }
    
    public List<Vote> getVotesByVoter(int voterId) {
        List<Vote> votes = new ArrayList<>();
        String sql = "SELECT * FROM votes WHERE voter_id = ?";
        
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            stmt.setInt(1, voterId);
            ResultSet rs = stmt.executeQuery();
            
            while (rs.next()) {
                Vote vote = new Vote();
                vote.setVoteId(rs.getInt("vote_id"));
                vote.setVoterId(rs.getInt("voter_id"));
                vote.setCandidateId(rs.getInt("candidate_id"));
                vote.setPosition(rs.getString("position"));
                vote.setVotedAt(rs.getTimestamp("voted_at"));
                votes.add(vote);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return votes;
    }
    
    public int getVoteCountForCandidate(int candidateId) {
        String sql = "SELECT COUNT(*) FROM votes WHERE candidate_id = ?";
        
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            stmt.setInt(1, candidateId);
            ResultSet rs = stmt.executeQuery();
            
            if (rs.next()) {
                return rs.getInt(1);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return 0;
    }
}

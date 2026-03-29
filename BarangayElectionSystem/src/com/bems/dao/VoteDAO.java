package com.bems.dao;

import com.bems.util.DBConnection;

import java.sql.*;
import java.util.List;

public class VoteDAO {

    public boolean submitVotes(int voterId, List<Integer> candidateIds) {
        String sql = "INSERT INTO votes (voter_id, candidate_id) VALUES (?, ?)";
        Connection conn = null;
        try {
            conn = DBConnection.getConnection();
            conn.setAutoCommit(false);

            try (PreparedStatement ps = conn.prepareStatement(sql)) {
                for (int candidateId : candidateIds) {
                    ps.setInt(1, voterId);
                    ps.setInt(2, candidateId);
                    ps.addBatch();
                }
                ps.executeBatch();
            }

            // Mark voter as voted
            String updateVoter = "UPDATE voters SET has_voted = TRUE WHERE id = ?";
            try (PreparedStatement ps = conn.prepareStatement(updateVoter)) {
                ps.setInt(1, voterId);
                ps.executeUpdate();
            }

            conn.commit();
            return true;
        } catch (SQLException e) {
            e.printStackTrace();
            if (conn != null) {
                try { conn.rollback(); } catch (SQLException ex) { ex.printStackTrace(); }
            }
        } finally {
            DBConnection.close(conn);
        }
        return false;
    }

    public boolean hasVoted(int voterId) {
        String sql = "SELECT has_voted FROM voters WHERE id = ?";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, voterId);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) return rs.getBoolean("has_voted");
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return false;
    }

    public int getTotalVotesCast() {
        String sql = "SELECT COUNT(DISTINCT voter_id) FROM votes";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            if (rs.next()) return rs.getInt(1);
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return 0;
    }
}

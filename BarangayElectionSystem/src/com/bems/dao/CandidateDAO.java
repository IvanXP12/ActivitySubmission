package com.bems.dao;

import com.bems.model.Candidate;
import com.bems.util.DBConnection;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class CandidateDAO {

    public List<Candidate> getAllCandidates() {
        List<Candidate> list = new ArrayList<>();
        String sql = "SELECT * FROM candidates ORDER BY position, full_name";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                list.add(mapCandidate(rs));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return list;
    }

    public List<Candidate> getActiveCandidates() {
        List<Candidate> list = new ArrayList<>();
        String sql = "SELECT * FROM candidates WHERE status = 'ACTIVE' ORDER BY FIELD(position, 'Punong Barangay', 'Kagawad', 'SK Chairperson'), full_name";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                list.add(mapCandidate(rs));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return list;
    }

    public List<Candidate> getCandidatesWithVotes() {
        List<Candidate> list = new ArrayList<>();
        String sql = "SELECT c.*, COUNT(v.id) AS vote_count FROM candidates c " +
                     "LEFT JOIN votes v ON c.id = v.candidate_id " +
                     "GROUP BY c.id " +
                     "ORDER BY FIELD(c.position, 'Punong Barangay', 'Kagawad', 'SK Chairperson'), vote_count DESC";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                Candidate c = mapCandidate(rs);
                c.setVoteCount(rs.getInt("vote_count"));
                list.add(c);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return list;
    }

    public Candidate getCandidateById(int id) {
        String sql = "SELECT * FROM candidates WHERE id = ?";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, id);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) return mapCandidate(rs);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null;
    }

    public boolean addCandidate(Candidate candidate) {
        String sql = "INSERT INTO candidates (full_name, position, partylist, photo_path, status) VALUES (?, ?, ?, ?, ?)";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, candidate.getFullName());
            ps.setString(2, candidate.getPosition());
            ps.setString(3, candidate.getPartylist());
            ps.setString(4, candidate.getPhotoPath());
            ps.setString(5, candidate.getStatus());
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return false;
    }

    public boolean updateCandidate(Candidate candidate) {
        String sql = "UPDATE candidates SET full_name = ?, position = ?, partylist = ?, photo_path = ?, status = ? WHERE id = ?";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, candidate.getFullName());
            ps.setString(2, candidate.getPosition());
            ps.setString(3, candidate.getPartylist());
            ps.setString(4, candidate.getPhotoPath());
            ps.setString(5, candidate.getStatus());
            ps.setInt(6, candidate.getId());
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return false;
    }

    public boolean deleteCandidate(int id) {
        String sql = "DELETE FROM candidates WHERE id = ?";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, id);
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return false;
    }

    public int getTotalCandidates() {
        String sql = "SELECT COUNT(*) FROM candidates";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            if (rs.next()) return rs.getInt(1);
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return 0;
    }

    private Candidate mapCandidate(ResultSet rs) throws SQLException {
        Candidate c = new Candidate();
        c.setId(rs.getInt("id"));
        c.setFullName(rs.getString("full_name"));
        c.setPosition(rs.getString("position"));
        c.setPartylist(rs.getString("partylist"));
        c.setPhotoPath(rs.getString("photo_path"));
        c.setStatus(rs.getString("status"));
        c.setCreatedAt(rs.getTimestamp("created_at"));
        return c;
    }
}

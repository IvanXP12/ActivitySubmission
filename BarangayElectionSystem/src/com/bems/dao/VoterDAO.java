package com.bems.dao;

import com.bems.model.Voter;
import com.bems.util.DBConnection;
import com.bems.util.PasswordUtil;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class VoterDAO {

    public Voter authenticate(String username, String password) {
        String sql = "SELECT * FROM voters WHERE username = ? AND password = ? AND status = 'APPROVED'";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, username);
            ps.setString(2, PasswordUtil.hashPassword(password));
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return mapVoter(rs);
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null;
    }

    public String generateNextVoterId() {
        String sql = "SELECT voter_id FROM voters ORDER BY id DESC LIMIT 1";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            if (rs.next()) {
                String lastId = rs.getString("voter_id");
                int num = Integer.parseInt(lastId.substring(1));
                return String.format("V%03d", num + 1);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return "V001";
    }

    public boolean registerVoter(Voter voter) {
        String voterId = generateNextVoterId();
        voter.setVoterId(voterId);
        String sql = "INSERT INTO voters (voter_id, full_name, address, contact_number, date_of_birth, email, username, password, status, has_voted) " +
                     "VALUES (?, ?, ?, ?, ?, ?, ?, ?, 'PENDING', FALSE)";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, voter.getVoterId());
            ps.setString(2, voter.getFullName());
            ps.setString(3, voter.getAddress());
            ps.setString(4, voter.getContactNumber());
            ps.setDate(5, voter.getDateOfBirth());
            ps.setString(6, voter.getEmail());
            ps.setString(7, voter.getUsername());
            ps.setString(8, PasswordUtil.hashPassword(voter.getPassword()));
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return false;
    }

    public List<Voter> getAllVoters(String search, String status, String hasVoted) {
        List<Voter> voters = new ArrayList<>();
        StringBuilder sql = new StringBuilder("SELECT * FROM voters WHERE 1=1");
        List<Object> params = new ArrayList<>();

        if (search != null && !search.trim().isEmpty()) {
            sql.append(" AND (voter_id LIKE ? OR full_name LIKE ? OR address LIKE ? OR username LIKE ?)");
            String like = "%" + search.trim() + "%";
            params.add(like);
            params.add(like);
            params.add(like);
            params.add(like);
        }
        if (status != null && !status.trim().isEmpty() && !status.equals("ALL")) {
            sql.append(" AND status = ?");
            params.add(status.trim());
        }
        if (hasVoted != null && !hasVoted.trim().isEmpty() && !hasVoted.equals("ALL")) {
            sql.append(" AND has_voted = ?");
            params.add(hasVoted.equals("YES") ? true : false);
        }
        sql.append(" ORDER BY registered_at DESC");

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql.toString())) {
            for (int i = 0; i < params.size(); i++) {
                Object p = params.get(i);
                if (p instanceof String) ps.setString(i + 1, (String) p);
                else if (p instanceof Boolean) ps.setBoolean(i + 1, (Boolean) p);
            }
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    voters.add(mapVoter(rs));
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return voters;
    }

    public Voter getVoterById(int id) {
        String sql = "SELECT * FROM voters WHERE id = ?";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, id);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) return mapVoter(rs);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null;
    }

    public boolean updateVoterStatus(int id, String status) {
        String sql = "UPDATE voters SET status = ? WHERE id = ?";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, status);
            ps.setInt(2, id);
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return false;
    }

    public boolean updateVoter(Voter voter) {
        String sql = "UPDATE voters SET full_name = ?, address = ?, contact_number = ?, email = ?, status = ? WHERE id = ?";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, voter.getFullName());
            ps.setString(2, voter.getAddress());
            ps.setString(3, voter.getContactNumber());
            ps.setString(4, voter.getEmail());
            ps.setString(5, voter.getStatus());
            ps.setInt(6, voter.getId());
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return false;
    }

    public boolean deleteVoter(int id) {
        String sql = "DELETE FROM voters WHERE id = ?";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, id);
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return false;
    }

    public boolean markVoted(int voterId) {
        String sql = "UPDATE voters SET has_voted = TRUE WHERE id = ?";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, voterId);
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return false;
    }

    public boolean usernameExists(String username) {
        String sql = "SELECT id FROM voters WHERE username = ?";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, username);
            try (ResultSet rs = ps.executeQuery()) {
                return rs.next();
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return false;
    }

    public int getTotalVoters() {
        String sql = "SELECT COUNT(*) FROM voters";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            if (rs.next()) return rs.getInt(1);
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return 0;
    }

    public int getTotalVoted() {
        String sql = "SELECT COUNT(*) FROM voters WHERE has_voted = TRUE";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            if (rs.next()) return rs.getInt(1);
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return 0;
    }

    private Voter mapVoter(ResultSet rs) throws SQLException {
        Voter voter = new Voter();
        voter.setId(rs.getInt("id"));
        voter.setVoterId(rs.getString("voter_id"));
        voter.setFullName(rs.getString("full_name"));
        voter.setAddress(rs.getString("address"));
        voter.setContactNumber(rs.getString("contact_number"));
        voter.setDateOfBirth(rs.getDate("date_of_birth"));
        voter.setEmail(rs.getString("email"));
        voter.setUsername(rs.getString("username"));
        voter.setPassword(rs.getString("password"));
        voter.setStatus(rs.getString("status"));
        voter.setHasVoted(rs.getBoolean("has_voted"));
        voter.setRegisteredAt(rs.getTimestamp("registered_at"));
        return voter;
    }
}

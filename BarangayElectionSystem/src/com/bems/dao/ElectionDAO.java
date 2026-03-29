package com.bems.dao;

import com.bems.model.ElectionSettings;
import com.bems.util.DBConnection;

import java.sql.*;

public class ElectionDAO {

    public ElectionSettings getElectionSettings() {
        String sql = "SELECT * FROM election_settings LIMIT 1";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            if (rs.next()) {
                ElectionSettings es = new ElectionSettings();
                es.setId(rs.getInt("id"));
                es.setElectionTitle(rs.getString("election_title"));
                es.setElectionStatus(rs.getString("election_status"));
                es.setOpenedAt(rs.getTimestamp("opened_at"));
                es.setClosedAt(rs.getTimestamp("closed_at"));
                return es;
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null;
    }

    public boolean openElection() {
        String sql = "UPDATE election_settings SET election_status = 'OPEN', opened_at = NOW() WHERE id = 1";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return false;
    }

    public boolean closeElection() {
        String sql = "UPDATE election_settings SET election_status = 'CLOSED', closed_at = NOW() WHERE id = 1";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return false;
    }

    public boolean isElectionOpen() {
        ElectionSettings es = getElectionSettings();
        return es != null && "OPEN".equals(es.getElectionStatus());
    }
}

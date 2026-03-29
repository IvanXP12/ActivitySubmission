package com.bems.dao;

import com.bems.util.DatabaseConnection;

import java.sql.*;

public class ElectionSettingsDAO {
    
    public String getSettingValue(String key) {
        String sql = "SELECT setting_value FROM election_settings WHERE setting_key = ?";
        
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            stmt.setString(1, key);
            ResultSet rs = stmt.executeQuery();
            
            if (rs.next()) {
                return rs.getString("setting_value");
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null;
    }
    
    public boolean updateSetting(String key, String value) {
        String sql = "UPDATE election_settings SET setting_value = ? WHERE setting_key = ?";
        
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            stmt.setString(1, value);
            stmt.setString(2, key);
            
            return stmt.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }
    
    public boolean isVotingOpen() {
        String status = getSettingValue("voting_status");
        return "open".equalsIgnoreCase(status);
    }
    
    public boolean openVoting() {
        return updateSetting("voting_status", "open");
    }
    
    public boolean closeVoting() {
        return updateSetting("voting_status", "closed");
    }
}

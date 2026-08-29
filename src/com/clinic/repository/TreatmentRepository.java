package com.clinic.repository;

import com.clinic.model.Treatment;
import com.clinic.util.DBConnection;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class TreatmentRepository {
    
    private Connection connection;
    
    public TreatmentRepository() {
        this.connection = DBConnection.getInstance().getConnection();
    }
    
    public List<Treatment> findAll() {
        List<Treatment> treatments = new ArrayList<>();
        String sql = "SELECT * FROM treatments ORDER BY treatment_type";
        try {
            PreparedStatement stmt = connection.prepareStatement(sql);
            ResultSet rs = stmt.executeQuery();
            while (rs.next()) {
                treatments.add(new Treatment(
                    rs.getInt("treatment_id"),
                    rs.getString("treatment_type"),
                    rs.getDouble("treatment_fee"),
                    rs.getDouble("consultation_fee")
                ));
            }
        } catch (SQLException e) {
            System.err.println("Error fetching treatments: " + e.getMessage());
        }
        return treatments;
    }
    
    // ✅ ADDED THIS MISSING METHOD
    public Treatment findById(int treatmentId) {
        String sql = "SELECT * FROM treatments WHERE treatment_id = ?";
        try {
            PreparedStatement stmt = connection.prepareStatement(sql);
            stmt.setInt(1, treatmentId);
            ResultSet rs = stmt.executeQuery();
            if (rs.next()) {
                return new Treatment(
                    rs.getInt("treatment_id"),
                    rs.getString("treatment_type"),
                    rs.getDouble("treatment_fee"),
                    rs.getDouble("consultation_fee")
                );
            }
        } catch (SQLException e) {
            System.err.println("Error finding treatment: " + e.getMessage());
        }
        return null;
    }
}
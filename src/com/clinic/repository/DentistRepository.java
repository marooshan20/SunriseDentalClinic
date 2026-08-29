package com.clinic.repository;

import com.clinic.model.Dentist;
import com.clinic.util.DBConnection;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class DentistRepository {
    
    private Connection connection;
    
    public DentistRepository() {
        this.connection = DBConnection.getInstance().getConnection();
    }
    
    public List<Dentist> findAll() {
        List<Dentist> dentists = new ArrayList<>();
        String sql = "SELECT * FROM dentists ORDER BY name";
        try {
            PreparedStatement stmt = connection.prepareStatement(sql);
            ResultSet rs = stmt.executeQuery();
            while (rs.next()) {
                dentists.add(new Dentist(
                    rs.getInt("dentist_id"),
                    rs.getString("name"),
                    rs.getString("contact_number"),
                    rs.getString("specialization")
                ));
            }
        } catch (SQLException e) {
            System.err.println("Error fetching dentists: " + e.getMessage());
        }
        return dentists;
    }
    
    // ✅ ADDED THIS MISSING METHOD
    public Dentist findById(int dentistId) {
        String sql = "SELECT * FROM dentists WHERE dentist_id = ?";
        try {
            PreparedStatement stmt = connection.prepareStatement(sql);
            stmt.setInt(1, dentistId);
            ResultSet rs = stmt.executeQuery();
            if (rs.next()) {
                return new Dentist(
                    rs.getInt("dentist_id"),
                    rs.getString("name"),
                    rs.getString("contact_number"),
                    rs.getString("specialization")
                );
            }
        } catch (SQLException e) {
            System.err.println("Error finding dentist: " + e.getMessage());
        }
        return null;
    }
}
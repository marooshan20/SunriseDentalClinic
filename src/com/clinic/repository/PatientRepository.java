package com.clinic.repository;

import com.clinic.model.Patient;
import com.clinic.util.DBConnection;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class PatientRepository {
    
    private Connection connection;
    
    public PatientRepository() {
        this.connection = DBConnection.getInstance().getConnection();
    }
    
    public boolean save(Patient patient) {
        String sql = "INSERT INTO patients (name, address, contact_number) VALUES (?, ?, ?)";
        try {
            PreparedStatement stmt = connection.prepareStatement(sql, PreparedStatement.RETURN_GENERATED_KEYS);
            stmt.setString(1, patient.getName());
            stmt.setString(2, patient.getAddress());
            stmt.setString(3, patient.getContactNumber());
            int rows = stmt.executeUpdate();
            
            if (rows > 0) {
                ResultSet rs = stmt.getGeneratedKeys();
                if (rs.next()) {
                    patient.setPatientId(rs.getInt(1));
                }
                return true;
            }
        } catch (SQLException e) {
            System.err.println("Error saving patient: " + e.getMessage());
        }
        return false;
    }
    
    public Patient findById(int patientId) {
        String sql = "SELECT * FROM patients WHERE patient_id = ?";
        try {
            PreparedStatement stmt = connection.prepareStatement(sql);
            stmt.setInt(1, patientId);
            ResultSet rs = stmt.executeQuery();
            if (rs.next()) {
                return new Patient(
                    rs.getInt("patient_id"),
                    rs.getString("name"),
                    rs.getString("address"),
                    rs.getString("contact_number")
                );
            }
        } catch (SQLException e) {
            System.err.println("Error finding patient: " + e.getMessage());
        }
        return null;
    }
    
    public List<Patient> findAll() {
        List<Patient> patients = new ArrayList<>();
        String sql = "SELECT * FROM patients ORDER BY name";
        try {
            PreparedStatement stmt = connection.prepareStatement(sql);
            ResultSet rs = stmt.executeQuery();
            while (rs.next()) {
                patients.add(new Patient(
                    rs.getInt("patient_id"),
                    rs.getString("name"),
                    rs.getString("address"),
                    rs.getString("contact_number")
                ));
            }
        } catch (SQLException e) {
            System.err.println("Error fetching patients: " + e.getMessage());
        }
        return patients;
    }
}
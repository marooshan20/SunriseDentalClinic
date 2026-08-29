package com.clinic.repository;

import com.clinic.model.Appointment;
import com.clinic.util.DBConnection;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.time.LocalDate;
import java.time.LocalTime;

public class AppointmentRepository {
    
    private Connection connection;
    
    public AppointmentRepository() {
        this.connection = DBConnection.getInstance().getConnection();
    }
    
    public boolean save(Appointment appointment) {
        String sql = "INSERT INTO appointments (appointment_number, patient_id, dentist_id, treatment_id, appointment_date, appointment_time, status) VALUES (?, ?, ?, ?, ?, ?, ?)";
        try {
            PreparedStatement stmt = connection.prepareStatement(sql, PreparedStatement.RETURN_GENERATED_KEYS);
            stmt.setString(1, appointment.getAppointmentNumber());
            stmt.setInt(2, appointment.getPatientId());
            stmt.setInt(3, appointment.getDentistId());
            stmt.setInt(4, appointment.getTreatmentId());
            stmt.setDate(5, java.sql.Date.valueOf(appointment.getAppointmentDate()));
            stmt.setTime(6, java.sql.Time.valueOf(appointment.getAppointmentTime()));
            stmt.setString(7, appointment.getStatus());
            
            int rows = stmt.executeUpdate();
            if (rows > 0) {
                ResultSet rs = stmt.getGeneratedKeys();
                if (rs.next()) {
                    appointment.setAppointmentId(rs.getInt(1));
                }
                return true;
            }
        } catch (SQLException e) {
            System.err.println("Error saving appointment: " + e.getMessage());
        }
        return false;
    }
    
    public boolean existsConflict(int dentistId, LocalDate date, LocalTime time) {
        String sql = "SELECT COUNT(*) FROM appointments WHERE dentist_id = ? AND appointment_date = ? AND appointment_time = ? AND status != 'cancelled'";
        try {
            PreparedStatement stmt = connection.prepareStatement(sql);
            stmt.setInt(1, dentistId);
            stmt.setDate(2, java.sql.Date.valueOf(date));
            stmt.setTime(3, java.sql.Time.valueOf(time));
            ResultSet rs = stmt.executeQuery();
            if (rs.next()) {
                return rs.getInt(1) > 0;
            }
        } catch (SQLException e) {
            System.err.println("Error checking conflict: " + e.getMessage());
        }
        return false;
    }
    
    public String generateAppointmentNumber() {
        String sql = "SELECT COUNT(*) FROM appointments";
        try {
            PreparedStatement stmt = connection.prepareStatement(sql);
            ResultSet rs = stmt.executeQuery();
            if (rs.next()) {
                int count = rs.getInt(1) + 1;
                return "APT-" + LocalDate.now().getYear() + "-" + String.format("%04d", count);
            }
        } catch (SQLException e) {
            System.err.println("Error generating number: " + e.getMessage());
        }
        return "APT-" + LocalDate.now().getYear() + "-0001";
    }
    
    public Appointment findByNumber(String appointmentNumber) {
        String sql = "SELECT * FROM appointments WHERE appointment_number = ?";
        try {
            PreparedStatement stmt = connection.prepareStatement(sql);
            stmt.setString(1, appointmentNumber);
            ResultSet rs = stmt.executeQuery();
            if (rs.next()) {
                Appointment appointment = new Appointment();
                appointment.setAppointmentId(rs.getInt("appointment_id"));
                appointment.setAppointmentNumber(rs.getString("appointment_number"));
                appointment.setPatientId(rs.getInt("patient_id"));
                appointment.setDentistId(rs.getInt("dentist_id"));
                appointment.setTreatmentId(rs.getInt("treatment_id"));
                appointment.setAppointmentDate(rs.getDate("appointment_date").toLocalDate());
                appointment.setAppointmentTime(rs.getTime("appointment_time").toLocalTime());
                appointment.setStatus(rs.getString("status"));
                return appointment;
            }
        } catch (SQLException e) {
            System.err.println("Error finding appointment: " + e.getMessage());
        }
        return null;
    }
}
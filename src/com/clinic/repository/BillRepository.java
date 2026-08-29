package com.clinic.repository;

import com.clinic.model.Bill;
import com.clinic.util.DBConnection;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.time.LocalDate;

public class BillRepository {
    
    private Connection connection;
    
    public BillRepository() {
        this.connection = DBConnection.getInstance().getConnection();
    }
    
    public boolean save(Bill bill) {
        String sql = "INSERT INTO bills (appointment_id, consultation_fee, treatment_fee, total_amount, bill_date, status) VALUES (?, ?, ?, ?, ?, ?)";
        try {
            PreparedStatement stmt = connection.prepareStatement(sql, PreparedStatement.RETURN_GENERATED_KEYS);
            stmt.setInt(1, bill.getAppointmentId());
            stmt.setDouble(2, bill.getConsultationFee());
            stmt.setDouble(3, bill.getTreatmentFee());
            stmt.setDouble(4, bill.getTotalAmount());
            stmt.setDate(5, java.sql.Date.valueOf(bill.getBillDate()));
            stmt.setString(6, bill.getStatus());
            
            int rows = stmt.executeUpdate();
            if (rows > 0) {
                ResultSet rs = stmt.getGeneratedKeys();
                if (rs.next()) {
                    bill.setBillId(rs.getInt(1));
                }
                return true;
            }
        } catch (SQLException e) {
            System.err.println("Error saving bill: " + e.getMessage());
        }
        return false;
    }
    
    public Bill findByAppointmentId(int appointmentId) {
        String sql = "SELECT * FROM bills WHERE appointment_id = ?";
        try {
            PreparedStatement stmt = connection.prepareStatement(sql);
            stmt.setInt(1, appointmentId);
            ResultSet rs = stmt.executeQuery();
            if (rs.next()) {
                Bill bill = new Bill();
                bill.setBillId(rs.getInt("bill_id"));
                bill.setAppointmentId(rs.getInt("appointment_id"));
                bill.setConsultationFee(rs.getDouble("consultation_fee"));
                bill.setTreatmentFee(rs.getDouble("treatment_fee"));
                bill.setTotalAmount(rs.getDouble("total_amount"));
                bill.setBillDate(rs.getDate("bill_date").toLocalDate());
                bill.setStatus(rs.getString("status"));
                return bill;
            }
        } catch (SQLException e) {
            System.err.println("Error finding bill: " + e.getMessage());
        }
        return null;
    }
    
    public boolean updateStatus(int billId, String status) {
        String sql = "UPDATE bills SET status = ? WHERE bill_id = ?";
        try {
            PreparedStatement stmt = connection.prepareStatement(sql);
            stmt.setString(1, status);
            stmt.setInt(2, billId);
            return stmt.executeUpdate() > 0;
        } catch (SQLException e) {
            System.err.println("Error updating bill status: " + e.getMessage());
        }
        return false;
    }
}
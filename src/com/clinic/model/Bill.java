package com.clinic.model;

import java.time.LocalDate;

public class Bill {
    
    private int billId;
    private int appointmentId;
    private double consultationFee;
    private double treatmentFee;
    private double totalAmount;
    private LocalDate billDate;
    private String status;
    
    public Bill() {
        this.status = "pending";
        this.billDate = LocalDate.now();
    }
    
    public Bill(int billId, int appointmentId, double consultationFee, double treatmentFee, 
                double totalAmount, LocalDate billDate, String status) {
        this.billId = billId;
        this.appointmentId = appointmentId;
        this.consultationFee = consultationFee;
        this.treatmentFee = treatmentFee;
        this.totalAmount = totalAmount;
        this.billDate = billDate;
        this.status = status;
    }
    
    public int getBillId() { 
        return billId; 
    }
    
    public void setBillId(int billId) { 
        this.billId = billId; 
    }
    
    public int getAppointmentId() { 
        return appointmentId; 
    }
    
    public void setAppointmentId(int appointmentId) { 
        this.appointmentId = appointmentId; 
    }
    
    public double getConsultationFee() { 
        return consultationFee; 
    }
    
    public void setConsultationFee(double consultationFee) { 
        this.consultationFee = consultationFee; 
    }
    
    public double getTreatmentFee() { 
        return treatmentFee; 
    }
    
    public void setTreatmentFee(double treatmentFee) { 
        this.treatmentFee = treatmentFee; 
    }
    
    public double getTotalAmount() { 
        return totalAmount; 
    }
    
    public void setTotalAmount(double totalAmount) { 
        this.totalAmount = totalAmount; 
    }
    
    public LocalDate getBillDate() { 
        return billDate; 
    }
    
    public void setBillDate(LocalDate billDate) { 
        this.billDate = billDate; 
    }
    
    public String getStatus() { 
        return status; 
    }
    
    public void setStatus(String status) { 
        this.status = status; 
    }
    
    public double calculateTotal() {
        this.totalAmount = this.consultationFee + this.treatmentFee;
        return this.totalAmount;
    }
    
    @Override
    public String toString() {
        return "Bill #" + billId + " - Total: LKR " + totalAmount + " (" + status + ")";
    }
}
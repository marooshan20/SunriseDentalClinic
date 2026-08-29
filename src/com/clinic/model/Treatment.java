package com.clinic.model;

public class Treatment {
    
    private int treatmentId;
    private String treatmentType;
    private double treatmentFee;
    private double consultationFee;
    
    public Treatment() {
    }
    
    public Treatment(int treatmentId, String treatmentType, double treatmentFee, double consultationFee) {
        this.treatmentId = treatmentId;
        this.treatmentType = treatmentType;
        this.treatmentFee = treatmentFee;
        this.consultationFee = consultationFee;
    }
    
    public int getTreatmentId() { return treatmentId; }
    public void setTreatmentId(int treatmentId) { this.treatmentId = treatmentId; }
    public String getTreatmentType() { return treatmentType; }
    public void setTreatmentType(String treatmentType) { this.treatmentType = treatmentType; }
    public double getTreatmentFee() { return treatmentFee; }
    public void setTreatmentFee(double treatmentFee) { this.treatmentFee = treatmentFee; }
    public double getConsultationFee() { return consultationFee; }
    public void setConsultationFee(double consultationFee) { this.consultationFee = consultationFee; }
    
    @Override
    public String toString() {
        return treatmentType + " (LKR " + treatmentFee + ")";
    }
}
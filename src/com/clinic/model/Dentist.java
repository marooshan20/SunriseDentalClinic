package com.clinic.model;

public class Dentist {
    
    private int dentistId;
    private String name;
    private String contactNumber;
    private String specialization;
    
    public Dentist() {
    }
    
    public Dentist(int dentistId, String name, String contactNumber, String specialization) {
        this.dentistId = dentistId;
        this.name = name;
        this.contactNumber = contactNumber;
        this.specialization = specialization;
    }
    
    public int getDentistId() { return dentistId; }
    public void setDentistId(int dentistId) { this.dentistId = dentistId; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public String getContactNumber() { return contactNumber; }
    public void setContactNumber(String contactNumber) { this.contactNumber = contactNumber; }
    public String getSpecialization() { return specialization; }
    public void setSpecialization(String specialization) { this.specialization = specialization; }
    
    @Override
    public String toString() {
        return name + " (" + specialization + ")";
    }
}
package com.clinic.service;

import com.clinic.model.Appointment;
import com.clinic.model.Patient;
import com.clinic.repository.AppointmentRepository;
import com.clinic.repository.PatientRepository;

public class AppointmentService {
    
    private AppointmentRepository appointmentRepository;
    private PatientRepository patientRepository;
    
    public AppointmentService() {
        this.appointmentRepository = new AppointmentRepository();
        this.patientRepository = new PatientRepository();
    }
    
    public boolean registerAppointment(Appointment appointment, Patient patient) {
        // Validate patient
        if (patient.getName() == null || patient.getName().trim().isEmpty()) {
            System.err.println("Patient name is required");
            return false;
        }
        if (patient.getContactNumber() == null || patient.getContactNumber().trim().isEmpty()) {
            System.err.println("Contact number is required");
            return false;
        }
        
        // Save patient
        if (!patientRepository.save(patient)) {
            System.err.println("Failed to save patient");
            return false;
        }
        
        // Set patient ID in appointment
        appointment.setPatientId(patient.getPatientId());
        
        // Validate appointment
        if (appointment.getAppointmentDate() == null || appointment.getAppointmentTime() == null) {
            System.err.println("Date and time are required");
            return false;
        }
        
        // Check for conflicts
        if (appointmentRepository.existsConflict(appointment.getDentistId(), 
                appointment.getAppointmentDate(), appointment.getAppointmentTime())) {
            System.err.println("Time slot already booked");
            return false;
        }
        
        // Generate appointment number
        appointment.setAppointmentNumber(appointmentRepository.generateAppointmentNumber());
        
        // Save appointment
        return appointmentRepository.save(appointment);
    }
    
    public Appointment findByNumber(String appointmentNumber) {
        return appointmentRepository.findByNumber(appointmentNumber);
    }
}
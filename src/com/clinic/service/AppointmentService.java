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
      
        if (patient.getName() == null || patient.getName().trim().isEmpty()) {
            System.err.println("Patient name is required");
            return false;
        }
        if (patient.getContactNumber() == null || patient.getContactNumber().trim().isEmpty()) {
            System.err.println("Contact number is required");
            return false;
        }
        
        
        if (!patientRepository.save(patient)) {
            System.err.println("Failed to save patient");
            return false;
        }
        
        
        appointment.setPatientId(patient.getPatientId());
        
        
        if (appointment.getAppointmentDate() == null || appointment.getAppointmentTime() == null) {
            System.err.println("Date and time are required");
            return false;
        }
        
       
        if (appointmentRepository.existsConflict(appointment.getDentistId(), 
                appointment.getAppointmentDate(), appointment.getAppointmentTime())) {
            System.err.println("Time slot already booked");
            return false;
        }
        
        
        appointment.setAppointmentNumber(appointmentRepository.generateAppointmentNumber());
        
       
        return appointmentRepository.save(appointment);
    }
    
    public Appointment findByNumber(String appointmentNumber) {
        return appointmentRepository.findByNumber(appointmentNumber);
    }
}
package com.clinic.controller;

import com.clinic.model.Appointment;
import com.clinic.model.Patient;
import com.clinic.service.AppointmentService;

public class AppointmentController {
    
    private AppointmentService appointmentService;
    
    public AppointmentController() {
        this.appointmentService = new AppointmentService();
    }
    
    public boolean registerAppointment(Appointment appointment, Patient patient) {
        return appointmentService.registerAppointment(appointment, patient);
    }
    
    public Appointment findAppointment(String appointmentNumber) {
        return appointmentService.findByNumber(appointmentNumber);
    }
}
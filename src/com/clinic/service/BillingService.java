package com.clinic.service;

import com.clinic.model.Appointment;
import com.clinic.model.Bill;
import com.clinic.model.Treatment;
import com.clinic.repository.AppointmentRepository;
import com.clinic.repository.BillRepository;
import com.clinic.repository.TreatmentRepository;

public class BillingService {
    
    private AppointmentRepository appointmentRepository;
    private TreatmentRepository treatmentRepository;
    private BillRepository billRepository;
    
    public BillingService() {
        this.appointmentRepository = new AppointmentRepository();
        this.treatmentRepository = new TreatmentRepository();
        this.billRepository = new BillRepository();
    }
    
    public Bill generateBill(String appointmentNumber) {
        try {
            
            Appointment appointment = appointmentRepository.findByNumber(appointmentNumber);
            if (appointment == null) {
                System.err.println("Appointment not found: " + appointmentNumber);
                return null;
            }
            
            Bill existingBill = billRepository.findByAppointmentId(appointment.getAppointmentId());
            if (existingBill != null) {
                return existingBill;
            }
            
            Treatment treatment = treatmentRepository.findById(appointment.getTreatmentId());
            if (treatment == null) {
                System.err.println("Treatment not found for appointment");
                return null;
            }
            
            Bill bill = new Bill();
            bill.setAppointmentId(appointment.getAppointmentId());
            bill.setConsultationFee(treatment.getConsultationFee());
            bill.setTreatmentFee(treatment.getTreatmentFee());
            bill.calculateTotal();
            bill.setStatus("pending");
            bill.setBillDate(java.time.LocalDate.now());
            
            
            if (billRepository.save(bill)) {
                return bill;
            }
            return null;
        } catch (Exception e) {
            System.err.println("Error generating bill: " + e.getMessage());
            e.printStackTrace();
            return null;
        }
    } 
    public Bill getBillByAppointment(String appointmentNumber) {
        try {
            Appointment appointment = appointmentRepository.findByNumber(appointmentNumber);
            if (appointment == null) {
                return null;
            }
            return billRepository.findByAppointmentId(appointment.getAppointmentId());
        } catch (Exception e) {
            System.err.println("Error getting bill: " + e.getMessage());
            return null;
        }
    }
}
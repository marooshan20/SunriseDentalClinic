package com.clinic.test;

import com.clinic.model.Appointment;
import com.clinic.model.Bill;
import com.clinic.model.Patient;
import com.clinic.model.Treatment;
import com.clinic.repository.AppointmentRepository;
import com.clinic.repository.PatientRepository;
import com.clinic.repository.TreatmentRepository;
import com.clinic.service.BillingService;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.BeforeEach;
import static org.junit.jupiter.api.Assertions.*;

import java.time.LocalDate;
import java.time.LocalTime;

/**
 * JUnit Test Class for Billing System
 * Tests bill generation and total calculation
 */
public class BillingTest {

    private BillingService billingService;
    private AppointmentRepository appointmentRepository;
    private TreatmentRepository treatmentRepository;
    private PatientRepository patientRepository;

    @BeforeEach
    public void setUp() {
        billingService = new BillingService();
        appointmentRepository = new AppointmentRepository();
        treatmentRepository = new TreatmentRepository();
        patientRepository = new PatientRepository();
    }

    /**
     * Test 1: Generate bill for existing appointment
     * Expected: Bill should be generated with correct total
     */
    @Test
    public void testGenerateBillForAppointment() {
        System.out.println("Test 1: Generate Bill for Appointment");
        
        // First, register a test patient and appointment
        Patient patient = new Patient();
        patient.setName("Billing Test Patient");
        patient.setAddress("123 Billing St");
        patient.setContactNumber("0711112222");
        
        // Register patient
        patientRepository.save(patient);
        
        // Create appointment
        Appointment appointment = new Appointment();
        appointment.setPatientId(patient.getPatientId());
        appointment.setDentistId(1);
        appointment.setTreatmentId(1);
        appointment.setAppointmentDate(LocalDate.now().plusDays(6));
        appointment.setAppointmentTime(LocalTime.of(9, 30));
        appointment.setStatus("scheduled");
        appointment.setAppointmentNumber(appointmentRepository.generateAppointmentNumber());
        
        // Save appointment
        appointmentRepository.save(appointment);
        
        // Generate bill
        Bill bill = billingService.generateBill(appointment.getAppointmentNumber());
        
        assertNotNull(bill, "Bill should be generated");
        assertEquals(appointment.getAppointmentId(), bill.getAppointmentId(), "Bill should reference correct appointment");
        assertTrue(bill.getTotalAmount() > 0, "Total amount should be greater than 0");
        
        System.out.println("  ✅ Bill generated: Bill #" + bill.getBillId() + " - Total: LKR " + bill.getTotalAmount());
    }

    /**
     * Test 2: Generate bill for non-existent appointment
     * Expected: Should return null
     */
    @Test
    public void testGenerateBillForNonExistentAppointment() {
        System.out.println("Test 2: Bill for Non-Existent Appointment");
        
        Bill bill = billingService.generateBill("APT-NONEXISTENT");
        
        assertNull(bill, "Bill should be null for non-existent appointment");
        
        System.out.println("  ✅ Non-existent appointment test passed");
    }

    /**
     * Test 3: Verify bill total calculation
     * Expected: Total = consultationFee + treatmentFee
     */
    @Test
    public void testBillTotalCalculation() {
        System.out.println("Test 3: Bill Total Calculation");
        
        // Get a treatment from database
        Treatment treatment = treatmentRepository.findById(1);
        assertNotNull(treatment, "Treatment should exist");
        
        // Create a test bill
        Bill bill = new Bill();
        bill.setConsultationFee(treatment.getConsultationFee());
        bill.setTreatmentFee(treatment.getTreatmentFee());
        bill.calculateTotal();
        
        double expectedTotal = treatment.getConsultationFee() + treatment.getTreatmentFee();
        assertEquals(expectedTotal, bill.getTotalAmount(), 0.01, "Total should equal sum of fees");
        
        System.out.println("  Consultation Fee: LKR " + bill.getConsultationFee());
        System.out.println("  Treatment Fee: LKR " + bill.getTreatmentFee());
        System.out.println("  Total: LKR " + bill.getTotalAmount());
        System.out.println("  ✅ Total calculation test passed");
    }

    /**
     * Test 4: Check bill status after generation
     * Expected: Status should be "pending" by default
     */
    @Test
    public void testBillStatusDefault() {
        System.out.println("Test 4: Bill Status Default");
        
        // First, register a test appointment
        Patient patient = new Patient();
        patient.setName("Status Test Patient");
        patient.setAddress("456 Status St");
        patient.setContactNumber("0713334444");
        patientRepository.save(patient);
        
        Appointment appointment = new Appointment();
        appointment.setPatientId(patient.getPatientId());
        appointment.setDentistId(1);
        appointment.setTreatmentId(1);
        appointment.setAppointmentDate(LocalDate.now().plusDays(7));
        appointment.setAppointmentTime(LocalTime.of(14, 0));
        appointment.setStatus("scheduled");
        appointment.setAppointmentNumber(appointmentRepository.generateAppointmentNumber());
        appointmentRepository.save(appointment);
        
        // Generate bill
        Bill bill = billingService.generateBill(appointment.getAppointmentNumber());
        
        assertNotNull(bill, "Bill should be generated");
        assertEquals("pending", bill.getStatus(), "Bill status should be 'pending' by default");
        
        System.out.println("  ✅ Bill status default test passed: " + bill.getStatus());
    }

    /**
     * Test 5: Get bill by appointment number
     */
    @Test
    public void testGetBillByAppointmentNumber() {
        System.out.println("Test 5: Get Bill by Appointment Number");
        
        // First, register appointment
        Patient patient = new Patient();
        patient.setName("Get Bill Patient");
        patient.setAddress("789 Get Bill St");
        patient.setContactNumber("0715556666");
        patientRepository.save(patient);
        
        Appointment appointment = new Appointment();
        appointment.setPatientId(patient.getPatientId());
        appointment.setDentistId(1);
        appointment.setTreatmentId(1);
        appointment.setAppointmentDate(LocalDate.now().plusDays(8));
        appointment.setAppointmentTime(LocalTime.of(15, 0));
        appointment.setStatus("scheduled");
        appointment.setAppointmentNumber(appointmentRepository.generateAppointmentNumber());
        appointmentRepository.save(appointment);
        
        // Generate bill
        Bill bill = billingService.generateBill(appointment.getAppointmentNumber());
        assertNotNull(bill, "Bill should be generated");
        
        // Retrieve bill by appointment number
        Bill retrievedBill = billingService.getBillByAppointment(appointment.getAppointmentNumber());
        
        assertNotNull(retrievedBill, "Retrieved bill should not be null");
        assertEquals(bill.getBillId(), retrievedBill.getBillId(), "Bill IDs should match");
        
        System.out.println("  ✅ Get bill by appointment test passed: Bill #" + retrievedBill.getBillId());
    }
}
package com.clinic.test;

import com.clinic.model.Appointment;
import com.clinic.model.Bill;
import com.clinic.model.Patient;
import com.clinic.model.Treatment;
import com.clinic.repository.AppointmentRepository;
import com.clinic.repository.PatientRepository;
import com.clinic.repository.TreatmentRepository;
import com.clinic.service.BillingService;

import org.junit.Before;
import org.junit.Test;

import static org.junit.Assert.*;

import java.time.LocalDate;
import java.time.LocalTime;

public class BillingTest {

    private BillingService billingService;
    private AppointmentRepository appointmentRepository;
    private TreatmentRepository treatmentRepository;
    private PatientRepository patientRepository;

    @Before
    public void setUp() {
        billingService = new BillingService();
        appointmentRepository = new AppointmentRepository();
        treatmentRepository = new TreatmentRepository();
        patientRepository = new PatientRepository();
    }

    @Test
    public void testGenerateBillForAppointment() {

        System.out.println("Test 1: Generate Bill for Appointment");

        Patient patient = new Patient();
        patient.setName("Billing Test Patient");
        patient.setAddress("123 Billing St");
        patient.setContactNumber("0711112222");

        patientRepository.save(patient);

        Appointment appointment = new Appointment();
        appointment.setPatientId(patient.getPatientId());
        appointment.setDentistId(1);
        appointment.setTreatmentId(1);
        appointment.setAppointmentDate(LocalDate.now().plusDays(6));
        appointment.setAppointmentTime(LocalTime.of(9, 30));
        appointment.setStatus("scheduled");
        appointment.setAppointmentNumber(
                appointmentRepository.generateAppointmentNumber()
        );

        appointmentRepository.save(appointment);

        Bill bill = billingService.generateBill(
                appointment.getAppointmentNumber()
        );

        assertNotNull(
                "Bill should be generated for a valid appointment",
                bill
        );

        assertEquals(
                appointment.getAppointmentId(),
                bill.getAppointmentId()
        );

        assertTrue(
                "Total amount should be greater than zero",
                bill.getTotalAmount() > 0
        );

        System.out.println(
                "Bill generated successfully. Bill ID: "
                + bill.getBillId()
                + " | Total: LKR "
                + bill.getTotalAmount()
        );
    }

    @Test
    public void testGenerateBillForNonExistentAppointment() {

        System.out.println("Test 2: Bill for Non-Existent Appointment");

        Bill bill = billingService.generateBill("APT-NONEXISTENT");

        assertNull(
                "Bill should be null for a non-existent appointment",
                bill
        );

        System.out.println(
                "Non-existent appointment handled correctly."
        );
    }

    @Test
    public void testBillTotalCalculation() {

        System.out.println("Test 3: Bill Total Calculation");

        Treatment treatment = treatmentRepository.findById(1);

        assertNotNull(
                "Treatment should exist in the database",
                treatment
        );

        Bill bill = new Bill();

        bill.setConsultationFee(
                treatment.getConsultationFee()
        );

        bill.setTreatmentFee(
                treatment.getTreatmentFee()
        );

        bill.calculateTotal();

        double expectedTotal =
                treatment.getConsultationFee()
                + treatment.getTreatmentFee();

        assertEquals(
                "Total should equal consultation fee plus treatment fee",
                expectedTotal,
                bill.getTotalAmount(),
                0.01
        );

        System.out.println(
                "Consultation Fee: LKR "
                + bill.getConsultationFee()
        );

        System.out.println(
                "Treatment Fee: LKR "
                + bill.getTreatmentFee()
        );

        System.out.println(
                "Calculated Total: LKR "
                + bill.getTotalAmount()
        );

        System.out.println(
                "Bill total calculation passed."
        );
    }

    @Test
    public void testBillStatusDefault() {

        System.out.println("Test 4: Bill Status Default");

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
        appointment.setAppointmentNumber(
                appointmentRepository.generateAppointmentNumber()
        );

        appointmentRepository.save(appointment);

        Bill bill = billingService.generateBill(
                appointment.getAppointmentNumber()
        );

        assertNotNull(
                "Bill should be generated",
                bill
        );

        assertEquals(
                "Bill status should be pending by default",
                "pending",
                bill.getStatus()
        );

        System.out.println(
                "Default bill status: "
                + bill.getStatus()
        );
    }

    @Test
    public void testGetBillByAppointmentNumber() {

        System.out.println(
                "Test 5: Get Bill by Appointment Number"
        );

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
        appointment.setAppointmentNumber(
                appointmentRepository.generateAppointmentNumber()
        );

        appointmentRepository.save(appointment);

        Bill bill = billingService.generateBill(
                appointment.getAppointmentNumber()
        );

        assertNotNull(
                "Bill should be generated",
                bill
        );

        Bill retrievedBill =
                billingService.getBillByAppointment(
                        appointment.getAppointmentNumber()
                );

        assertNotNull(
                "Retrieved bill should not be null",
                retrievedBill
        );

        assertEquals(
                "Retrieved bill ID should match the original bill ID",
                bill.getBillId(),
                retrievedBill.getBillId()
        );

        System.out.println(
                "Retrieved Bill ID: "
                + retrievedBill.getBillId()
        );
    }
}
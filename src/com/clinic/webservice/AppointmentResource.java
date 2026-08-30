package com.clinic.webservice;

import com.clinic.model.Appointment;
import com.clinic.model.Patient;
import com.clinic.model.Dentist;
import com.clinic.model.Treatment;
import com.clinic.repository.AppointmentRepository;
import com.clinic.repository.PatientRepository;
import com.clinic.repository.DentistRepository;
import com.clinic.repository.TreatmentRepository;
import com.clinic.service.AppointmentService;

import javax.ws.rs.*;
import javax.ws.rs.core.MediaType;
import javax.ws.rs.core.Response;
import java.time.LocalDate;
import java.time.LocalTime;
import java.util.HashMap;
import java.util.Map;

@Path("/appointments")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
public class AppointmentResource {

    private AppointmentRepository appointmentRepository = new AppointmentRepository();
    private PatientRepository patientRepository = new PatientRepository();
    private DentistRepository dentistRepository = new DentistRepository();
    private TreatmentRepository treatmentRepository = new TreatmentRepository();
    private AppointmentService appointmentService = new AppointmentService();

    @GET
    @Path("/{number}")
    public Response getAppointment(@PathParam("number") String number) {
        try {
            Appointment appointment = appointmentRepository.findByNumber(number.toUpperCase());
            if (appointment == null) {
                return Response.status(Response.Status.NOT_FOUND)
                        .entity("{\"error\": \"Appointment not found\"}")
                        .build();
            }

            Patient patient = patientRepository.findById(appointment.getPatientId());
            Dentist dentist = dentistRepository.findById(appointment.getDentistId());
            Treatment treatment = treatmentRepository.findById(appointment.getTreatmentId());

            Map<String, Object> result = new HashMap<>();
            result.put("appointmentNumber", appointment.getAppointmentNumber());
            result.put("date", appointment.getAppointmentDate().toString());
            result.put("time", appointment.getAppointmentTime().toString());
            result.put("status", appointment.getStatus());
            result.put("patientName", patient != null ? patient.getName() : "Unknown");
            result.put("patientContact", patient != null ? patient.getContactNumber() : "Unknown");
            result.put("dentistName", dentist != null ? dentist.getName() : "Unknown");
            result.put("treatment", treatment != null ? treatment.getTreatmentType() : "Unknown");

            return Response.ok(result).build();
        } catch (Exception e) {
            return Response.status(Response.Status.INTERNAL_SERVER_ERROR)
                    .entity("{\"error\": \"" + e.getMessage() + "\"}")
                    .build();
        }
    }

    @POST
    public Response registerAppointment(Map<String, Object> request) {
        try {
            Patient patient = new Patient();
            patient.setName((String) request.get("patientName"));
            patient.setAddress((String) request.get("patientAddress"));
            patient.setContactNumber((String) request.get("patientContact"));

            Appointment appointment = new Appointment();
            int dentistId = Integer.parseInt(request.get("dentistId").toString());
            int treatmentId = Integer.parseInt(request.get("treatmentId").toString());
            appointment.setDentistId(dentistId);
            appointment.setTreatmentId(treatmentId);
            appointment.setAppointmentDate(LocalDate.parse(request.get("date").toString()));
            appointment.setAppointmentTime(LocalTime.parse(request.get("time").toString()));
            appointment.setStatus("scheduled");

            boolean success = appointmentService.registerAppointment(appointment, patient);
            if (success) {
                Map<String, Object> response = new HashMap<>();
                response.put("message", "Appointment registered successfully");
                response.put("appointmentNumber", appointment.getAppointmentNumber());
                return Response.status(Response.Status.CREATED).entity(response).build();
            } else {
                return Response.status(Response.Status.BAD_REQUEST)
                        .entity("{\"error\": \"Registration failed\"}")
                        .build();
            }
        } catch (Exception e) {
            return Response.status(Response.Status.BAD_REQUEST)
                    .entity("{\"error\": \"" + e.getMessage() + "\"}")
                    .build();
        }
    }
}
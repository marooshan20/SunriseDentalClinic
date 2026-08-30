package com.clinic.webservice;

import com.clinic.model.Bill;
import com.clinic.service.BillingService;

import javax.ws.rs.*;
import javax.ws.rs.core.MediaType;
import javax.ws.rs.core.Response;
import java.text.NumberFormat;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;

@Path("/bills")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
public class BillingResource {

    private BillingService billingService = new BillingService();

    @GET
    @Path("/{appointmentNumber}")
    public Response getBill(@PathParam("appointmentNumber") String appointmentNumber) {
        try {
            Bill bill = billingService.generateBill(appointmentNumber.toUpperCase());
            if (bill == null) {
                return Response.status(Response.Status.NOT_FOUND)
                        .entity("{\"error\": \"Bill not found\"}")
                        .build();
            }

            Map<String, Object> result = new HashMap<>();
            result.put("billId", bill.getBillId());
            result.put("appointmentId", bill.getAppointmentId());
            result.put("consultationFee", bill.getConsultationFee());
            result.put("treatmentFee", bill.getTreatmentFee());
            result.put("totalAmount", bill.getTotalAmount());
            result.put("billDate", bill.getBillDate().toString());
            result.put("status", bill.getStatus());

            return Response.ok(result).build();
        } catch (Exception e) {
            return Response.status(Response.Status.INTERNAL_SERVER_ERROR)
                    .entity("{\"error\": \"" + e.getMessage() + "\"}")
                    .build();
        }
    }

    @GET
    @Path("/{appointmentNumber}/receipt")
    @Produces(MediaType.TEXT_PLAIN)
    public Response getReceipt(@PathParam("appointmentNumber") String appointmentNumber) {
        try {
            Bill bill = billingService.generateBill(appointmentNumber.toUpperCase());
            if (bill == null) {
                return Response.status(Response.Status.NOT_FOUND)
                        .entity("Bill not found")
                        .build();
            }

            NumberFormat currencyFormat = NumberFormat.getCurrencyInstance(new Locale("en", "LK"));
            String receipt = "================================\n";
            receipt += "    SUNRISE DENTAL CLINIC\n";
            receipt += "    Patient Bill / Receipt\n";
            receipt += "================================\n\n";
            receipt += "Bill ID: #" + bill.getBillId() + "\n";
            receipt += "Date: " + bill.getBillDate() + "\n";
            receipt += "Status: " + bill.getStatus().toUpperCase() + "\n";
            receipt += "--------------------------------\n";
            receipt += "Consultation Fee: " + currencyFormat.format(bill.getConsultationFee()) + "\n";
            receipt += "Treatment Fee:   " + currencyFormat.format(bill.getTreatmentFee()) + "\n";
            receipt += "--------------------------------\n";
            receipt += "TOTAL:           " + currencyFormat.format(bill.getTotalAmount()) + "\n";
            receipt += "================================\n";
            receipt += "Thank you for choosing\n";
            receipt += "Sunrise Dental Clinic!\n";
            receipt += "================================\n";

            return Response.ok(receipt).build();
        } catch (Exception e) {
            return Response.status(Response.Status.INTERNAL_SERVER_ERROR)
                    .entity("Error: " + e.getMessage())
                    .build();
        }
    }
}
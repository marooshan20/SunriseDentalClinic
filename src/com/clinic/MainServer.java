package com.clinic;

import com.clinic.webservice.AppointmentResource;
import com.clinic.webservice.BillingResource;
import org.glassfish.jersey.grizzly2.httpserver.GrizzlyHttpServerFactory;
import org.glassfish.jersey.server.ResourceConfig;

import java.net.URI;

public class MainServer {

    public static void main(String[] args) {
        try {
            
            String baseUri = "http://localhost:8080/";

            
            ResourceConfig config = new ResourceConfig()
                    .register(AppointmentResource.class)
                    .register(BillingResource.class);

            
            GrizzlyHttpServerFactory.createHttpServer(URI.create(baseUri), config);

            
            System.out.println("Server started at " + baseUri + "api/");
            System.out.println("Available endpoints:");
            System.out.println("  GET  /api/appointments/{number}");
            System.out.println("  POST /api/appointments");
            System.out.println("  GET  /api/bills/{appointmentNumber}");
            System.out.println("  GET  /api/bills/{appointmentNumber}/receipt");
            System.out.println("Press Enter to stop the server...");

            
            System.in.read();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
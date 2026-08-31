package com.clinic;

import com.clinic.webservice.ApiResource;
import com.clinic.webservice.AppointmentResource;
import com.clinic.webservice.BillingResource;
import org.glassfish.jersey.grizzly2.httpserver.GrizzlyHttpServerFactory;
import org.glassfish.jersey.server.ResourceConfig;

import java.io.IOException;
import java.net.URI;

public class MainServer {

    private static final String BASE_URI = "http://localhost:8080/api/";

    public static void main(String[] args) {

        try {
            ResourceConfig config = new ResourceConfig();

            config.register(ApiResource.class);
            config.register(AppointmentResource.class);
            config.register(BillingResource.class);

            GrizzlyHttpServerFactory.createHttpServer(
                    URI.create(BASE_URI),
                    config
            );

            System.out.println("==============================================");
            System.out.println("SUNRISE DENTAL CLINIC - REST API");
            System.out.println("==============================================");
            System.out.println("Server started successfully.");
            System.out.println();
            System.out.println("API Base URL:");
            System.out.println(BASE_URI);
            System.out.println();
            System.out.println("Available endpoints:");
            System.out.println("GET  /api/");
            System.out.println("GET  /api/appointments/{number}");
            System.out.println("POST /api/appointments");
            System.out.println("GET  /api/bills/{appointmentNumber}");
            System.out.println("GET  /api/bills/{appointmentNumber}/receipt");
            System.out.println();
            System.out.println("Example:");
            System.out.println("http://localhost:8080/api/appointments/APT-0001");
            System.out.println();
            System.out.println("Press Enter to stop the server...");

            System.in.read();

        } catch (IOException e) {

            System.err.println("Error while running the REST server:");
            e.printStackTrace();

        } catch (Exception e) {

            System.err.println("Failed to start REST server:");
            e.printStackTrace();
        }
    }
}
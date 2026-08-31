package com.clinic.webservice;

import javax.ws.rs.GET;
import javax.ws.rs.Path;
import javax.ws.rs.Produces;
import javax.ws.rs.core.MediaType;
import javax.ws.rs.core.Response;

import java.util.HashMap;
import java.util.Map;

@Path("/")
public class ApiResource {

    @GET
    @Produces(MediaType.APPLICATION_JSON)
    public Response getApiStatus() {

        Map<String, Object> response = new HashMap<>();

        response.put("application", "Sunrise Dental Clinic REST API");
        response.put("status", "running");
        response.put("version", "1.0");
        response.put("message", "REST web service is working successfully");

        return Response.ok(response).build();
    }
}
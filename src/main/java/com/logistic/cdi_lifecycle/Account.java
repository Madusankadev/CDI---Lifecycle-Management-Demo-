package com.logistic.cdi_lifecycle;

import jakarta.annotation.PostConstruct;
import jakarta.annotation.PreDestroy;
import jakarta.enterprise.context.RequestScoped;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.core.Response;

@Path("account")
@RequestScoped
public class Account {

    private double blance;

    @PostConstruct
    public void init() {
        System.out.println("Account Instance Created");
        System.out.println("Adding Account Opening Balance...");
        this.blance = 500;
    }

    @Path("blance")
    @GET
    public Response checkBalance() {
        return Response.ok(this.blance).build();
    }

    @PreDestroy
    public void Destroy() {
        System.out.println("Account Instance Distorted");
    }

}

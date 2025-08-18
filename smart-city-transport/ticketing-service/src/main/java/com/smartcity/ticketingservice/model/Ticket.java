package com.smartcity.ticketingservice.model;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;
import java.time.Instant;

@Document
public class Ticket {
    @Id
    private String id;
    private String userId;
    private String routeId;
    private double fare;
    private String currency;
    private Instant issuedAt = Instant.now();
    private String status = "purchased";
    // getters/setters omitted for brevity
    public String getId(){return id;} public void setId(String id){this.id=id;}
    public String getUserId(){return userId;} public void setUserId(String u){this.userId=u;}
    public String getRouteId(){return routeId;} public void setRouteId(String r){this.routeId=r;}
    public double getFare(){return fare;} public void setFare(double f){this.fare=f;}
    public String getCurrency(){return currency;} public void setCurrency(String c){this.currency=c;}
    public Instant getIssuedAt(){return issuedAt;} public void setIssuedAt(Instant i){this.issuedAt=i;}
    public String getStatus(){return status;} public void setStatus(String s){this.status=s;}
}

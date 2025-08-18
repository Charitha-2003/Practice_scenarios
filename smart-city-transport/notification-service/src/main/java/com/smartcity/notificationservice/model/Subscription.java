package com.smartcity.notificationservice.model;

import jakarta.persistence.*;
import java.util.UUID;

@Entity
public class Subscription {
    @Id @GeneratedValue
    private UUID id;
    private String userId;
    private String channel; // push|sms|email
    private String routeId;
    private String stopId;
    // getters/setters
    public UUID getId(){return id;} public void setId(UUID id){this.id=id;}
    public String getUserId(){return userId;} public void setUserId(String u){this.userId=u;}
    public String getChannel(){return channel;} public void setChannel(String c){this.channel=c;}
    public String getRouteId(){return routeId;} public void setRouteId(String r){this.routeId=r;}
    public String getStopId(){return stopId;} public void setStopId(String s){this.stopId=s;}
}

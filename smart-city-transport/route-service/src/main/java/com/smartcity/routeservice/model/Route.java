package com.smartcity.routeservice.model;

import jakarta.persistence.*;
import java.util.UUID;

@Entity
public class Route {
    @Id
    @GeneratedValue
    private UUID id;
    private String name;
    @Enumerated(EnumType.STRING)
    private Mode mode;
    private boolean active;
    private String agencyId;

    public enum Mode { bus, train }

    // getters/setters omitted for brevity
    public UUID getId(){return id;}
    public void setId(UUID id){this.id=id;}
    public String getName(){return name;}
    public void setName(String n){this.name=n;}
    public Mode getMode(){return mode;}
    public void setMode(Mode m){this.mode=m;}
    public boolean isActive(){return active;}
    public void setActive(boolean a){this.active=a;}
    public String getAgencyId(){return agencyId;}
    public void setAgencyId(String a){this.agencyId=a;}
}

package com.smartcity.userservice.model;

import jakarta.persistence.*;
import java.util.UUID;

@Entity
@Table(name="users")
public class AppUser {
    @Id @GeneratedValue
    private UUID id;
    @Column(unique=true) private String email;
    @Column(unique=true) private String phone;
    private String name;
    private String password;
    private String locale = "en";
    private String tz = "Asia/Kolkata";

    // getters and setters
    public UUID getId(){return id;} public void setId(UUID id){this.id=id;}
    public String getEmail(){return email;} public void setEmail(String e){this.email=e;}
    public String getPhone(){return phone;} public void setPhone(String p){this.phone=p;}
    public String getName(){return name;} public void setName(String n){this.name=n;}
    public String getPassword(){return password;} public void setPassword(String p){this.password=p;}
    public String getLocale(){return locale;} public void setLocale(String l){this.locale=l;}
    public String getTz(){return tz;} public void setTz(String t){this.tz=t;}
}

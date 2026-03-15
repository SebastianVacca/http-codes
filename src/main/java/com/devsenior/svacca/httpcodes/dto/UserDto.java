package com.devsenior.svacca.httpcodes.dto;

import java.time.LocalDate;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonFormat.Shape;
import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class UserDto {
    @JsonIgnore
    private LocalDate hireDate;

    @JsonProperty(value = "user_name", index = 0)
    private String userName;
    private String email;

    @JsonIgnore
    private String password;
    private String name;
    @JsonFormat(shape=Shape.STRING, pattern = "dd/MM/yyyy")
    private LocalDate hireData;
    private Boolean active;
    
    public String getUserName() {
        return userName;
    }
    public LocalDate getHireData() {
        return hireData;
    }
    public void setHireData(LocalDate hireData) {
        this.hireData = hireData;
    }
    public void setUserName(String userName) {
        this.userName = userName;
    }
    public String getEmail() {
        return email;
    }
    public void setEmail(String email) {
        this.email = email;
    }
    public String getPassword() {
        return password;
    }
    public void setPassword(String password) {
        this.password = password;
    }
    public String getName() {
        return name;
    }
    public void setName(String name) {
        this.name = name;
    }
    public Boolean getActive() {
        return active;
    }
    public void setActive(Boolean active) {
        this.active = active;
    }
    @Override
    public String toString() {
        return "UserDto [hireDate=" + hireDate + ", userName=" + userName + ", email=" + email + ", password="
                + password + ", name=" + name + ", hireData=" + hireData + ", active=" + active + "]";
    }

    

}

package org.javagirlsjug.registration.members.adapter.rest.response;

import java.time.LocalDateTime;
import java.util.UUID;

public class MemberResponse {

    private UUID id;
    private String name;
    private String lastname;
    private String email;
    private String phone;
    private String gender;
    private LocalDateTime createdAt;

    public MemberResponse() {
    }

    public MemberResponse(UUID id, String name, String lastname, String email, String phone,
                          String gender, LocalDateTime createdAt) {
        this.id = id;
        this.name = name;
        this.lastname = lastname;
        this.email = email;
        this.phone = phone;
        this.gender = gender;
        this.createdAt = createdAt;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getLastname() {
        return lastname;
    }

    public void setLastname(String lastname) {
        this.lastname = lastname;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public UUID getId() {
        return id;
    }

    public void setId(UUID id) {
        this.id = id;
    }

    public void setGender(String gender) { this.gender = gender; }

    public String getGender() { return gender; }

}

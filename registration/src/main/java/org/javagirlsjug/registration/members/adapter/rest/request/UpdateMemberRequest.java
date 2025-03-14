package org.javagirlsjug.registration.members.adapter.rest.request;


public class UpdateMemberRequest {

    private String name;
    private String lastname;
    private String email;
    private String phone;
    private String gender;

    public UpdateMemberRequest() {
    }

    public UpdateMemberRequest(String name, String lastname, String email, String phone, String gender) {
        this.name = name;
        this.lastname = lastname;
        this.email = email;
        this.phone = phone;
        this.gender = gender;
    }

    public UpdateMemberRequest(String name, String lastname, String phone, String gender) {
        this.name = name;
        this.lastname = lastname;
        this.phone = phone;
        this.gender = gender;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getLastname() {
        return lastname;
    }

    public void setLastname(String lastname) {
        this.lastname = lastname;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public void setGender(String gender) { this.gender = gender; }

    public String getGender() { return gender; }
}

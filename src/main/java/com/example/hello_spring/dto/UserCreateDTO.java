package com.example.hello_spring.dto;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class UserCreateDTO {

    @NotBlank(message = "Name is mandatory")
    @JsonProperty("full_name")
    private String name;

    @NotBlank(message = "Mail is mandatory")
    @Email(message = "Email has wrong format")
    private String email;

    @JsonIgnore
    @Size(min = 6, message = "Passwords must bee at least 6 chars")
    private String password;

    @Positive(message = "Number har to be positive")
    private int memberNo;

    public UserCreateDTO() {}

    public UserCreateDTO(String name, String email, String password, int memberNo) {
        this.name = name;
        this.email = email;
        this.password = password;
        this.memberNo = memberNo;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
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

    public int getMemberNo() {
        return memberNo;
    }

    public void setMemberNo(int memberNo) {
        this.memberNo = memberNo;
    }
}

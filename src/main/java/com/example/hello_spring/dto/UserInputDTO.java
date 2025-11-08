package com.example.hello_spring.dto;

public class UserInputDTO {
    private String name;
    private int age;
    private String email;

    public UserInputDTO(String name, int age, String email) {
        this.name = name;
        this.age = age;
        this.email = email;
    }

    public String getName() {
        return name;
    }

    public int getAge() {
        return age;
    }

    public String getEmail() {
        return email;
    }
}

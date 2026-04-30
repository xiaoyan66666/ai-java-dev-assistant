package com.example.assistant.dto;

import javax.validation.constraints.Email;
import javax.validation.constraints.NotBlank;

public class UserUpdateRequest {

    @NotBlank(message = "name cannot be blank")
    private String name;

    @Email(message = "email format is invalid")
    @NotBlank(message = "email cannot be blank")
    private String email;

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
}

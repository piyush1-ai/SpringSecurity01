package com.cfs.Security2.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public class RegisterRequest {

    @NotBlank(message = "UserName is required ")
    @Size(min = 3, max = 30, message = "Username must be in 3 -30 char")
    private String username;

    @NotBlank(message = "email is required")
    @Email(message = "invalid email format")
    private String email;

    @NotBlank(message = "password is required")
    @Size(min = 5, max = 60, message = "password must be in 5-60 char ")
    private String password;

    @Size(min = 4, max = 100, message = "full name max char 100")
    private String fullName;

    public RegisterRequest(String username, String email, String password, String fullName) {
        this.email = email;
        this.fullName = fullName;
        this.password = password;
        this.username = username;
    }

    public @NotBlank(message = "email is required") @Email(message = "invalid email format") String getEmail() {
        return email;
    }

    public void setEmail(@NotBlank(message = "email is required") @Email(message = "invalid email format") String email) {
        this.email = email;
    }

    public @Size(min = 4, max = 100, message = "full name max char 100") String getFullName() {
        return fullName;
    }

    public void setFullName(@Size(min = 4, max = 100, message = "full name max char 100") String fullName) {
        this.fullName = fullName;
    }

    public @NotBlank(message = "password is required") @Size(min = 5, max = 60, message = "password must be in 5-60 char ") String getPassword() {
        return password;
    }

    public void setPassword(@NotBlank(message = "password is required") @Size(min = 5, max = 60, message = "password must be in 5-60 char ") String password) {
        this.password = password;
    }

    public @NotBlank(message = "UserName is required ") @Size(min = 3, max = 30, message = "Username must be in 3 -30 char") String getUsername() {
        return username;
    }

    public void setUsername(@NotBlank(message = "UserName is required ") @Size(min = 3, max = 30, message = "Username must be in 3 -30 char") String username) {
        this.username = username;
    }
}

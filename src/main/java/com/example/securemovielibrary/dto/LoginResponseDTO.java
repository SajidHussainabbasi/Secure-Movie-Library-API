package com.example.securemovielibrary.dto;

public class LoginResponseDTO {

    private String token;

    // --- Constructors ---
    public LoginResponseDTO() {}
    public LoginResponseDTO(String token) {
        this.token = token;
    }

    // --- Getters & Setters ---
    public String getToken() {
        return token;
    }
    public void setToken(String token) {
        this.token = token;
    }
}


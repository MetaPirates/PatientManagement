package com.example.AuthService.DTO;

public class LoginResDTO {
    private final String token;

    public String getToken() {
        return token;
    }

    public LoginResDTO(String token) {
        this.token = token;
    }
}

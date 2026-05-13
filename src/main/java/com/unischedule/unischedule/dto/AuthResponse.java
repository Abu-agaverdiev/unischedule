package com.unischedule.unischedule.dto;

public class AuthResponse {
    private String token;
    private String username;
    private String role;

    // Конструктор по умолчанию
    public AuthResponse() {}

    // Конструктор с параметрами
    public AuthResponse(String token, String username, String role) {
        this.token = token;
        this.username = username;
        this.role = role;
    }

    // Геттеры
    public String getToken() { return token; }
    public String getUsername() { return username; }
    public String getRole() { return role; }

    // Сеттеры
    public void setToken(String token) { this.token = token; }
    public void setUsername(String username) { this.username = username; }
    public void setRole(String role) { this.role = role; }
}
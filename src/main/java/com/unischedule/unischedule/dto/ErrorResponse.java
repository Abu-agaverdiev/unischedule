package com.unischedule.unischedule.dto;

public class ErrorResponse {
    private String message;
    private int status;
    private long timestamp;

    // Конструктор по умолчанию
    public ErrorResponse() {}

    // Конструктор с параметрами
    public ErrorResponse(String message, int status, long timestamp) {
        this.message = message;
        this.status = status;
        this.timestamp = timestamp;
    }

    // Геттеры
    public String getMessage() { return message; }
    public int getStatus() { return status; }
    public long getTimestamp() { return timestamp; }

    // Сеттеры
    public void setMessage(String message) { this.message = message; }
    public void setStatus(int status) { this.status = status; }
    public void setTimestamp(long timestamp) { this.timestamp = timestamp; }
}
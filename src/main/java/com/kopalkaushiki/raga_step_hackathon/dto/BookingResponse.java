package com.kopalkaushiki.raga_step_hackathon.dto;

public class BookingResponse {

    private String message;

    public BookingResponse() {
    }

    public BookingResponse(String message) {
        this.message = message;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }
}
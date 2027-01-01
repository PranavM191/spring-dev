package com.pranavCodes.demo.rest;

public class StudentErrorResponse {

    private int status;
    private String message;
    private long timeStamp;

    public StudentErrorResponse(){

    }

    public StudentErrorResponse(int status, String message, int timestamp) {
        this.status = status;
        this.message = message;
        this.timeStamp = timestamp;
    }

    public int getStatus() {
        return status;
    }

    public void setStatus(int status) {
        this.status = status;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }

    public long getTimestamp() {
        return timeStamp;
    }

    public void setTimestamp(long timestamp) {
        this.timeStamp = timestamp;
    }
}

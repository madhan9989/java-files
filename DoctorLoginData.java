package com.example.app;
public class DoctorLoginData {
    private String doctorId;
    private String password;

    // Constructor
    public DoctorLoginData(String doctorId, String password) {
        this.doctorId = doctorId;
        this.password = password;
    }

    // Getters and setters
    public String getDoctorId() {
        return doctorId;
    }

    public void setDoctorId(String doctorId) {
        this.doctorId = doctorId;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }
}

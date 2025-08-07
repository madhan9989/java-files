package com.example.app;

public class Patient {
    private String patientId;
    private String username;
    private String age;
    private String reasonForAdmit;
    private String address;
    private String gender;
    private String height;
    private String weight;
    private String patientImage;

    public Patient(String patientId, String username, String age, String reasonForAdmit,
                   String address, String gender, String height, String weight, String patientImage) {
        this.patientId = patientId;
        this.username = username;
        this.age = age;
        this.reasonForAdmit = reasonForAdmit;
        this.address = address;
        this.gender = gender;
        this.height = height;
        this.weight = weight;
        this.patientImage = patientImage;
    }

    public String getPatientId() { return patientId; }
    public String getUsername() { return username; }
    public String getAge() { return age; }
    public String getReasonForAdmit() { return reasonForAdmit; }
    public String getAddress() { return address; }
    public String getGender() { return gender; }
    public String getHeight() { return height; }
    public String getWeight() { return weight; }
    public String getPatientImage() { return patientImage; }
}

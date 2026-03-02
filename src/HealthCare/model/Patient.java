package HealthCare.model;

import java.util.ArrayList;
import java.util.List;

public class Patient {
    private String patientId;
    private String name;
    private int age;
    private String password;

    private List<String> medicalRecords;
    private List<String> appointments;

    public Patient(String patientId, String name, int age, String password) {
        this.patientId = patientId;
        this.name = name;
        this.age = age;
        this.password = password;
        this.medicalRecords = new ArrayList<>();
        this.appointments = new ArrayList<>();
    }

    public String getPatientId() { return patientId; }
    public String getName() { return name; }
    public String getPassword() { return password; }

    public void addMedicalRecord(String record) {
        medicalRecords.add(record);
    }

    public List<String> getMedicalRecords() {
        return medicalRecords;
    }

    public void addAppointment(String appointment) {
        appointments.add(appointment);
    }

    public List<String> getAppointments() {
        return appointments;
    }
}
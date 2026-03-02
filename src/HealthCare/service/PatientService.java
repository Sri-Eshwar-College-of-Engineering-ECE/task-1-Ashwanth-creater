package HealthCare.service;

import HealthCare.model.Patient;
import java.util.HashMap;
import java.util.Map;

public class PatientService {

    private Map<String, Patient> patientDatabase = new HashMap<>();

    public boolean registerPatient(Patient patient) {
        if (patientDatabase.containsKey(patient.getPatientId())) {
            return false;
        }
        patientDatabase.put(patient.getPatientId(), patient);
        return true;
    }

    public Patient login(String id, String password) {
        if (patientDatabase.containsKey(id) &&
                patientDatabase.get(id).getPassword().equals(password)) {
            return patientDatabase.get(id);
        }
        return null;
    }
}
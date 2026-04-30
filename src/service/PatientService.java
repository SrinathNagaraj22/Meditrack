package service;

import entity.Patient;
import exception.InvalidDataException;
import exception.PatientNotFoundException;
import util.Validator;

import java.util.*;

public class PatientService {

    private Map<Integer, Patient> patientMap = new HashMap<>();
    public void addPatient(Patient patient) {
        Validator.validateName(patient.getName());
        Validator.validateAge(patient.getAge());
        if (patientMap.containsKey(patient.getId())) {
            throw new InvalidDataException("Patient already exists");
        }
        patientMap.put(patient.getId(), patient);
    }
    public Patient getPatientById(int id) {
        Patient patient = patientMap.get(id);
        if (patient == null) {
            throw new PatientNotFoundException("Patient not found with ID: " + id);
        }
        return patient;
    }
    public void updatePatient(int id, String name, int age) {
        Patient patient = getPatientById(id);
        Validator.validateName(name);
        Validator.validateAge(age);
        patient.setName(name);
        patient.setAge(age);
    }
    public void removePatient(int id) {
        if (!patientMap.containsKey(id)) {
            throw new PatientNotFoundException("Patient not found");
        }
        patientMap.remove(id);
    }
    public List<Patient> searchPatient(String name) {
        List<Patient> result = new ArrayList<>();
        for (Patient p : patientMap.values()) {
            if (p.getName().equalsIgnoreCase(name)) {
                result.add(p);
            }
        }
        return result;
    }
    public List<Patient> searchPatient(int age) {
        List<Patient> result = new ArrayList<>();
        for (Patient p : patientMap.values()) {
            if (p.getAge() == age) {
                result.add(p);
            }
        }
        return result;
    }
    public List<Patient> getAllPatients() {
        return new ArrayList<>(patientMap.values());
    }
}
package service;

import entity.Doctor;
import exception.DoctorNotFoundException;
import exception.InvalidDataException;
import util.Validator;

import java.util.*;

public class DoctorService {
    private Map<Integer, Doctor> doctorMap = new HashMap<>();
    public void addDoctor(Doctor doctor) {
        Validator.validateName(doctor.getName());
        Validator.validateFee(doctor.getFee());
        if (doctorMap.containsKey(doctor.getId())) {
            throw new InvalidDataException("Doctor already exists with ID: " + doctor.getId());
        }
        doctorMap.put(doctor.getId(), doctor);
    }
    public Doctor getDoctorById(int id) {
        Doctor doctor = doctorMap.get(id);
        if (doctor == null) {
            throw new DoctorNotFoundException("Doctor not found with ID: " + id);
        }
        return doctor;
    }
    public void updateDoctor(int id, String name, double fee) {
        Doctor doctor = getDoctorById(id);
        Validator.validateName(name);
        Validator.validateFee(fee);
        doctor.setName(name);
        doctor.setFee(fee);
    }
    public void removeDoctor(int id) {
        if (!doctorMap.containsKey(id)) {
            throw new DoctorNotFoundException("Doctor not found");
        }
        doctorMap.remove(id);
    }
    public List<Doctor> searchBySpecialization(String specialization) {
        List<Doctor> result = new ArrayList<>();
        for (Doctor d : doctorMap.values()) {
            if (d.getSpecialization().equalsIgnoreCase(specialization)) {
                result.add(d);
            }
        }
        return result;
    }
    public List<Doctor> getAllDoctors() {
        return new ArrayList<>(doctorMap.values());
    }
}
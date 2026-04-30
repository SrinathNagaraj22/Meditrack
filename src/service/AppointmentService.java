package service;

import entity.*;
import enums.AppointmentStatus;
import exception.AppointmentNotFound;
import observer.PatientObserver;

import java.util.*;

public class AppointmentService {
    private Map<Integer, Appointment> appointmentMap = new HashMap<>();
    public Appointment createAppointment(int id, Doctor doctor, Patient patient) {
        Appointment appointment = new Appointment(id, doctor, patient);
        appointment.addObserver(new PatientObserver(patient.getName()));
        appointmentMap.put(id, appointment);
        return appointment;
    }
    public Appointment getAppointmentById(int id) {
        Appointment appointment = appointmentMap.get(id);
        if (appointment == null) {
            throw new AppointmentNotFound("Appointment not found");
        }
        return appointment;
    }
    public void viewAllAppointments() {
        if (appointmentMap.isEmpty()) {
            System.out.println("No appointments available");
            return;
        }
        for (Appointment a : appointmentMap.values()) {
            System.out.println("ID: " + a.getId() + " Doctor: " + a.getDoctor().getName() + " Patient: " + a.getPatient().getName() + " Status: " + a.getStatus());
        }
    }
    public void cancelAppointment(int id) {
        Appointment appointment = getAppointmentById(id);
        if (appointment.getStatus() == AppointmentStatus.Cancelled) {
            System.out.println("Appointment already cancelled");
            return;
        }
        appointment.cancel();
    }
}
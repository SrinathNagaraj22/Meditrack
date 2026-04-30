package entity;

import enums.AppointmentStatus;
import observer.Observer;
import java.util.*;

public class Appointment {

    private int id;
    private Doctor doctor;
    private Patient patient;
    private AppointmentStatus status;

    private List<Observer> observers = new ArrayList<>();
    public Appointment(int id, Doctor doctor, Patient patient) {
        this.id = id;
        this.doctor = doctor;
        this.patient = patient;
        this.status = AppointmentStatus.Confirmed;
    }
    public void addObserver(Observer observer) {
        observers.add(observer);
    }
    private void notifyObservers(String msg) {
        for (Observer o : observers) {
            o.update(msg);
        }
    }
    public void cancel() {
        this.status = AppointmentStatus.Cancelled;
        notifyObservers("Your appointment has been cancelled");
    }
    public AppointmentStatus getStatus() {
        return status;
    }
    public int getId() {
        return id;
    }
    public Doctor getDoctor() {
        return doctor;
    }

    public Patient getPatient() {
        return patient;
    }
}
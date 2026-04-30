package main;

import entity.*;
import factory.BillingFactory;
import service.*;
import Strategy.BillingStrategy;
import util.IDGenerator;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        DoctorService doctorService = new DoctorService();
        PatientService patientService = new PatientService();
        AppointmentService appointmentService = new AppointmentService();
        IDGenerator idGen = IDGenerator.getInstance();
        while (true) {
            System.out.println("\n MEDI TRACK SYSTEM");
            System.out.println("1. Add Doctor");
            System.out.println("2. Add Patient");
            System.out.println("3. Book Appointment");
            System.out.println("4. Cancel Appointment");
            System.out.println("5. Generate Bill");
            System.out.println("6. View Doctors");
            System.out.println("7. View Patients");
            System.out.println("8. View Appointments");
            System.out.println("9. Exit");
            System.out.print("Enter choice: ");
            int choice = sc.nextInt();
            try {
                switch (choice) {
                    case 1:
                        System.out.print("Enter Doctor Name: ");
                        String dName = sc.next();
                        System.out.print("Enter Specialization: ");
                        String spec = sc.next();
                        System.out.print("Enter Fee: ");
                        double fee = sc.nextDouble();
                        Doctor doctor = new Doctor(idGen.generateId(),dName,spec,fee);
                        doctorService.addDoctor(doctor);
                        System.out.println("Doctor added successfully!");
                        break;
                    case 2:
                        System.out.print("Enter Patient Name: ");
                        String pName = sc.next();
                        System.out.print("Enter Age: ");
                        int age = sc.nextInt();
                        Patient patient = new Patient(idGen.generateId(), pName, age);
                        patientService.addPatient(patient);
                        System.out.println("Patient added successfully!");
                        break;
                    case 3:
                        System.out.print("Enter Doctor ID: ");
                        int docId = sc.nextInt();
                        System.out.print("Enter Patient ID: ");
                        int patId = sc.nextInt();
                        Doctor d = doctorService.getDoctorById(docId);
                        Patient p = patientService.getPatientById(patId);
                        Appointment appt = appointmentService.createAppointment(idGen.generateId(), d, p);
                        System.out.println("Appointment booked! ID: " + appt.getId());
                        break;
                    case 4:
                        System.out.print("Enter Appointment ID: ");
                        int apptId = sc.nextInt();
                        appointmentService.cancelAppointment(apptId);
                        System.out.println("Appointment cancelled.");
                        break;
                    case 5:
                        System.out.print("Enter Doctor ID: ");
                        int doctorId = sc.nextInt();
                        System.out.print("Enter Patient ID: ");
                        int patientId = sc.nextInt();
                        Doctor billDoctor = doctorService.getDoctorById(doctorId);
                        Patient billPatient = patientService.getPatientById(patientId);
                        System.out.print("Enter Billing Type (NORMAL / PREMIUM): ");
                        String type = sc.next();
                        BillingStrategy strategy = BillingFactory.getStrategy(type);
                        Bill bill = new Bill();
                        bill.generateBill(strategy, billDoctor);
                        BillSummary summary = new BillSummary(bill.getTotal(), billPatient.getId());
                        System.out.println("Total Bill: " + summary.getTotalAmount());
                        break;
                    case 6:
                        for (Doctor doc : doctorService.getAllDoctors()) {
                            System.out.println(doc.getId() + " - " + doc.getName() + " - " + doc.getSpecialization());
                        }
                        break;
                    case 7:
                        for (Patient pat : patientService.getAllPatients()) {
                            System.out.println(pat.getId() + " - " + pat.getName() + " - Age: " + pat.getAge());
                        }
                        break;
                    case 8:
                        appointmentService.viewAllAppointments();
                        break;
                    case 9:
                        System.out.println("Thank you!!!");
                        return;
                    default:
                        System.out.println("Invalid choice!");
                }
            } catch (Exception e) {
                System.out.println("Error: " + e.getMessage());
            }
        }
    }
}
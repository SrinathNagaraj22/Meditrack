MediTrack — Clinic & Appointment Management System

MediTrack is a console-based healthcare management system built using Java.
It is used to maintain a appointment booking system between a doctor and patient
It illustrates the Core OOP: encapsulation, inheritance, polymorphism, abstraction and also necessary design patterns

Features:

Doctor Management : Add, update, delete doctors
Patient Management : Register patients , Update and delete patient records ,Search patients by name and age
Appointment Management : Create appointments , Cancel appointments,View all appointments with status (CONFIRMED / CANCELLED)
Billing System : Generate bills with tax calculation, Multiple billing strategies:

Design Patterns Used

Strategy Pattern -- used for billing calculation between normalPatient and premium patient
Factory Pattern  --Used to create billing strategies dynamically.
Singleton Pattern --Used for generating unique IDs across the system.
Observer Pattern -- Used to notify patients when appointments are cancelled.

ProjectStructure
com.airtribe.meditrack
constants ---> TaxRate
entity  -----> Patient,Person,Doctor,BillSummary,Bill,Appointment
enums   -----> AppointmentStatus
exception ---> AppointmentNotFound, InvalidDataException, PatientNotFoundException, DoctorNotFoundException
factory -----> BillingFactory
interfaces --> Payable
main      ---> Main
observer  ---> Observer, PatientObserver
service   ---> DoctorService, PatientService, AppointmentService
Strategy  ---> BillingStrategy, NormalBillingStrategy, PremiumBillingStrategy
Test      ---> TestRunner
util      ---> IDGenerator, Validator
Readme.MD

Steps to run the file
Clone the repository:
git clone <your-repo-link>
Compile:javac main/Main.java 
Run:java main.Main


Creating a PR


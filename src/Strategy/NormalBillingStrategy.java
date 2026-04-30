package Strategy;

import entity.Doctor;

public class NormalBillingStrategy implements BillingStrategy {
    public double calculate(Doctor doctor) {
        return doctor.getFee();
    }
}
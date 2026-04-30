package Strategy;

import entity.Doctor;

public class PremiumBillingStrategy implements BillingStrategy {
    public double calculate(Doctor doctor) {
        return doctor.getFee() * 0.8; // discount
    }
}


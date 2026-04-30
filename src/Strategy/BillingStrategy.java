package Strategy;

import entity.Doctor;

public interface BillingStrategy {
    double calculate(Doctor doctor);
}


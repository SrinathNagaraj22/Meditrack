package factory;

import Strategy.BillingStrategy;
import Strategy.NormalBillingStrategy;
import Strategy.PremiumBillingStrategy;

public class BillingFactory {
    public static BillingStrategy getStrategy(String type) {
        if (type == null) {
            throw new IllegalArgumentException("Billing type cannot be null");
        }
        switch (type.toUpperCase()) {
            case "PREMIUM":
                return new PremiumBillingStrategy();
            case "NORMAL":
                return new NormalBillingStrategy();
            default:
                throw new IllegalArgumentException("Invalid billing type: " + type);
        }
    }
}
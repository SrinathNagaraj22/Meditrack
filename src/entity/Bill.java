package entity;

import Strategy.BillingStrategy;
import constants.TaxRate;
import interfaces.Payable;

public class Bill implements Payable {

    private double amount;
    private double tax;
    private double total;

    public void generateBill(BillingStrategy strategy, Doctor doctor) {
        this.amount = strategy.calculate(doctor);
        this.tax = TaxRate.tax_rate;
        this.total = amount + tax;
    }
    public double getTotal() {
        return total;
    }

    @Override
    public double calculatePayment() {
        return getTotal();
    }
}
package entity;

public class BillSummary {
    private final double totalAmount;
    private final int patientId;
    public BillSummary(double totalAmount, int patientId) {
        this.totalAmount = totalAmount;
        this.patientId = patientId;
    }
    public double getTotalAmount() {
        return totalAmount;
    }
    public int getPatientId() {
        return patientId;
    }
}

package entity;

public class Doctor extends Person{

    private String specialization;
    private double fee;

    public Doctor(int id, String name, String specialization, double fee) {
        super(id, name);
        this.specialization = specialization;
        this.fee = fee;
    }
    public void setSpecialization(String specialization) {
        this.specialization = specialization;
    }
    public void setFee(double fee) {
        this.fee = fee;
    }
    public String getSpecialization() {
        return specialization;
    }
    public double getFee() {
        return fee;
    }
}

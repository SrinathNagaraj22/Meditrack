package observer;

public class PatientObserver implements Observer{
    private String name;
    public PatientObserver(String name) {
        this.name = name;
    }
    public void update(String message) {
        System.out.println("Notification to " + name + ": " + message);
    }
}

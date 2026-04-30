package entity;
/// creating a PR
public class Patient extends Person {
    private int age;
    public Patient(int id, String name, int age) {
        super(id, name);
        this.age = age;
    }
    public int getAge() {
        return age;
    }
    public void setAge(int age) {
        this.age = age;
    }
}

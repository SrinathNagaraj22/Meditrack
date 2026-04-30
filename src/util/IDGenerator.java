package util;

public class IDGenerator {
    private static IDGenerator instance;
    private int id = 1;
    private IDGenerator() {}
    public static IDGenerator getInstance() {
        if (instance == null) {
            instance = new IDGenerator();
        }
        return instance;
    }
    public int generateId() {
        return id++;
    }
}

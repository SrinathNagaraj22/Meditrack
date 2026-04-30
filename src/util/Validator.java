package util;

import exception.InvalidDataException;

public class Validator {
    public static void validateName(String name) {
        if (name == null || name.isEmpty()) {
            throw new IllegalArgumentException("Invalid name");
        }
    }
    public static void validateAge(int age) {
        if (age <= 0 || age > 120) {
            throw new InvalidDataException("Invalid age");
        }
    }
    public static void validateFee(double fee) {
        if (fee < 0) {
            throw new InvalidDataException("Fee cannot be negative");
        }
    }
}

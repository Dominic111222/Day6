package UnitTesting;

import java.util.Arrays;

public class UnitEx {

    int add(int a, int b) {
        return a + b;
    }

    int addWithArray(int[] numbers) {
        if (numbers == null) {
            throw new IllegalArgumentException("Array cannot be null");
        }
        return Arrays.stream(numbers).sum(); // cleaner
    }

    int divide(int a, int b) {
        if (b == 0) {
            throw new ArithmeticException("Cannot divide by zero");
        }
        return a / b;
    }
}
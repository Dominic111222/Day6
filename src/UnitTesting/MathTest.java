package UnitTesting;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class MathTest {

    UnitEx math;

    @BeforeEach
    void setup() {
        math = new UnitEx();
    }

    @Test
    void testAddWithArray() {
        int result = math.addWithArray(new int[] {2, 3, 4, 5});
        assertEquals(14, result);
    }

    @Test
    void testPositiveNumbers() {
        int result = math.add(2, 5);
        assertEquals(7, result);
    }

    @Test
    void testNegativeNumbers() {
        int result = math.add(-2, -5);
        assertEquals(-7, result);
    }

    @Test
    void testDivideByZero() {
        assertThrows(ArithmeticException.class, () -> {
            math.divide(25, 0);
        });
    }

    @Test
    void testNegativeAndPositive() {
        int result = math.add(-2, 5);
        assertEquals(3, result);
    }
}
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class ArithmeticOperationsTest {
    private final ArithmeticOperations operations = new ArithmeticOperations();

    @Test
    void testAdd() {
        assertEquals(15, operations.add(10, 5));
    }

    @Test
    void testSubtract() {
        assertEquals(5, operations.subtract(10, 5));
    }

    @Test
    void testMultiply() {
        assertEquals(50, operations.multiply(10, 5));
    }

    @Test
    void testDivide() {
        assertEquals(2.5, operations.divide(5, 2), 0.0001);
    }

    @Test
    void testDivideByZeroThrowsException() {
        assertThrows(ArithmeticException.class, () -> operations.divide(10, 0));
    }
}

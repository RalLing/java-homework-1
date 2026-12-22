import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class TriangleAreaTest {
    private final TriangleArea triangleArea = new TriangleArea();

    @Test
    void testValidTriangleArea() {
        assertEquals(6.0, triangleArea.calculateArea(3, 4, 5), 0.0001);
    }

    @Test
    void testNegativeSideThrowsException() {
        assertThrows(IllegalArgumentException.class, () -> triangleArea.calculateArea(-3, 4, 5));
    }

    @Test
    void testImpossibleTriangleThrowsException() {
        assertThrows(IllegalArgumentException.class, () -> triangleArea.calculateArea(1, 2, 10));
    }
}

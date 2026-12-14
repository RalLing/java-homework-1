import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class NumberComparatorTest {
    private final NumberComparator comparator = new NumberComparator();

    @Test
    void testFirstGreater() {
        assertEquals("10 > 5", comparator.compare(10, 5));
    }

    @Test
    void testSecondGreater() {
        assertEquals("3 < 8", comparator.compare(3, 8));
    }

    @Test
    void testNumbersEqual() {
        assertEquals("7 == 7", comparator.compare(7, 7));
    }
}

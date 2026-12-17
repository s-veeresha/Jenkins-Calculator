
import org.junit.Test;
import static org.junit.Assert.*;

public class CalculatorTest {

    Calculator c = new Calculator();

    @Test
    public void testAddition() {
        assertEquals(30, c.add(10, 20));
    }

    @Test
    public void testSubtraction() {
        assertEquals(10, c.subtract(20, 10));
    }

    @Test
    public void testMultiplication() {
        assertEquals(200, c.multiply(10, 20));
    }

    @Test
    public void testDivision() {
        assertEquals(2, c.divide(20, 10));
    }

    @Test
    public void testDivideByZero() {
        assertThrows(
            ArithmeticException.class,
            () -> c.divide(10, 0)
        );
    }
}

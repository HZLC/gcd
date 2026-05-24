import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class GCDTest {

    // a) Invalid input: (0, 0) pair
    @Test
    public void testInvalidInput() {
        assertThrows(IllegalArgumentException.class, () -> GCD.gcd(0, 0));
    }

    // b) Co-prime pair: gcd(13, 7) = 1
    @Test
    public void testCoPrime() {
        assertEquals(1, GCD.gcd(13, 7));
    }

    // c) (N, 1) pair: gcd(N, 1) = 1
    @Test
    public void testNAndOne() {
        assertEquals(1, GCD.gcd(100, 1));
    }

    // d) Ordinary pair: gcd(48, 18) = 6
    @Test
    public void testOrdinary() {
        assertEquals(6, GCD.gcd(48, 18));
    }
}
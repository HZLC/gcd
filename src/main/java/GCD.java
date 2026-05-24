public class GCD {

    // Record to trace each recursive call's state
    record GCDState(int m, int n, String action) {}

    public static int gcd(int m, int n) {

        // Invalid input
        if (m <= 0 || n < 0) {
            throw new IllegalArgumentException("Invalid input: m must be > 0, n must be >= 0");
        }

        GCDState state = new GCDState(m, n, m == 0 ? "base case" : "recursive call");
        System.out.println(state);

        // Base case: gcd(m, 0) = m
        if (n == 0) {
            return m;
        }

        // Recursive case: gcd(m, n) = gcd(n, m mod n)
        return gcd(n, m % n);
    }

    public static void main(String[] args) {
        System.out.println("gcd(48, 18) = " + gcd(48, 18));
        System.out.println("gcd(7, 1)   = " + gcd(7, 1));
        System.out.println("gcd(13, 7)  = " + gcd(13, 7));
    }
}
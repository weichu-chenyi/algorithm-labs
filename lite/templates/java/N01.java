import java.util.*;

public class N01 {
    static long gcd(long a, long b) {
        if (a == Long.MIN_VALUE || b == Long.MIN_VALUE)
            throw new IllegalArgumentException();
        a = Math.abs(a); b = Math.abs(b);
        while (b != 0) { long t = a % b; a = b; b = t; }
        return a;
    }
    static long lcm(long a, long b) {
        if (a == Long.MIN_VALUE || b == Long.MIN_VALUE)
            throw new IllegalArgumentException();
        if (a == 0 || b == 0) return 0;
        return Math.multiplyExact(Math.abs(a) / gcd(a, b), Math.abs(b));
    }
}

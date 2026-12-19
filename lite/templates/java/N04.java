import java.util.*;

public class N04 {
    static long normalize(long a, long mod) {
        if (mod <= 0) throw new IllegalArgumentException();
        return Math.floorMod(a, mod);
    }
    static long addMod(long a, long b, long mod) {
        a = normalize(a, mod); b = normalize(b, mod);
        return a >= mod - b ? a - (mod - b) : a + b;
    }
    static long subtractMod(long a, long b, long mod) {
        a = normalize(a, mod); b = normalize(b, mod);
        return a >= b ? a - b : mod - (b - a);
    }
    static long multiplyMod(long a, long b, long mod) {
        if (mod < 1 || mod > 3037000499L) throw new IllegalArgumentException();
        return normalize(a, mod) * normalize(b, mod) % mod;
    }
}

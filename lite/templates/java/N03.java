import java.util.*;

public class N03 {
    static long powerExact(long a, long exp) {
        if (exp < 0) throw new IllegalArgumentException();
        long answer = 1;
        while (exp > 0) {
            if ((exp & 1) != 0) answer = Math.multiplyExact(answer, a);
            exp >>>= 1;
            if (exp > 0) a = Math.multiplyExact(a, a);
        }
        return answer;
    }
    static long modPower(long a, long exp, long mod) {
        if (exp < 0 || mod < 1 || mod > 3037000499L)
            throw new IllegalArgumentException();
        a = Math.floorMod(a, mod);
        long answer = 1 % mod;
        while (exp > 0) {
            if ((exp & 1) != 0) answer = answer * a % mod;
            a = a * a % mod;
            exp >>>= 1;
        }
        return answer;
    }
}

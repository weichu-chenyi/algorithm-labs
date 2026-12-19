import java.util.*;

public class N02 {
    static int[] sieve(int n) {
        if (n < 0) throw new IllegalArgumentException();
        boolean[] composite = new boolean[n + 1];
        for (int p = 2; p <= n / p; p++) if (!composite[p])
            for (long j = (long) p * p; j <= n; j += p)
                composite[(int) j] = true;
        int count = 0;
        for (int i = 2; i <= n; i++) if (!composite[i]) count++;
        int[] primes = new int[count];
        count = 0;
        for (int i = 2; i <= n; i++) if (!composite[i]) primes[count++] = i;
        return primes;
    }
}

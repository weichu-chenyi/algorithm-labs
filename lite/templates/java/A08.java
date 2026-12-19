import java.util.*;

public class A08 {
    static int minWindowAtLeast(int[] a, long target) {
        if (target <= 0) throw new IllegalArgumentException();
        int l = 0, best = a.length + 1;
        long sum = 0;
        for (int r = 0; r < a.length; r++) {
            if (a[r] < 0) throw new IllegalArgumentException();
            sum += a[r];
            while (sum >= target) {
                best = Math.min(best, r - l + 1);
                sum -= a[l++];
            }
        }
        return best == a.length + 1 ? 0 : best;
    }
}

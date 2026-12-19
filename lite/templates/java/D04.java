import java.util.*;

public class D04 {
    static long knapsackUnbounded(int[] w, long[] v, int capacity) {
        if (capacity < 0 || w.length != v.length) throw new IllegalArgumentException();
        long[] dp = new long[capacity + 1];
        for (int i = 0; i < w.length; i++) {
            if (w[i] <= 0) throw new IllegalArgumentException();
            for (int c = w[i]; c <= capacity; c++)
                dp[c] = Math.max(dp[c], dp[c - w[i]] + v[i]);
        }
        return dp[capacity];
    }
}

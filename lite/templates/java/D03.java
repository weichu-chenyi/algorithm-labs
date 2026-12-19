import java.util.*;

public class D03 {
    static long knapsack01(int[] w, long[] v, int capacity) {
        if (capacity < 0 || w.length != v.length) throw new IllegalArgumentException();
        long[] dp = new long[capacity + 1];
        for (int i = 0; i < w.length; i++) {
            if (w[i] <= 0) throw new IllegalArgumentException();
            for (int c = capacity; c >= w[i]; c--)
                dp[c] = Math.max(dp[c], dp[c - w[i]] + v[i]);
        }
        return dp[capacity];
    }
}

import java.util.*;

public class A06 {
    static long minimizeMaxSegmentSum(int[] a, int k) {
        if (a.length == 0 || k < 1) throw new IllegalArgumentException();
        long lo = 0, hi = 0;
        for (int x : a) {
            if (x < 0) throw new IllegalArgumentException();
            lo = Math.max(lo, x);
            hi += x;
        }
        while (lo < hi) {
            long mid = lo + (hi - lo) / 2;
            if (canSplit(a, k, mid)) hi = mid;
            else lo = mid + 1;
        }
        return lo;
    }
    static boolean canSplit(int[] a, int k, long cap) {
        int parts = 1;
        long sum = 0;
        for (int x : a) {
            if (x > cap) return false;
            if (sum > cap - x) { parts++; sum = 0; }
            sum += x;
        }
        return parts <= k;
    }
}

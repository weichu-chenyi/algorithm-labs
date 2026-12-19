import java.util.*;

public class A03 {
    static void rangeAdd1D(long[] d, int l, int r, long v) {
        d[l] += v;
        d[r + 1] -= v;
    }
    static long[] restore1D(long[] d) {
        long[] a = new long[d.length - 1];
        long value = 0;
        for (int i = 0; i < a.length; i++) {
            value += d[i];
            a[i] = value;
        }
        return a;
    }
}

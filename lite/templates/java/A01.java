import java.util.*;

public class A01 {
    static long[] prefix1D(long[] a) {
        long[] p = new long[a.length + 1];
        for (int i = 0; i < a.length; i++) p[i + 1] = p[i] + a[i];
        return p;
    }
    static long rangeSum(long[] p, int l, int r) {
        return p[r + 1] - p[l];
    }
}

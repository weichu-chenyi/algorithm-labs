import java.util.*;

public class A05 {
    static int lowerBound(int[] a, int x) {
        int l = 0, r = a.length;
        while (l < r) {
            int m = l + (r - l) / 2;
            if (a[m] < x) l = m + 1;
            else r = m;
        }
        return l;
    }
    static int upperBound(int[] a, int x) {
        int l = 0, r = a.length;
        while (l < r) {
            int m = l + (r - l) / 2;
            if (a[m] <= x) l = m + 1;
            else r = m;
        }
        return l;
    }
}

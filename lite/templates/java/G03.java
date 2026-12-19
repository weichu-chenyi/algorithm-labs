import java.util.*;

public class G03 {
    static int minimumCover(long[][] input, long left, long right) {
        if (left >= right) throw new IllegalArgumentException();
        long[][] a = input.clone();
        for (long[] x : a) if (x[0] > x[1]) throw new IllegalArgumentException();
        Arrays.sort(a, Comparator.comparingLong(x -> x[0]));
        int i = 0, count = 0;
        long end = left;
        while (end < right) {
            long far = end;
            while (i < a.length && a[i][0] <= end) {
                far = Math.max(far, a[i][1]);
                i++;
            }
            if (far == end) return -1;
            end = far;
            count++;
        }
        return count;
    }
}

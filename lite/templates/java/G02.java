import java.util.*;

public class G02 {
    static long[][] mergeIntervals(long[][] input) {
        long[][] a = input.clone();
        Arrays.sort(a, Comparator.comparingLong(x -> x[0]));
        ArrayList<long[]> out = new ArrayList<>();
        for (long[] x : a) {
            if (x[0] > x[1]) throw new IllegalArgumentException();
            if (out.isEmpty() || x[0] > out.get(out.size() - 1)[1]) {
                out.add(x.clone());
            } else {
                long[] last = out.get(out.size() - 1);
                last[1] = Math.max(last[1], x[1]);
            }
        }
        return out.toArray(new long[0][]);
    }
}

import java.util.*;

public class A04 {
    static void rangeAdd2D(long[][] d, int x1, int y1,
                           int x2, int y2, long v) {
        d[x1][y1] += v;
        d[x2 + 1][y1] -= v;
        d[x1][y2 + 1] -= v;
        d[x2 + 1][y2 + 1] += v;
    }
    static long[][] restore2D(long[][] d) {
        int n = d.length - 1, m = d[0].length - 1;
        long[][] a = new long[n][m];
        for (int i = 0; i < n; i++)
            for (int j = 0; j < m; j++)
                a[i][j] = d[i][j] + (i > 0 ? a[i - 1][j] : 0)
                        + (j > 0 ? a[i][j - 1] : 0)
                        - (i > 0 && j > 0 ? a[i - 1][j - 1] : 0);
        return a;
    }
}

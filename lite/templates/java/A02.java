import java.util.*;

public class A02 {
    static long[][] prefix2D(long[][] a) {
        int n = a.length, m = n == 0 ? 0 : a[0].length;
        long[][] p = new long[n + 1][m + 1];
        for (int i = 0; i < n; i++)
            for (int j = 0; j < m; j++)
                p[i + 1][j + 1] = a[i][j] + p[i][j + 1]
                        + p[i + 1][j] - p[i][j];
        return p;
    }
    static long rectangleSum(long[][] p, int x1, int y1, int x2, int y2) {
        return p[x2 + 1][y2 + 1] - p[x1][y2 + 1]
                - p[x2 + 1][y1] + p[x1][y1];
    }
}

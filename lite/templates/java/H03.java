import java.util.*;

public class H03 {
    static int[] topological(int[][] g) {
        int n = g.length;
        int[] degree = new int[n], q = new int[n];
        for (int[] row : g) for (int v : row) degree[v]++;
        int head = 0, tail = 0;
        for (int u = 0; u < n; u++) if (degree[u] == 0) q[tail++] = u;
        while (head < tail) {
            int u = q[head++];
            for (int v : g[u]) if (--degree[v] == 0) q[tail++] = v;
        }
        return Arrays.copyOf(q, tail);
    }
}

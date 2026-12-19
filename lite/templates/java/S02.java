import java.util.*;

public class S02 {
    static int[] bfs(int[][] g, int source) {
        int[] d = new int[g.length], q = new int[g.length];
        Arrays.fill(d, -1);
        int head = 0, tail = 0;
        q[tail++] = source;
        d[source] = 0;
        while (head < tail) {
            int u = q[head++];
            for (int v : g[u]) if (d[v] < 0) {
                d[v] = d[u] + 1;
                q[tail++] = v;
            }
        }
        return d;
    }
    static int[][] gridDistances(int[][] grid, int sx, int sy) {
        int n = grid.length, m = grid[0].length;
        int[][] d = new int[n][m];
        for (int[] row : d) Arrays.fill(row, -1);
        if (grid[sx][sy] != 0) return d;
        int[] q = new int[Math.multiplyExact(n, m)];
        int[] dx = {-1, 1, 0, 0}, dy = {0, 0, -1, 1};
        int head = 0, tail = 0;
        q[tail++] = sx * m + sy;
        d[sx][sy] = 0;
        while (head < tail) {
            int u = q[head++], x = u / m, y = u % m;
            for (int k = 0; k < 4; k++) {
                int xx = x + dx[k], yy = y + dy[k];
                if (xx < 0 || xx >= n || yy < 0 || yy >= m) continue;
                if (grid[xx][yy] != 0 || d[xx][yy] >= 0) continue;
                d[xx][yy] = d[x][y] + 1;
                q[tail++] = xx * m + yy;
            }
        }
        return d;
    }
}

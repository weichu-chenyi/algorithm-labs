import java.util.*;

public class S01 {
    static void dfs(int[][] g, int start, boolean[] seen) {
        if (seen[start]) return;
        int[] stack = new int[g.length];
        int top = 0;
        stack[top++] = start;
        seen[start] = true;
        while (top > 0) {
            int u = stack[--top];
            for (int v : g[u]) if (!seen[v]) {
                seen[v] = true;
                stack[top++] = v;
            }
        }
    }
    static int[] components(int[][] g) {
        int[] id = new int[g.length], stack = new int[g.length];
        Arrays.fill(id, -1);
        int count = 0;
        for (int s = 0; s < g.length; s++) if (id[s] < 0) {
            int top = 0;
            stack[top++] = s;
            id[s] = count;
            while (top > 0) {
                int u = stack[--top];
                for (int v : g[u]) if (id[v] < 0) {
                    id[v] = count;
                    stack[top++] = v;
                }
            }
            count++;
        }
        return id;
    }
}

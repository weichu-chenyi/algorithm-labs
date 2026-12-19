import java.util.*;

public class H01 {
    static final class DSU {
        final int[] parent, size;
        int components;
        DSU(int n) {
            parent = new int[n]; size = new int[n]; components = n;
            for (int i = 0; i < n; i++) { parent[i] = i; size[i] = 1; }
        }
        int find(int x) {
            int root = x;
            while (parent[root] != root) root = parent[root];
            while (parent[x] != x) {
                int p = parent[x]; parent[x] = root; x = p;
            }
            return root;
        }
        boolean union(int a, int b) {
            a = find(a); b = find(b);
            if (a == b) return false;
            if (size[a] < size[b]) { int t = a; a = b; b = t; }
            parent[b] = a; size[a] += size[b]; components--;
            return true;
        }
        boolean connected(int a, int b) { return find(a) == find(b); }
    }
}

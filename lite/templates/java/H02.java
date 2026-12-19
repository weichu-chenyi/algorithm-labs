import java.util.*;

public class H02 {
    static final long INF = Long.MAX_VALUE / 4;
    record State(int vertex, long distance) {}
    static long[] dijkstra(int n, long[][] edges, int source) {
        int m = edges.length;
        int[] head = new int[n], to = new int[m], next = new int[m];
        long[] weight = new long[m];
        Arrays.fill(head, -1);
        for (int i = 0; i < m; i++) {
            long[] e = edges[i];
            if (e[2] < 0 || e[2] >= INF) throw new IllegalArgumentException();
            int u = Math.toIntExact(e[0]);
            to[i] = Math.toIntExact(e[1]); weight[i] = e[2];
            next[i] = head[u]; head[u] = i;
        }
        long[] dist = new long[n];
        Arrays.fill(dist, INF); dist[source] = 0;
        PriorityQueue<State> heap = new PriorityQueue<>(
                Comparator.comparingLong(State::distance));
        heap.offer(new State(source, 0));
        while (!heap.isEmpty()) {
            State cur = heap.poll();
            int u = cur.vertex();
            if (cur.distance() != dist[u]) continue;
            for (int e = head[u]; e != -1; e = next[e]) {
                if (dist[u] > INF - weight[e]) continue;
                long candidate = dist[u] + weight[e];
                if (candidate < dist[to[e]]) {
                    dist[to[e]] = candidate;
                    heap.offer(new State(to[e], candidate));
                }
            }
        }
        return dist;
    }
}

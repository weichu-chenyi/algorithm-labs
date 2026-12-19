import java.util.*;
public class G04 {
    static final long INF=Long.MAX_VALUE/4;
    record State(int vertex,long distance) {
    }
    static long[] distances(int n,long[][] edges,int source) {
        int[] head=new int[n],to=new int[edges.length],next=new int[edges.length];
        long[] weight=new long[edges.length];
        Arrays.fill(head,-1);
        for(int i=0;i<edges.length;i++) {
            long[] e=edges[i];
            if(e[2]<0||e[2]>=INF)throw new IllegalArgumentException("需要非负有限权");
            int u=Math.toIntExact(e[0]);
            to[i]=Math.toIntExact(e[1]);
            weight[i]=e[2];
            next[i]=head[u];
            head[u]=i;
        }
        long[] d=new long[n];
        Arrays.fill(d,INF);
        d[source]=0;
        PriorityQueue<State> heap=new PriorityQueue<>(Comparator.comparingLong(State::distance));
        heap.add(new State(source,0));
        while(!heap.isEmpty()) {
            State s=heap.remove();
            int u=s.vertex();
            // 同一顶点可以多次入堆，只有与当前最优距离一致的项才展开。
            if(s.distance()!=d[u])continue;
            for(int e=head[u];e!=-1;e=next[e]) {
                // 哨兵边界保护；调用者仍须保证真实有限最短路小于 INF。
                if(d[u]>INF-weight[e])continue;
                long candidate=d[u]+weight[e];
                if(candidate<d[to[e]]) {
                    d[to[e]]=candidate;
                    heap.add(new State(to[e],candidate));
                }
            }
        }
        return d;
    }
    public static void main(String[] args) throws Exception {
        System.out.println(Arrays.toString(distances(3,new long[][] {
            {
                0,1,5
            }, {
                0,2,1
            }, {
                2,1,2
            }
        },0)));
    }
}

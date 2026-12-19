import java.util.*;
public class G01 {
    static final class Graph {
        final int[] head,to,next;
        final long[] weight;
        int size;
        Graph(int n,int arcs) {
            head=new int[n];
            Arrays.fill(head,-1);
            to=new int[arcs];
            next=new int[arcs];
            weight=new long[arcs];
        }
        void add(int u,int v,long w) {
            if(size==to.length)throw new IllegalStateException("弧容量不足");
            to[size]=v;
            weight[size]=w;
            next[size]=head[u];
            head[u]=size++;
        }
    }
    public static void main(String[] args) throws Exception {
        Graph g=new Graph(2,2);
        g.add(0,1,7);
        g.add(1,0,7);
        System.out.println(g.to[g.head[0]]+" "+g.weight[g.head[0]]);
    }
}

import java.util.*;
public class G12 {
    static final long NEG=-Long.MAX_VALUE/4;
    static long[] longest(int n,long[][] edges,int source) {
        int[] head=new int[n],to=new int[edges.length],next=new int[edges.length],degree=new int[n];
        long[] w=new long[edges.length];
        Arrays.fill(head,-1);
        for(int i=0;i<edges.length;i++) {
            int u=Math.toIntExact(edges[i][0]);
            to[i]=Math.toIntExact(edges[i][1]);
            w[i]=edges[i][2];
            next[i]=head[u];
            head[u]=i;
            degree[to[i]]++;
        }
        int[] q=new int[n];
        int h=0,t=0;
        for(int i=0;i<n;i++)if(degree[i]==0)q[t++]=i;
        long[] d=new long[n];
        Arrays.fill(d,NEG);
        d[source]=0;
        while(h<t) {
            int u=q[h++];
            for(int e=head[u];e!=-1;e=next[e]) {
                int v=to[e];
                if(d[u]!=NEG)d[v]=Math.max(d[v],d[u]+w[e]);
                if(--degree[v]==0)q[t++]=v;
            }
        }
        if(t<n)throw new IllegalArgumentException("不是 DAG");
        return d;
    }
    public static void main(String[] args) throws Exception {
        System.out.println(Arrays.toString(longest(3,new long[][] {
            {
                0,1,-2
            }, {
                0,2,1
            }, {
                1,2,5
            }
        },0)));
    }
}

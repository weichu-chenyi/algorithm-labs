import java.util.*;
public class G13 {
    static int[] bfs(int[][] g,int s) {
        int[] d=new int[g.length],q=new int[g.length];
        Arrays.fill(d,-1);
        int h=0,t=0;
        q[t++]=s;
        d[s]=0;
        while(h<t) {
            int u=q[h++];
            for(int v:g[u])if(d[v]<0) {
                d[v]=d[u]+1;
                q[t++]=v;
            }
        }
        return d;
    }
    static int diameter(int[][] g) {
        if(g.length==0)return 0;
        long arcs=0;
        for(int[] row:g)arcs+=row.length;
        if(arcs!=2L*(g.length-1))throw new IllegalArgumentException("需要树的双向邻接表");
        int[] d=bfs(g,0);
        int a=0;
        for(int i=0;i<d.length;i++) {
            if(d[i]<0)throw new IllegalArgumentException("需要连通树");
            if(d[i]>d[a])a=i;
        }
        d=bfs(g,a);
        int best=0;
        for(int x:d)best=Math.max(best,x);
        return best;
    }
    public static void main(String[] args) throws Exception {
        System.out.println(diameter(new int[][] {
            {
                1
            }, {
                0,2,3
            }, {
                1
            }, {
                1
            }
        }));
    }
}

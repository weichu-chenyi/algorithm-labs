import java.util.*;
public class G10 {
    static int[] order(int[][] g) {
        int[] indegree=new int[g.length],q=new int[g.length];
        for(int[] row:g)for(int v:row)indegree[v]++;
        int h=0,t=0;
        for(int i=0;i<g.length;i++)if(indegree[i]==0)q[t++]=i;
        while(h<t) {
            int u=q[h++];
            for(int v:g[u])if(--indegree[v]==0)q[t++]=v;
        }
        return Arrays.copyOf(q,t);
    }
    public static void main(String[] args) throws Exception {
        System.out.println(Arrays.toString(order(new int[][] {
            {
                1,2
            }, {
                2
            }, {
            }
        })));
    }
}

import java.util.*;
public class D13 {
    static long[] count(int[][] g,int source,long mod) {
        if(mod<=0||mod>Long.MAX_VALUE/2)throw new IllegalArgumentException();
        int n=g.length;
        int[] degree=new int[n],q=new int[n];
        for(int[] row:g)for(int v:row)degree[v]++;
        int h=0,t=0;
        for(int i=0;i<n;i++)if(degree[i]==0)q[t++]=i;
        long[] ways=new long[n];
        ways[source]=1%mod;
        while(h<t) {
            int u=q[h++];
            for(int v:g[u]) {
                ways[v]=(ways[v]+ways[u])%mod;
                if(--degree[v]==0)q[t++]=v;
            }
        }
        if(t<n)throw new IllegalArgumentException("不是 DAG");
        return ways;
    }
    public static void main(String[] args) throws Exception {
        System.out.println(Arrays.toString(count(new int[][] {
            {
                1,2
            }, {
                2
            }, {
            }
        },0,1000000007)));
    }
}

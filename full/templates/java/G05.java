import java.util.*;
public class G05 {
    static final long INF=Long.MAX_VALUE/4;
    static long[][] distances(int n,long[][] edges) {
        long[][] d=new long[n][n];
        for(int i=0;i<n;i++) {
            Arrays.fill(d[i],INF);
            d[i][i]=0;
        }
        for(long[] e:edges) {
            int u=Math.toIntExact(e[0]),v=Math.toIntExact(e[1]);
            if(e[2]<=-INF||e[2]>=INF)throw new IllegalArgumentException();
            d[u][v]=Math.min(d[u][v],e[2]);
        }
        for(int k=0;k<n;k++)for(int i=0;i<n;i++)if(d[i][k]<INF)for(int j=0;j<n;j++)if(d[k][j]<INF) {
            long value=d[i][k]+d[k][j];
            value=Math.max(-INF,Math.min(INF,value));
            d[i][j]=Math.min(d[i][j],value);
        }
        return d;
    }
    static boolean hasNegativeCycle(long[][] d) {
        for(int i=0;i<d.length;i++)if(d[i][i]<0)return true;
        return false;
    }
    public static void main(String[] args) throws Exception {
        long[][] d=distances(3,new long[][] {
            {
                0,1,4
            }, {
                1,2,-2
            }
        });
        System.out.println(d[0][2]+" "+hasNegativeCycle(d));
    }
}

import java.util.*;
public class D12 {
    static final long INF=Long.MAX_VALUE/4;
    static long tour(long[][] w) {
        int n=w.length;
        if(n<1||n>18)throw new IllegalArgumentException();
        if(n==1)return 0;
        long[][] dp=new long[1<<n][n];
        for(long[] row:dp)Arrays.fill(row,INF);
        dp[1][0]=0;
        for(int mask=1;mask<(1<<n);mask++)for(int u=0;u<n;u++)if(dp[mask][u]<INF)for(int v=0;v<n;v++)if((mask&(1<<v))==0&&w[u][v]<INF) {
            int next=mask|(1<<v);
            dp[next][v]=Math.min(dp[next][v],dp[mask][u]+w[u][v]);
        }
        long best=INF;
        for(int u=1;u<n;u++)if(dp[(1<<n)-1][u]<INF&&w[u][0]<INF)best=Math.min(best,dp[(1<<n)-1][u]+w[u][0]);
        return best;
    }
    public static void main(String[] args) throws Exception {
        System.out.println(tour(new long[][] {
            {
                0,2,9
            }, {
                1,0,6
            }, {
                15,7,0
            }
        }));
    }
}

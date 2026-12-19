public class D10 {
    static long merge(long[] a) {
        int n=a.length;
        if(n==0)return 0;
        long[] p=new long[n+1];
        for(int i=0;i<n;i++)p[i+1]=p[i]+a[i];
        long[][] dp=new long[n][n];
        for(int len=2;len<=n;len++)for(int l=0;l+len<=n;l++) {
            int r=l+len-1;
            dp[l][r]=Long.MAX_VALUE/4;
            for(int k=l;k<r;k++)dp[l][r]=Math.min(dp[l][r],dp[l][k]+dp[k+1][r]+p[r+1]-p[l]);
        }
        return dp[0][n-1];
    }
    public static void main(String[] args) throws Exception {
        System.out.println(merge(new long[] {
            1,2,3,4
        }));
    }
}

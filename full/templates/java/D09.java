public class D09 {
    static long count(int[][] grid,long mod) {
        if(mod<=0||mod>Long.MAX_VALUE/2)throw new IllegalArgumentException();
        if(grid.length==0||grid[0].length==0)return 0;
        int m=grid[0].length;
        long[] dp=new long[m];
        dp[0]=1%mod;
        for(int[] row:grid)for(int j=0;j<m;j++) {
            if(row[j]!=0)dp[j]=0;
            else if(j>0)dp[j]=(dp[j]+dp[j-1])%mod;
        }
        return dp[m-1];
    }
    public static void main(String[] args) throws Exception {
        System.out.println(count(new int[][] {
            {
                0,0,0
            }, {
                0,1,0
            }, {
                0,0,0
            }
        },1000000007));
    }
}

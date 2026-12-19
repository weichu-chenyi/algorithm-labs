public class D14 {
    static int length(String s) {
        int n=s.length();
        if(n==0)return 0;
        int[][] dp=new int[n][n];
        for(int i=0;i<n;i++)dp[i][i]=1;
        for(int len=2;len<=n;len++)for(int l=0;l+len<=n;l++) {
            int r=l+len-1;
            dp[l][r]=s.charAt(l)==s.charAt(r)?2+(len==2?0:dp[l+1][r-1]):Math.max(dp[l+1][r],dp[l][r-1]);
        }
        return dp[0][n-1];
    }
    public static void main(String[] args) throws Exception {
        System.out.println(length("bbbab"));
    }
}

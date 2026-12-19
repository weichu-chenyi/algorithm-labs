public class D06 {
    static int quadratic(int[] a) {
        int[] dp=new int[a.length];
        int best=0;
        for(int i=0;i<a.length;i++) {
            dp[i]=1;
            for(int j=0;j<i;j++)if(a[j]<a[i])dp[i]=Math.max(dp[i],dp[j]+1);
            best=Math.max(best,dp[i]);
        }
        return best;
    }
    static int fast(int[] a) {
        int[] tails=new int[a.length];
        int len=0;
        for(int x:a) {
            int l=0,r=len;
            while(l<r) {
                int m=l+(r-l)/2;
                if(tails[m]<x)l=m+1;
                else r=m;
            }
            tails[l]=x;
            if(l==len)len++;
        }
        return len;
    }
    public static void main(String[] args) throws Exception {
        System.out.println(fast(new int[] {
            10,9,2,5,3,7,101,18
        }));
    }
}

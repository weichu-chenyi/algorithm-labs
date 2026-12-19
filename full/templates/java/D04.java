public class D04 {
    static long solve(int[] weight,long[] value,int capacity) {
        if(capacity<0||weight.length!=value.length)throw new IllegalArgumentException();
        long[] dp=new long[capacity+1];
        for(int i=0;i<weight.length;i++) {
            int w=weight[i];
            if(w<=0)throw new IllegalArgumentException();
            // 升序：允许沿用本轮 dp[c-w]，从而重复选择当前物品。
            for(int c=w;c<=capacity;c++)dp[c]=Math.max(dp[c],dp[c-w]+value[i]);
        }
        return dp[capacity];
    }
    public static void main(String[] args) throws Exception {
        System.out.println(solve(new int[] {
            2,3
        },new long[] {
            3,4
        },7));
    }
}

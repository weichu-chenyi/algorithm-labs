public class D03 {
    static long solve(int[] weight,long[] value,int capacity) {
        if(capacity<0||weight.length!=value.length)throw new IllegalArgumentException();
        long[] dp=new long[capacity+1];
        for(int i=0;i<weight.length;i++) {
            int w=weight[i];
            if(w<=0)throw new IllegalArgumentException();
            // 倒序：dp[c-w] 仍是上一轮状态，同一物品不会取第二次。
            for(int c=capacity;c>=w;c--)dp[c]=Math.max(dp[c],dp[c-w]+value[i]);
        }
        return dp[capacity];
    }
    public static void main(String[] args) throws Exception {
        System.out.println(solve(new int[] {
            2,3,4
        },new long[] {
            3,4,5
        },5));
    }
}

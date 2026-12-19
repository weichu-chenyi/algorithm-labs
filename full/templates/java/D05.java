public class D05 {
    static long solve(int[] weight,long[] value,int[] count,int capacity) {
        if(capacity<0||weight.length!=value.length||weight.length!=count.length)throw new IllegalArgumentException();
        long[] dp=new long[capacity+1];
        for(int i=0;i<weight.length;i++) {
            if(weight[i]<=0||count[i]<0)throw new IllegalArgumentException();
            long left=Math.min(count[i],capacity/weight[i]);
            for(long power=1;left>0;power*=2) {
                int take=(int)Math.min(power,left);
                left-=take;
                int w=take*weight[i];
                long v=Math.multiplyExact(value[i],take);
                for(int c=capacity;c>=w;c--)dp[c]=Math.max(dp[c],dp[c-w]+v);
            }
        }
        return dp[capacity];
    }
    public static void main(String[] args) throws Exception {
        System.out.println(solve(new int[] {
            2
        },new long[] {
            3
        },new int[] {
            3
        },8));
    }
}

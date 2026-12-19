public class D02 {
    static long maxSum(long[] a) {
        if(a.length==0)throw new IllegalArgumentException();
        long end=a[0],best=a[0];
        for(int i=1;i<a.length;i++) {
            end=Math.max(a[i],end+a[i]);
            best=Math.max(best,end);
        }
        return best;
    }
    public static void main(String[] args) throws Exception {
        System.out.println(maxSum(new long[] {
            -2,1,-3,4,-1,2,1,-5,4
        }));
    }
}

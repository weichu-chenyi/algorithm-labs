public class A02 {
    static long[] prefix(long[] a) {
        long[] p = new long[a.length+1];
        for (int i=0;i<a.length;i++) p[i+1]=p[i]+a[i];
        return p;
    }
    static long sum(long[] p,int l,int r) {
        return p[r]-p[l];
    }
    public static void main(String[] args) throws Exception {
        System.out.println(sum(prefix(new long[] {
            2,-3,5
        }),1,3));
    }
}

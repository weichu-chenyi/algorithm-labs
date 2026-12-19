import java.util.*;
public class A03 {
    static void add(long[] d,int l,int r,long v) {
        d[l]+=v;
        d[r]-=v;
    }
    static long[] restore(long[] d) {
        long[] a=new long[d.length-1];
        long x=0;
        for(int i=0;i<a.length;i++) {
            x+=d[i];
            a[i]=x;
        }
        return a;
    }
    public static void main(String[] args) throws Exception {
        long[] d=new long[4];
        add(d,0,2,3);
        add(d,1,3,-1);
        System.out.println(Arrays.toString(restore(d)));
    }
}

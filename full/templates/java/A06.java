import java.util.*;
public class A06 {
    static int[] pair(int[] a,long target) {
        int l=0,r=a.length-1;
        while(l<r) {
            long s=(long)a[l]+a[r];
            if(s==target)return new int[] {
                l,r
            };
            if(s<target)l++;
            else r--;
        }
        return new int[] {
            -1,-1
        };
    }
    public static void main(String[] args) throws Exception {
        System.out.println(Arrays.toString(pair(new int[] {
            1,2,4,7
        },9)));
    }
}

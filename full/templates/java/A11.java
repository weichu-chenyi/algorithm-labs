import java.util.*;
public class A11 {
    static int[] ranks(int[] a) {
        int[] b=a.clone();
        Arrays.sort(b);
        int n=0;
        for(int x:b)if(n==0||x!=b[n-1])b[n++]=x;
        int[] ans=new int[a.length];
        for(int i=0;i<a.length;i++) {
            int l=0,r=n;
            while(l<r) {
                int m=l+(r-l)/2;
                if(b[m]<a[i])l=m+1;
                else r=m;
            }
            ans[i]=l;
        }
        return ans;
    }
    public static void main(String[] args) throws Exception {
        System.out.println(Arrays.toString(ranks(new int[] {
            100,-5,100,7
        })));
    }
}

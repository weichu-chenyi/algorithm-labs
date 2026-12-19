import java.util.*;
public class R06 {
    static int[] maxWindow(int[] a,int k) {
        if(k<1||k>a.length)throw new IllegalArgumentException();
        int[] q=new int[a.length],ans=new int[a.length-k+1];
        int h=0,t=0;
        for(int i=0;i<a.length;i++) {
            while(h<t&&q[h]<=i-k)h++;
            while(h<t&&a[q[t-1]]<=a[i])t--;
            q[t++]=i;
            if(i>=k-1)ans[i-k+1]=a[q[h]];
        }
        return ans;
    }
    public static void main(String[] args) throws Exception {
        System.out.println(Arrays.toString(maxWindow(new int[] {
            1,3,-1,-3,5,3,6,7
        },3)));
    }
}

import java.util.*;
public class T03 {
    static int[] z(String s) {
        int n=s.length(),l=0,r=0;
        int[] z=new int[n];
        for(int i=1;i<n;i++) {
            if(i<r)z[i]=Math.min(r-i,z[i-l]);
            while(i+z[i]<n&&s.charAt(z[i])==s.charAt(i+z[i]))z[i]++;
            if(i+z[i]>r) {
                l=i;
                r=i+z[i];
            }
        }
        return z;
    }
    public static void main(String[] args) throws Exception {
        System.out.println(Arrays.toString(z("aaaaa")));
    }
}

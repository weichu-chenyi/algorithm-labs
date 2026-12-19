import java.util.*;
public class R02 {
    static int cover(long[][] input,long left,long right) {
        if(left>right)throw new IllegalArgumentException();
        if(left==right)return 0;
        long[][] a=input.clone();
        Arrays.sort(a,Comparator.comparingLong(x->x[0]));
        int i=0,count=0;
        long end=left;
        while(end<right) {
            long far=end;
            while(i<a.length&&a[i][0]<=end) {
                far=Math.max(far,a[i][1]);
                i++;
            }
            if(far==end)return -1;
            end=far;
            count++;
        }
        return count;
    }
    public static void main(String[] args) throws Exception {
        System.out.println(cover(new long[][] {
            {
                0,3
            }, {
                2,5
            }, {
                4,8
            }
        },0,8));
    }
}

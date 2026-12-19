import java.util.*;
public class R01 {
    static int select(long[][] input) {
        long[][] a=input.clone();
        Arrays.sort(a,Comparator.comparingLong(x->x[1]));
        int count=0;
        long end=Long.MIN_VALUE;
        for(long[] x:a) {
            if(x[0]>=x[1])throw new IllegalArgumentException();
            if(x[0]>=end) {
                count++;
                end=x[1];
            }
        }
        return count;
    }
    public static void main(String[] args) throws Exception {
        System.out.println(select(new long[][] {
            {
                1,3
            }, {
                2,4
            }, {
                3,5
            }
        }));
    }
}

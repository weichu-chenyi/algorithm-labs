import java.util.*;
public class A10 {
    static long[][] merge(long[][] intervals) {
        Arrays.sort(intervals,Comparator.comparingLong(a->a[0]));
        ArrayList<long[]> result=new ArrayList<>();
        for(long[] x:intervals) {
            if(x[0]>x[1])throw new IllegalArgumentException();
            if(result.isEmpty()||x[0]>result.get(result.size()-1)[1]) result.add(x.clone());
            else {
                long[] last=result.get(result.size()-1);
                last[1]=Math.max(last[1],x[1]);
            }
        }
        return result.toArray(new long[0][]);
    }
    public static void main(String[] args) throws Exception {
        System.out.println(Arrays.deepToString(merge(new long[][] {
            {
                3,5
            }, {
                1,3
            }, {
                8,8
            }
        })));
    }
}

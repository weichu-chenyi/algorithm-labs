import java.util.*;
public class R05 {
    static long cost(long[] a) {
        PriorityQueue<Long> q=new PriorityQueue<>();
        for(long x:a) {
            if(x<0)throw new IllegalArgumentException();
            q.add(x);
        }
        long ans=0;
        while(q.size()>1) {
            long x=Math.addExact(q.remove(),q.remove());
            ans=Math.addExact(ans,x);
            q.add(x);
        }
        return ans;
    }
    public static void main(String[] args) throws Exception {
        System.out.println(cost(new long[] {
            1,2,3,4
        }));
    }
}

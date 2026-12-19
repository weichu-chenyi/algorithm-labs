import java.util.*;
public class R04 {
    static int schedule(int[][] input) {
        int[][] a=input.clone();
        Arrays.sort(a,Comparator.comparingInt(x->x[1]));
        PriorityQueue<Integer> heap=new PriorityQueue<>(Comparator.reverseOrder());
        long time=0;
        for(int[] x:a) {
            if(x[0]<=0||x[1]<0)throw new IllegalArgumentException();
            heap.add(x[0]);
            time+=x[0];
            if(time>x[1])time-=heap.remove();
        }
        return heap.size();
    }
    public static void main(String[] args) throws Exception {
        System.out.println(schedule(new int[][] {
            {
                100,200
            }, {
                200,1300
            }, {
                1000,1250
            }, {
                2000,3200
            }
        }));
    }
}

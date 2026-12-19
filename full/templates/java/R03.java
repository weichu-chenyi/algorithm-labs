import java.util.*;
public class R03 {
    static long waiting(int[] input) {
        int[] a=input.clone();
        Arrays.sort(a);
        long elapsed=0,total=0;
        for(int x:a) {
            if(x<0)throw new IllegalArgumentException();
            total=Math.addExact(total,elapsed);
            elapsed+=x;
        }
        return total;
    }
    public static void main(String[] args) throws Exception {
        System.out.println(waiting(new int[] {
            3,1,2
        }));
    }
}

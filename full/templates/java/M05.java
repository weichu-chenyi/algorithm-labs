import java.util.*;
public class M05 {
    static long[] divisors(long n) {
        if(n<1)throw new IllegalArgumentException();
        ArrayList<Long> a=new ArrayList<>();
        for(long i=1;i<=n/i;i++)if(n%i==0) {
            a.add(i);
            if(i!=n/i)a.add(n/i);
        }
        a.sort(Long::compare);
        long[] out=new long[a.size()];
        for(int i=0;i<out.length;i++)out[i]=a.get(i);
        return out;
    }
    public static void main(String[] args) throws Exception {
        System.out.println(Arrays.toString(divisors(12)));
    }
}

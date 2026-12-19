import java.util.*;
public class M04 {
    static Map<Long,Integer> factor(long n) {
        if(n<1)throw new IllegalArgumentException();
        Map<Long,Integer> ans=new TreeMap<>();
        for(long p=2;p<=n/p;p++)if(n%p==0) {
            int count=0;
            do {
                n/=p;
                count++;
            }
            while(n%p==0);
            ans.put(p,count);
        }
        if(n>1)ans.put(n,1);
        return ans;
    }
    public static void main(String[] args) throws Exception {
        System.out.println(factor(360));
    }
}

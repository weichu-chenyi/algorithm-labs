import java.util.*;
public class M03 {
    static int[] eratosthenes(int n) {
        if(n<0)throw new IllegalArgumentException();
        boolean[] composite=new boolean[n+1];
        for(int p=2;p<=n/p;p++)if(!composite[p])for(long j=(long)p*p;j<=n;j+=p)composite[(int)j]=true;
        int count=0;
        for(int i=2;i<=n;i++)if(!composite[i])count++;
        int[] primes=new int[count];
        count=0;
        for(int i=2;i<=n;i++)if(!composite[i])primes[count++]=i;
        return primes;
    }
    static int[] linear(int n) {
        if(n<0)throw new IllegalArgumentException();
        boolean[] composite=new boolean[n+1];
        int[] primes=new int[n+1];
        int count=0;
        for(int i=2;i<=n;i++) {
            if(!composite[i])primes[count++]=i;
            for(int k=0;k<count&&primes[k]<=n/i;k++) {
                int p=primes[k];
                composite[i*p]=true;
                if(i%p==0)break;
            }
        }
        return Arrays.copyOf(primes,count);
    }
    public static void main(String[] args) throws Exception {
        System.out.println(Arrays.toString(linear(20)));
    }
}

import java.math.BigInteger;
public class M08 {
    static long inverse(long a,long mod) {
        if(mod<=1)throw new IllegalArgumentException();
        BigInteger m=BigInteger.valueOf(mod);
        return BigInteger.valueOf(a).mod(m).modInverse(m).longValueExact();
    }
    public static void main(String[] args) throws Exception {
        System.out.println(inverse(3,10));
    }
}

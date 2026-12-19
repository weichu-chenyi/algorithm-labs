import java.math.BigInteger;
public class M12 {
    static BigInteger sum(long n) {
        if(n<0)throw new IllegalArgumentException();
        BigInteger x=BigInteger.valueOf(n);
        return x.multiply(x.add(BigInteger.ONE)).divide(BigInteger.TWO);
    }
    static BigInteger squares(long n) {
        if(n<0)throw new IllegalArgumentException();
        BigInteger x=BigInteger.valueOf(n);
        return x.multiply(x.add(BigInteger.ONE)).multiply(x.shiftLeft(1).add(BigInteger.ONE)).divide(BigInteger.valueOf(6));
    }
    static BigInteger cubes(long n) {
        return sum(n).pow(2);
    }
    public static void main(String[] args) throws Exception {
        System.out.println(sum(10)+" "+squares(10)+" "+cubes(10));
    }
}

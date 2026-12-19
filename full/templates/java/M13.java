import java.math.BigInteger;
public class M13 {
    static String demonstrate(String decimal) {
        BigInteger a=new BigInteger(decimal),b=BigInteger.TEN;
        BigInteger[] qr=a.divideAndRemainder(b);
        return a.add(BigInteger.ONE)+" "+a.multiply(a)+" "+qr[0]+" "+qr[1];
    }
    public static void main(String[] args) throws Exception {
        System.out.println(demonstrate("10000000000"));
    }
}

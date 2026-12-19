import java.math.BigInteger;
public class M09 {
    record Result(BigInteger remainder,BigInteger modulus) {
    }
    static Result solve(BigInteger[] remainders,BigInteger[] moduli) {
        if(remainders.length!=moduli.length)throw new IllegalArgumentException();
        BigInteger x=BigInteger.ZERO,M=BigInteger.ONE;
        for(int i=0;i<moduli.length;i++) {
            BigInteger m=moduli[i];
            if(m.signum()<=0)throw new IllegalArgumentException();
            BigInteger diff=remainders[i].mod(m).subtract(x),g=M.gcd(m);
            if(diff.mod(g).signum()!=0)return null;
            BigInteger reduced=m.divide(g),t=BigInteger.ZERO;
            if(!reduced.equals(BigInteger.ONE))t=diff.divide(g).mod(reduced).multiply(M.divide(g).modInverse(reduced)).mod(reduced);
            x=x.add(M.multiply(t));
            M=M.multiply(reduced);
            x=x.mod(M);
        }
        return new Result(x,M);
    }
    public static void main(String[] args) throws Exception {
        System.out.println(solve(new BigInteger[] {
            BigInteger.valueOf(2),BigInteger.valueOf(8)
        },new BigInteger[] {
            BigInteger.valueOf(6),BigInteger.valueOf(9)
        }));
    }
}

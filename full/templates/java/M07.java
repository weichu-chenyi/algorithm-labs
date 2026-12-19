import java.math.BigInteger;
public class M07 {
    record Result(BigInteger gcd,BigInteger x,BigInteger y) {
    }
    static Result extended(BigInteger a,BigInteger b) {
        BigInteger r=a.abs(),s=b.abs(),x=BigInteger.ONE,xx=BigInteger.ZERO,y=BigInteger.ZERO,yy=BigInteger.ONE;
        while(s.signum()!=0) {
            BigInteger q=r.divide(s),t=r.subtract(q.multiply(s));
            r=s;
            s=t;
            t=x.subtract(q.multiply(xx));
            x=xx;
            xx=t;
            t=y.subtract(q.multiply(yy));
            y=yy;
            yy=t;
        }
        if(a.signum()<0)x=x.negate();
        if(b.signum()<0)y=y.negate();
        return new Result(r,x,y);
    }
    public static void main(String[] args) throws Exception {
        System.out.println(extended(BigInteger.valueOf(30),BigInteger.valueOf(18)));
    }
}

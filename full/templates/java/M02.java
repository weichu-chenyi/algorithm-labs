public class M02 {
    static long addMod(long a,long b,long mod) {
        return a>=mod-b?a-(mod-b):a+b;
    }
    static long multiply(long a,long b,long mod) {
        if(mod<=0)throw new IllegalArgumentException();
        a=Math.floorMod(a,mod);
        b=Math.floorMod(b,mod);
        long result=0;
        while(b>0) {
            if((b&1)!=0)result=addMod(result,a,mod);
            a=addMod(a,a,mod);
            b>>>=1;
        }
        return result;
    }
    static long power(long a,long exponent,long mod) {
        if(exponent<0||mod<=0)throw new IllegalArgumentException();
        long result=1%mod;
        a=Math.floorMod(a,mod);
        while(exponent>0) {
            if((exponent&1)!=0)result=multiply(result,a,mod);
            a=multiply(a,a,mod);
            exponent>>>=1;
        }
        return result;
    }
    public static void main(String[] args) throws Exception {
        System.out.println(power(2,10,1000000007));
    }
}

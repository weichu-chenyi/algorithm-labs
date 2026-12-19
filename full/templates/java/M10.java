public class M10 {
    static long[][] multiply(long[][] a,long[][] b,long mod) {
        int n=a.length;
        long[][] c=new long[n][n];
        for(int i=0;i<n;i++)for(int k=0;k<n;k++)if(a[i][k]!=0)for(int j=0;j<n;j++)c[i][j]=(c[i][j]+a[i][k]*b[k][j])%mod;
        return c;
    }
    static long[][] power(long[][] input,long exponent,long mod) {
        if(exponent<0||mod<1||mod>1000000007L)throw new IllegalArgumentException();
        int n=input.length;
        long[][] a=new long[n][n],result=new long[n][n];
        for(int i=0;i<n;i++) {
            result[i][i]=1%mod;
            for(int j=0;j<n;j++)a[i][j]=Math.floorMod(input[i][j],mod);
        }
        while(exponent>0) {
            if((exponent&1)!=0)result=multiply(result,a,mod);
            a=multiply(a,a,mod);
            exponent>>>=1;
        }
        return result;
    }
    public static void main(String[] args) throws Exception {
        System.out.println(power(new long[][] {
            {
                1,1
            }, {
                1,0
            }
        },10,1000000007)[0][1]);
    }
}

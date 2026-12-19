public class M06 {
    static long[][] table(int n,long mod) {
        if(n<0||mod<=0||mod>Long.MAX_VALUE/2)throw new IllegalArgumentException();
        long[][] c=new long[n+1][];
        for(int i=0;i<=n;i++) {
            c[i]=new long[i+1];
            c[i][0]=c[i][i]=1%mod;
            for(int j=1;j<i;j++)c[i][j]=(c[i-1][j-1]+c[i-1][j])%mod;
        }
        return c;
    }
    public static void main(String[] args) throws Exception {
        System.out.println(table(5,1000)[5][2]);
    }
}

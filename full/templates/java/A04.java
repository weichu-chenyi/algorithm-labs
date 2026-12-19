public class A04 {
    static long[][] prefix(long[][] a) {
        int n=a.length,m=n==0?0:a[0].length;
        long[][] p=new long[n+1][m+1];
        for(int i=0;i<n;i++) for(int j=0;j<m;j++) p[i+1][j+1]=a[i][j]+p[i][j+1]+p[i+1][j]-p[i][j];
        return p;
    }
    static long sum(long[][] p,int x1,int y1,int x2,int y2) {
        return p[x2][y2]-p[x1][y2]-p[x2][y1]+p[x1][y1];
    }
    public static void main(String[] args) throws Exception {
        System.out.println(sum(prefix(new long[][] {
            {
                1,2
            }, {
                3,4
            }
        }),0,1,2,2));
    }
}

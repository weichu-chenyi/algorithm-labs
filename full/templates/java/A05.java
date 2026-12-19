import java.util.*;
public class A05 {
    static void add(long[][] d,int x1,int y1,int x2,int y2,long v) {
        d[x1][y1]+=v;
        d[x2][y1]-=v;
        d[x1][y2]-=v;
        d[x2][y2]+=v;
    }
    static long[][] restore(long[][] d) {
        int n=d.length-1,m=d[0].length-1;
        long[][] a=new long[n][m];
        for(int i=0;i<n;i++) for(int j=0;j<m;j++) a[i][j]=d[i][j]+(i>0?a[i-1][j]:0)+(j>0?a[i][j-1]:0)-(i>0&&j>0?a[i-1][j-1]:0);
        return a;
    }
    public static void main(String[] args) throws Exception {
        long[][] d=new long[3][3];
        add(d,0,0,2,2,5);
        add(d,1,1,2,2,-2);
        System.out.println(Arrays.deepToString(restore(d)));
    }
}

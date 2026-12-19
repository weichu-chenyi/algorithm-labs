import java.util.*;
public class G09 {
    static final long INF=Long.MAX_VALUE/4;
    static long mst(long[][] w) {
        int n=w.length;
        if(n==0)return 0;
        long[] best=new long[n];
        Arrays.fill(best,INF);
        best[0]=0;
        boolean[] used=new boolean[n];
        long total=0;
        for(int round=0;round<n;round++) {
            int u=-1;
            for(int i=0;i<n;i++)if(!used[i]&&(u<0||best[i]<best[u]))u=i;
            if(best[u]==INF)throw new IllegalArgumentException("图不连通");
            used[u]=true;
            total=Math.addExact(total,best[u]);
            for(int v=0;v<n;v++)if(!used[v]&&w[u][v]<best[v])best[v]=w[u][v];
        }
        return total;
    }
    public static void main(String[] args) throws Exception {
        System.out.println(mst(new long[][] {
            {
                0,4,2
            }, {
                4,0,1
            }, {
                2,1,0
            }
        }));
    }
}

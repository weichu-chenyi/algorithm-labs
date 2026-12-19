import java.util.*;
public class D11 {
    static long solve(int[][] g,long[] weight) {
        int n=g.length;
        if(n==0)return 0;
        if(weight.length!=n)throw new IllegalArgumentException();
        int[] parent=new int[n],order=new int[n];
        Arrays.fill(parent,-2);
        parent[0]=-1;
        order[0]=0;
        int size=1;
        for(int i=0;i<size;i++) {
            int u=order[i];
            for(int v:g[u])if(v!=parent[u]) {
                if(parent[v]!=-2)throw new IllegalArgumentException("需要树");
                parent[v]=u;
                order[size++]=v;
            }
        }
        if(size!=n)throw new IllegalArgumentException("需要连通树");
        long[] in=new long[n],out=new long[n];
        for(int i=n-1;i>=0;i--) {
            int u=order[i];
            in[u]+=weight[u];
            int p=parent[u];
            if(p>=0) {
                in[p]+=out[u];
                out[p]+=Math.max(in[u],out[u]);
            }
        }
        return Math.max(in[0],out[0]);
    }
    public static void main(String[] args) throws Exception {
        System.out.println(solve(new int[][] {
            {
                1
            }, {
                0,2
            }, {
                1
            }
        },new long[] {
            3,5,3
        }));
    }
}

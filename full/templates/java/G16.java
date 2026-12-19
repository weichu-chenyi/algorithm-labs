import java.util.*;
public class G16 {
    static final class LCA {
        final int[] depth;
        final int[][] up;
        LCA(int[][] g,int root) {
            int n=g.length;
            if(n==0)throw new IllegalArgumentException();
            depth=new int[n];
            Arrays.fill(depth,-1);
            int log=32-Integer.numberOfLeadingZeros(n);
            up=new int[log][n];
            int[] q=new int[n];
            int h=0,t=0;
            q[t++]=root;
            depth[root]=0;
            up[0][root]=root;
            while(h<t) {
                int u=q[h++];
                for(int v:g[u])if(v!=up[0][u]) {
                    if(depth[v]>=0)throw new IllegalArgumentException("需要树");
                    depth[v]=depth[u]+1;
                    up[0][v]=u;
                    q[t++]=v;
                }
            }
            if(t<n)throw new IllegalArgumentException("需要连通树");
            for(int k=1;k<log;k++)for(int v=0;v<n;v++)up[k][v]=up[k-1][up[k-1][v]];
        }
        int query(int a,int b) {
            if(depth[a]<depth[b]) {
                int t=a;
                a=b;
                b=t;
            }
            int diff=depth[a]-depth[b];
            for(int k=0;k<up.length;k++)if(((diff>>>k)&1)!=0)a=up[k][a];
            if(a==b)return a;
            for(int k=up.length-1;k>=0;k--)if(up[k][a]!=up[k][b]) {
                a=up[k][a];
                b=up[k][b];
            }
            return up[0][a];
        }
        int distance(int a,int b) {
            return depth[a]+depth[b]-2*depth[query(a,b)];
        }
    }
    public static void main(String[] args) throws Exception {
        LCA l=new LCA(new int[][] {
            {
                1
            }, {
                0,2,3
            }, {
                1
            }, {
                1
            }
        },0);
        System.out.println(l.query(2,3)+" "+l.distance(2,3));
    }
}

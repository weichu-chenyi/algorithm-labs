import java.util.*;
public class G11 {
    static boolean bipartite(int[][] g) {
        int[] color=new int[g.length],q=new int[g.length];
        Arrays.fill(color,-1);
        for(int s=0;s<g.length;s++)if(color[s]<0) {
            int h=0,t=0;
            color[s]=0;
            q[t++]=s;
            while(h<t) {
                int u=q[h++];
                for(int v:g[u]) {
                    if(color[v]<0) {
                        color[v]=color[u]^1;
                        q[t++]=v;
                    } else if(color[v]==color[u])return false;
                }
            }
        }
        return true;
    }
    public static void main(String[] args) throws Exception {
        System.out.println(bipartite(new int[][] {
            {
                1,2
            }, {
                0,2
            }, {
                0,1
            }
        }));
    }
}

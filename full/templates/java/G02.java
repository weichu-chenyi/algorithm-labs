import java.util.*;
public class G02 {
    static int[] distances(int[][] g,int[] sources) {
        int[] d=new int[g.length],q=new int[g.length];
        Arrays.fill(d,-1);
        int h=0,t=0;
        for(int s:sources)if(d[s]<0) {
            d[s]=0;
            q[t++]=s;
        }
        while(h<t) {
            int u=q[h++];
            for(int v:g[u])if(d[v]<0) {
                d[v]=d[u]+1;
                q[t++]=v;
            }
        }
        return d;
    }
    public static void main(String[] args) throws Exception {
        System.out.println(Arrays.toString(distances(new int[][] {
            {
                1
            }, {
                2
            }, {
            }, {
            }
        },new int[] {
            0
        })));
    }
}

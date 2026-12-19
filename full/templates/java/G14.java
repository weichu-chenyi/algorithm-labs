import java.util.*;
public class G14 {
    static int[] match(int[][] g,int rightSize) {
        int[] owner=new int[rightSize];
        Arrays.fill(owner,-1);
        for(int u=0;u<g.length;u++)augment(g,u,new boolean[rightSize],owner);
        return owner;
    }
    private static boolean augment(int[][] g,int u,boolean[] seen,int[] owner) {
        for(int v:g[u])if(!seen[v]) {
            seen[v]=true;
            if(owner[v]<0||augment(g,owner[v],seen,owner)) {
                owner[v]=u;
                return true;
            }
        }
        return false;
    }
    static int size(int[] owner) {
        int n=0;
        for(int x:owner)if(x>=0)n++;
        return n;
    }
    public static void main(String[] args) throws Exception {
        System.out.println(size(match(new int[][] {
            {
                0,1
            }, {
                0
            }
        },2)));
    }
}

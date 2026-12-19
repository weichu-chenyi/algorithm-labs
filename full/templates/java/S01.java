import java.util.*;
public class S01 {
    static boolean[] reachable(int[][] g,int source) {
        boolean[] seen=new boolean[g.length];
        int[] stack=new int[g.length];
        int top=0;
        stack[top++]=source;
        seen[source]=true;
        while(top>0) {
            int u=stack[--top];
            for(int v:g[u])if(!seen[v]) {
                seen[v]=true;
                stack[top++]=v;
            }
        }
        return seen;
    }
    public static void main(String[] args) throws Exception {
        System.out.println(Arrays.toString(reachable(new int[][] {
            {
                1
            }, {
                0
            }, {
            }
        },0)));
    }
}

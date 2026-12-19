import java.util.*;
public class G15 {
    record Result(int count,int[] component) {
    }
    static Result scc(int[][] g) {
        int n=g.length;
        int[] index=new int[n],low=new int[n],parent=new int[n],cursor=new int[n],call=new int[n],stack=new int[n],component=new int[n];
        Arrays.fill(index,-1);
        Arrays.fill(parent,-1);
        boolean[] on=new boolean[n];
        int timer=0,top=0,count=0;
        for(int source=0;source<n;source++)if(index[source]<0) {
            int depth=0;
            call[depth++]=source;
            index[source]=low[source]=timer++;
            stack[top++]=source;
            on[source]=true;
            while(depth>0) {
                int u=call[depth-1];
                if(cursor[u]<g[u].length) {
                    int v=g[u][cursor[u]++];
                    if(index[v]<0) {
                        parent[v]=u;
                        index[v]=low[v]=timer++;
                        call[depth++]=v;
                        stack[top++]=v;
                        on[v]=true;
                    } else if(on[v])low[u]=Math.min(low[u],index[v]);
                } else {
                    depth--;
                    if(low[u]==index[u]) {
                        int v;
                        do {
                            v=stack[--top];
                            on[v]=false;
                            component[v]=count;
                        }
                        while(v!=u);
                        count++;
                    }
                    if(parent[u]>=0)low[parent[u]]=Math.min(low[parent[u]],low[u]);
                }
            }
        }
        return new Result(count,component);
    }
    public static void main(String[] args) throws Exception {
        Result r=scc(new int[][] {
            {
                1
            }, {
                0,2
            }, {
            }
        });
        System.out.println(r.count()+" "+(r.component()[0]==r.component()[1]));
    }
}

import java.util.*;
public class G03 {
    static int[] distances(int n,int[][] edges,int source) {
        int[] head=new int[n],to=new int[edges.length],next=new int[edges.length],w=new int[edges.length];
        Arrays.fill(head,-1);
        for(int i=0;i<edges.length;i++) {
            int[] e=edges[i];
            if(e[2]<0||e[2]>1)throw new IllegalArgumentException();
            to[i]=e[1];
            w[i]=e[2];
            next[i]=head[e[0]];
            head[e[0]]=i;
        }
        int[] d=new int[n];
        Arrays.fill(d,Integer.MAX_VALUE);
        boolean[] done=new boolean[n];
        ArrayDeque<Integer> q=new ArrayDeque<>();
        d[source]=0;
        q.add(source);
        while(!q.isEmpty()) {
            int u=q.removeFirst();
            if(done[u])continue;
            done[u]=true;
            for(int e=head[u];e!=-1;e=next[e])if(d[to[e]]>d[u]+w[e]) {
                d[to[e]]=d[u]+w[e];
                if(w[e]==0)q.addFirst(to[e]);
                else q.addLast(to[e]);
            }
        }
        return d;
    }
    public static void main(String[] args) throws Exception {
        System.out.println(Arrays.toString(distances(3,new int[][] {
            {
                0,1,1
            }, {
                0,2,0
            }, {
                2,1,0
            }
        },0)));
    }
}

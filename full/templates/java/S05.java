import java.util.*;
public class S05 {
    static int distance(int[][] g,int source,int target) {
        if(source==target)return 0;
        int n=g.length;
        int[] ds=new int[n],dt=new int[n];
        Arrays.fill(ds,-1);
        Arrays.fill(dt,-1);
        ds[source]=0;
        dt[target]=0;
        ArrayList<Integer> a=new ArrayList<>(),b=new ArrayList<>();
        a.add(source);
        b.add(target);
        while(!a.isEmpty()&&!b.isEmpty()) {
            if(a.size()>b.size()) {
                ArrayList<Integer> q=a;
                a=b;
                b=q;
                int[] d=ds;
                ds=dt;
                dt=d;
            }
            ArrayList<Integer> next=new ArrayList<>();
            int best=Integer.MAX_VALUE;
            for(int u:a)for(int v:g[u]) {
                if(dt[v]>=0)best=Math.min(best,ds[u]+1+dt[v]);
                if(ds[v]<0) {
                    ds[v]=ds[u]+1;
                    next.add(v);
                }
            }
            if(best<Integer.MAX_VALUE)return best;
            a=next;
        }
        return -1;
    }
    public static void main(String[] args) throws Exception {
        System.out.println(distance(new int[][] {
            {
                1
            }, {
                0,2
            }, {
                1,3
            }, {
                2
            }
        },0,3));
    }
}

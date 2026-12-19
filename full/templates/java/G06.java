import java.util.*;
public class G06 {
    static final long INF=Long.MAX_VALUE/4;
    record Result(long[] distance,boolean reachableNegativeCycle) {
    }
    static Result solve(int n,long[][] edges,int source) {
        long[] d=new long[n];
        Arrays.fill(d,INF);
        d[source]=0;
        for(int round=1;round<=n;round++) {
            // 同步松弛：第 round 轮最多使用 round 条边，数值界更易控制。
            long[] next=d.clone();
            boolean changed=false;
            for(long[] e:edges) {
                int u=Math.toIntExact(e[0]),v=Math.toIntExact(e[1]);
                if(d[u]==INF)continue;
                long candidate=d[u]+e[2];
                if(candidate<next[v]) {
                    next[v]=candidate;
                    changed=true;
                }
            }
            d=next;
            if(!changed)return new Result(d,false);
            if(round==n)return new Result(d,true);
        }
        return new Result(d,false);
    }
    public static void main(String[] args) throws Exception {
        Result r=solve(3,new long[][] {
            {
                0,1,4
            }, {
                1,2,-2
            }
        },0);
        System.out.println(r.distance()[2]+" "+r.reachableNegativeCycle());
    }
}

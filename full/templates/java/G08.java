import java.util.*;
public class G08 {
    static final class DSU {
        final int[] parent,size;
        int components;
        DSU(int n) {
            parent=new int[n];
            size=new int[n];
            components=n;
            for(int i=0;i<n;i++) {
                parent[i]=i;
                size[i]=1;
            }
        }
        int find(int x) {
            int r=x;
            while(parent[r]!=r)r=parent[r];
            while(parent[x]!=x) {
                int p=parent[x];
                parent[x]=r;
                x=p;
            }
            return r;
        }
        boolean union(int a,int b) {
            a=find(a);
            b=find(b);
            if(a==b)return false;
            if(size[a]<size[b]) {
                int t=a;
                a=b;
                b=t;
            }
            parent[b]=a;
            size[a]+=size[b];
            components--;
            return true;
        }
    }
    record Result(long weight,boolean connected) {
    }
    static Result mst(int n,long[][] input) {
        long[][] edges=input.clone();
        Arrays.sort(edges,Comparator.comparingLong(x->x[2]));
        DSU d=new DSU(n);
        long sum=0;
        for(long[] e:edges)if(d.union(Math.toIntExact(e[0]),Math.toIntExact(e[1])))sum=Math.addExact(sum,e[2]);
        return new Result(sum,n==0||d.components==1);
    }
    public static void main(String[] args) throws Exception {
        System.out.println(mst(3,new long[][] {
            {
                0,1,4
            }, {
                1,2,1
            }, {
                0,2,2
            }
        }));
    }
}

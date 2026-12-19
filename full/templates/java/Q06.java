public class Q06 {
    static final class WeightedDSU {
        final int[] parent,size;
        final long[] diff;
        WeightedDSU(int n) {
            parent=new int[n];
            size=new int[n];
            diff=new long[n];
            for(int i=0;i<n;i++) {
                parent[i]=i;
                size[i]=1;
            }
        }
        int find(int x) {
            int r=x;
            long total=0;
            while(parent[r]!=r) {
                total+=diff[r];
                r=parent[r];
            }
            while(parent[x]!=x) {
                int p=parent[x];
                long old=diff[x];
                parent[x]=r;
                diff[x]=total;
                total-=old;
                x=p;
            }
            return r;
        }
        boolean union(int a,int b,long delta) {
            int ra=find(a),rb=find(b);
            long da=diff[a],db=diff[b];
            if(ra==rb)return db-da==delta;
            if(size[ra]>=size[rb]) {
                parent[rb]=ra;
                diff[rb]=delta+da-db;
                size[ra]+=size[rb];
            } else {
                parent[ra]=rb;
                diff[ra]=db-da-delta;
                size[rb]+=size[ra];
            }
            return true;
        }
        Long difference(int a,int b) {
            if(find(a)!=find(b))return null;
            return diff[b]-diff[a];
        }
    }
    public static void main(String[] args) throws Exception {
        WeightedDSU d=new WeightedDSU(3);
        d.union(0,1,5);
        d.union(1,2,-2);
        System.out.println(d.difference(0,2)+" "+d.union(0,2,4));
    }
}

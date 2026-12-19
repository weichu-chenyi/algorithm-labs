public class G07 {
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
    public static void main(String[] args) throws Exception {
        DSU d=new DSU(3);
        d.union(0,1);
        System.out.println((d.find(0)==d.find(1))+" "+d.components);
    }
}

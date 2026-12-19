public class Q03 {
    static final class SegmentTree {
        final int n,size;
        final long[] tree;
        SegmentTree(long[] a) {
            n=a.length;
            int s=1;
            while(s<n)s=Math.multiplyExact(s,2);
            size=s;
            tree=new long[Math.multiplyExact(size,2)];
            System.arraycopy(a,0,tree,size,n);
            for(int i=size-1;i>0;i--)tree[i]=tree[i*2]+tree[i*2+1];
        }
        void set(int index,long value) {
            if(index<0||index>=n)throw new IndexOutOfBoundsException();
            int p=index+size;
            tree[p]=value;
            while((p>>=1)>0)tree[p]=tree[p*2]+tree[p*2+1];
        }
        long sum(int l,int r) {
            if(l<0||l>r||r>n)throw new IndexOutOfBoundsException();
            long result=0;
            for(l+=size,r+=size;l<r;l>>=1,r>>=1) {
                if((l&1)!=0)result+=tree[l++];
                if((r&1)!=0)result+=tree[--r];
            }
            return result;
        }
    }
    public static void main(String[] args) throws Exception {
        SegmentTree s=new SegmentTree(new long[] {
            1,2,3
        });
        s.set(1,7);
        System.out.println(s.sum(0,3));
    }
}

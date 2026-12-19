public class Q04 {
    static final class LazyTree {
        final int n;
        final long[] sum,lazy;
        LazyTree(long[] a) {
            n=a.length;
            int capacity=Math.multiplyExact(4,Math.max(1,n));
            sum=new long[capacity];
            lazy=new long[capacity];
            if(n>0)build(1,0,n,a);
        }
        private void build(int p,int l,int r,long[] a) {
            if(r-l==1) {
                sum[p]=a[l];
                return;
            }
            int m=l+(r-l)/2;
            build(p*2,l,m,a);
            build(p*2+1,m,r,a);
            pull(p);
        }
        private void pull(int p) {
            sum[p]=sum[p*2]+sum[p*2+1];
        }
        private void apply(int p,int length,long v) {
            // lazy 已经计入当前节点 sum，只是尚未传到子节点。
            sum[p]+=v*length;
            lazy[p]+=v;
        }
        private void push(int p,int l,int r) {
            if(lazy[p]!=0&&r-l>1) {
                int m=l+(r-l)/2;
                apply(p*2,m-l,lazy[p]);
                apply(p*2+1,r-m,lazy[p]);
                lazy[p]=0;
            }
        }
        private void check(int l,int r) {
            if(l<0||l>r||r>n)throw new IndexOutOfBoundsException();
        }
        void add(int l,int r,long v) {
            check(l,r);
            if(l<r)update(1,0,n,l,r,v);
        }
        private void update(int p,int l,int r,int ql,int qr,long v) {
            if(qr<=l||r<=ql)return;
            if(ql<=l&&r<=qr) {
                apply(p,r-l,v);
                return;
            }
            // 部分覆盖前下发，递归结束后重算父节点。
            push(p,l,r);
            int m=l+(r-l)/2;
            update(p*2,l,m,ql,qr,v);
            update(p*2+1,m,r,ql,qr,v);
            pull(p);
        }
        long sum(int l,int r) {
            check(l,r);
            return l==r?0:query(1,0,n,l,r);
        }
        private long query(int p,int l,int r,int ql,int qr) {
            if(qr<=l||r<=ql)return 0;
            if(ql<=l&&r<=qr)return sum[p];
            push(p,l,r);
            int m=l+(r-l)/2;
            return query(p*2,l,m,ql,qr)+query(p*2+1,m,r,ql,qr);
        }
    }
    public static void main(String[] args) throws Exception {
        LazyTree t=new LazyTree(new long[] {
            1,2,3,4
        });
        t.add(0,4,2);
        t.add(1,3,-1);
        System.out.println(t.sum(1,4));
    }
}

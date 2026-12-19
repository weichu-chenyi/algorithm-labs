public class Q02 {
    static final class RangeFenwick {
        final int n;
        final long[] b1,b2;
        RangeFenwick(int n) {
            if(n<0)throw new IllegalArgumentException();
            this.n=n;
            b1=new long[n+1];
            b2=new long[n+1];
        }
        private void point(int i,long v) {
            for(int x=i;x<=n;x+=x&-x) {
                b1[x]+=v;
                b2[x]+=v*i;
            }
        }
        void add(int l,int r,long v) {
            if(l<1||l>r||r>n)throw new IndexOutOfBoundsException();
            point(l,v);
            point(r+1,-v);
        }
        private long query(long[] b,int x) {
            long total=0;
            for(;x>0;x-=x&-x)total+=b[x];
            return total;
        }
        long prefix(int x) {
            if(x<0||x>n)throw new IndexOutOfBoundsException();
            return (x+1L)*query(b1,x)-query(b2,x);
        }
        long range(int l,int r) {
            if(l<1||l>r||r>n)throw new IndexOutOfBoundsException();
            return prefix(r)-prefix(l-1);
        }
    }
    public static void main(String[] args) throws Exception {
        RangeFenwick f=new RangeFenwick(4);
        f.add(1,3,2);
        f.add(2,4,-1);
        System.out.println(f.range(1,4));
    }
}

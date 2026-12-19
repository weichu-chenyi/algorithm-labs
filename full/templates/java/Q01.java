public class Q01 {
    static final class Fenwick {
        final long[] tree;
        Fenwick(int n) {
            if(n<0)throw new IllegalArgumentException();
            tree=new long[n+1];
        }
        void add(int index,long delta) {
            if(index<1||index>=tree.length)throw new IndexOutOfBoundsException();
            for(int i=index;i<tree.length;i+=i&-i)tree[i]+=delta;
        }
        long prefix(int r) {
            if(r<0||r>=tree.length)throw new IndexOutOfBoundsException();
            long sum=0;
            for(int i=r;i>0;i-=i&-i)sum+=tree[i];
            return sum;
        }
        long range(int l,int r) {
            if(l<1||r>=tree.length||l>r+1)throw new IndexOutOfBoundsException();
            return prefix(r)-prefix(l-1);
        }
    }
    public static void main(String[] args) throws Exception {
        Fenwick f=new Fenwick(3);
        f.add(1,2);
        f.add(3,5);
        System.out.println(f.range(2,3));
    }
}

public class Q05 {
    static final class SparseTable {
        final int n;
        final int[] log;
        final int[][] st;
        SparseTable(int[] a) {
            n=a.length;
            log=new int[n+1];
            for(int i=2;i<=n;i++)log[i]=log[i/2]+1;
            st=new int[n==0?1:log[n]+1][n];
            if(n>0)System.arraycopy(a,0,st[0],0,n);
            for(int k=1;k<st.length;k++)for(int i=0;i+(1<<k)<=n;i++)st[k][i]=Math.min(st[k-1][i],st[k-1][i+(1<<(k-1))]);
        }
        int min(int l,int r) {
            if(l<0||l>=r||r>n)throw new IndexOutOfBoundsException();
            int k=log[r-l];
            return Math.min(st[k][l],st[k][r-(1<<k)]);
        }
    }
    public static void main(String[] args) throws Exception {
        System.out.println(new SparseTable(new int[] {
            4,2,7,1
        }).min(1,4));
    }
}

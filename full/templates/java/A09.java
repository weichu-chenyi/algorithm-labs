public class A09 {
    static boolean feasible(int[] a,int k,long cap) {
        int parts=1;
        long sum=0;
        for(int x:a) {
            if(x>cap)return false;
            if(sum>cap-x) {
                parts++;
                sum=0;
            }
            sum+=x;
        }
        return parts<=k;
    }
    static long minimize(int[] a,int k) {
        if(a.length==0||k<1)throw new IllegalArgumentException();
        long l=0,r=0;
        for(int x:a) {
            if(x<0)throw new IllegalArgumentException();
            l=Math.max(l,x);
            r+=x;
        }
        while(l<r) {
            long m=l+(r-l)/2;
            if(feasible(a,k,m))r=m;
            else l=m+1;
        }
        return l;
    }
    public static void main(String[] args) throws Exception {
        System.out.println(minimize(new int[] {
            7,2,5,10,8
        },2));
    }
}

public class T07 {
    static String longest(String s) {
        int n=s.length(),start=0,best=0;
        int[] odd=new int[n],even=new int[n];
        for(int i=0,l=0,r=-1;i<n;i++) {
            int k=i>r?1:Math.min(odd[l+r-i],r-i+1);
            while(i-k>=0&&i+k<n&&s.charAt(i-k)==s.charAt(i+k))k++;
            odd[i]=k;
            if(2*k-1>best) {
                best=2*k-1;
                start=i-k+1;
            }
            if(i+k-1>r) {
                l=i-k+1;
                r=i+k-1;
            }
        }
        for(int i=0,l=0,r=-1;i<n;i++) {
            int k=i>r?0:Math.min(even[l+r-i+1],r-i+1);
            while(i-k-1>=0&&i+k<n&&s.charAt(i-k-1)==s.charAt(i+k))k++;
            even[i]=k;
            if(2*k>best) {
                best=2*k;
                start=i-k;
            }
            if(i+k-1>r) {
                l=i-k;
                r=i+k-1;
            }
        }
        return s.substring(start,start+best);
    }
    public static void main(String[] args) throws Exception {
        System.out.println(longest("cbbd"));
    }
}

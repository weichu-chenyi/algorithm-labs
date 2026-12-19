public class T06 {
    static String longest(String s) {
        int start=0,best=0;
        for(int i=0;i<s.length();i++)for(int type=0;type<2;type++) {
            int l=i,r=i+type;
            while(l>=0&&r<s.length()&&s.charAt(l)==s.charAt(r)) {
                if(r-l+1>best) {
                    best=r-l+1;
                    start=l;
                }
                l--;
                r++;
            }
        }
        return s.substring(start,start+best);
    }
    public static void main(String[] args) throws Exception {
        System.out.println(longest("babad"));
    }
}

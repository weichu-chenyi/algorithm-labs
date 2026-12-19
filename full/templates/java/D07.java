public class D07 {
    static int length(String a,String b) {
        int[] prev=new int[b.length()+1],cur=new int[b.length()+1];
        for(int i=1;i<=a.length();i++) {
            cur[0]=0;
            for(int j=1;j<=b.length();j++)cur[j]=a.charAt(i-1)==b.charAt(j-1)?prev[j-1]+1:Math.max(prev[j],cur[j-1]);
            int[] t=prev;
            prev=cur;
            cur=t;
        }
        return prev[b.length()];
    }
    public static void main(String[] args) throws Exception {
        System.out.println(length("abcde","ace"));
    }
}

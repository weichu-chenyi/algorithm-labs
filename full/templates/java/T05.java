public class T05 {
    record Fingerprint(long first,long second,int length) {
    }
    static final class Hash {
        static final long M1=1000000007L,M2=1000000009L,B=911382323L;
        final long[] h1,h2,p1,p2;
        Hash(String s) {
            int n=s.length();
            h1=new long[n+1];
            h2=new long[n+1];
            p1=new long[n+1];
            p2=new long[n+1];
            p1[0]=p2[0]=1;
            for(int i=0;i<n;i++) {
                long x=s.charAt(i)+1L;
                h1[i+1]=(h1[i]*B+x)%M1;
                h2[i+1]=(h2[i]*B+x)%M2;
                p1[i+1]=p1[i]*B%M1;
                p2[i+1]=p2[i]*B%M2;
            }
        }
        Fingerprint get(int l,int r) {
            if(l<0||l>r||r>=h1.length)throw new IndexOutOfBoundsException();
            return new Fingerprint((h1[r]-h1[l]*p1[r-l]%M1+M1)%M1,(h2[r]-h2[l]*p2[r-l]%M2+M2)%M2,r-l);
        }
    }
    public static void main(String[] args) throws Exception {
        Hash h=new Hash("abcabc");
        System.out.println(h.get(0,3).equals(h.get(3,6)));
    }
}

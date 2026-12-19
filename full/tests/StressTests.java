import java.util.*;

public class StressTests extends TestSupport {
    public static void main(String[] args) throws Exception {
        int n=100000;
        int[][] chain=new int[n][];
        for(int i=0;i<n;i++)chain[i]=i==0?new int[]{1}:i==n-1?new int[]{n-2}:new int[]{i-1,i+1};
        context="100000 点链";
        ok("S01",S01.reachable(chain,0)[n-1]);
        eq("G02",n-1,G02.distances(chain,new int[]{0})[n-1]);
        eq("G13",n-1,G13.diameter(chain));
        long[] weights=new long[n];Arrays.fill(weights,1);eq("D11",n/2,D11.solve(chain,weights));
        G16.LCA lca=new G16.LCA(chain,0);eq("G16",n-2,lca.query(n-1,n-2));eq("G16",n-1,lca.distance(0,n-1));
        int[][] directed=new int[n][];for(int i=0;i<n;i++)directed[i]=i==n-1?new int[0]:new int[]{i+1};
        eq("G15",n,G15.scc(directed).count());eq("G10",n,G10.order(directed).length);
        int[] increasing=new int[n];for(int i=0;i<n;i++)increasing[i]=i;eq("D06",n,D06.fast(increasing));eq("R07",1,R07.nextGreater(increasing)[0]);
        String repeated="a".repeat(200000);context="200000个a";eq("T02",199998,T02.matches(repeated,"aaa").length);eq("T07",200000,T07.longest(repeated).length());
        Q04.LazyTree tree=new Q04.LazyTree(new long[n]);tree.add(0,n,1000000000L);tree.add(1,n-1,-1);eq("Q04",1000000000L*n-(n-2),tree.sum(0,n));
        Q01.Fenwick bit=new Q01.Fenwick(n);for(int i=1;i<=n;i++)bit.add(i,i);eq("Q01",(long)n*(n+1)/2,bit.prefix(n));
        StringBuilder input=new StringBuilder().append(n).append('\n');for(int i=0;i<n;i++)input.append(i).append(' ');
        J01.FastScanner scanner=new J01.FastScanner(new java.io.ByteArrayInputStream(input.toString().getBytes(java.nio.charset.StandardCharsets.US_ASCII)));
        eq("J01",n,scanner.nextInt());long sum=0;for(int i=0;i<n;i++)sum+=scanner.nextInt();eq("J01",(long)n*(n-1)/2,sum);ok("J01",scanner.nextLongOrNull()==null);
        context="64位边界";ok("D15",D15.count(Long.MAX_VALUE)>0);eq("M02",1,M02.multiply(Long.MAX_VALUE-1,Long.MAX_VALUE-1,Long.MAX_VALUE));
        report();
    }
}

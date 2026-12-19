import java.util.*;
import java.io.*;
import java.nio.charset.StandardCharsets;

public class StressTests extends Checks {
    public static void main(String[] args) throws Exception {
        int n=100000;int[][] chain=new int[n][];for(int i=0;i<n;i++)chain[i]=i+1<n?new int[]{i+1}:new int[0];
        begin("S01","stress","100000点链");boolean[] seen=new boolean[n];S01.dfs(chain,0,seen);ok(seen[n-1]);
        begin("S02","stress","100000点链");eq(n-1,S02.bfs(chain,0)[n-1]);
        begin("H03","stress","100000点链");eq(n,H03.topological(chain).length);
        begin("H02","stress","100000点链，权1000000000");long[][] edges=new long[n-1][3];for(int i=0;i<n-1;i++)edges[i]=new long[]{i,i+1,1000000000};eq((n-1)*1000000000L,H02.dijkstra(n,edges,0)[n-1]);
        int[] increasing=new int[n];for(int i=0;i<n;i++)increasing[i]=i;
        begin("M01","stress","100000递增");int[] next=M01.nextGreaterIndex(increasing);eq(1,next[0]);eq(-1,next[n-1]);
        begin("M02","stress","100000递增，k50000");eq(n-1,M02.windowMaximum(increasing,n/2)[n/2]);
        begin("K01","stress","200000个a，模式aaa");eq(199998,K01.kmpMatches("a".repeat(200000),"aaa").length);
        begin("D04","stress","C100000，w2v十亿");eq(50000000000000L,D04.knapsackUnbounded(new int[]{2},new long[]{1000000000},100000));
        begin("API01","stress","跨64KiB整数输入/分块输出");StringBuilder input=new StringBuilder();for(int i=0;i<n;i++)input.append(i).append(' ');IO01.FastScanner fs=new IO01.FastScanner(new ByteArrayInputStream(input.toString().getBytes(StandardCharsets.US_ASCII)));long sum=0;for(int i=0;i<n;i++)sum+=fs.nextInt();eq((long)n*(n-1)/2,sum);ok(fs.nextLongOrNull()==null);
        input=new StringBuilder("10000\n");StringBuilder expected=new StringBuilder();for(int i=0;i<10000;i++){input.append("1 -1\n");expected.append("-1\n");}StringWriter out=new StringWriter();IO01.runCountedCases(new ByteArrayInputStream(input.toString().getBytes(StandardCharsets.US_ASCII)),out);eq(expected.toString(),out.toString());
        report();
    }
}

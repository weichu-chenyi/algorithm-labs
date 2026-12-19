import java.util.*;
import java.math.BigInteger;

public class RandomTests extends Checks {
    static final Random random = new Random(SEED);
    static int next(int bound) { return random.nextInt(bound); }
    static long sum(long[] a, int l, int r) { long s=0;for(int i=l;i<=r;i++)s+=a[i];return s; }
    static long backpack(int[] w,long[] v,int i,int cap,boolean repeat) {
        if(i==w.length)return 0;
        long best=0;int count=repeat?cap/w[i]:Math.min(1,cap/w[i]);
        for(int k=0;k<=count;k++)best=Math.max(best,k*v[i]+backpack(w,v,i+1,cap-k*w[i],repeat));
        return best;
    }
    static long shortest(long[][] w,int u,int target,int used) {
        if(u==target)return 0;
        long best=H02.INF;
        for(int v=0;v<w.length;v++)if((used&(1<<v))==0&&w[u][v]<H02.INF) {
            long tail=shortest(w,v,target,used|(1<<v));
            if(tail<H02.INF)best=Math.min(best,w[u][v]+tail);
        }
        return best;
    }
    static Set<String> canonical(List<List<Integer>> values) {
        Set<String> s=new TreeSet<>();for(List<Integer> row:values)s.add(row.toString());return s;
    }
    static void permutationBrute(int[] a,boolean[] used,List<Integer> path,Set<String> out) {
        if(path.size()==a.length){out.add(path.toString());return;}
        for(int i=0;i<a.length;i++)if(!used[i]){used[i]=true;path.add(a[i]);permutationBrute(a,used,path,out);path.remove(path.size()-1);used[i]=false;}
    }
    static void arrays() {
        for(int trial=0;trial<400;trial++) {
            int n=next(11);int[] a=new int[n],positive=new int[n];long[] values=new long[n];
            for(int i=0;i<n;i++){a[i]=next(19)-9;values[i]=a[i];positive[i]=next(8);}
            String data=Arrays.toString(a);
            begin("A01","random",data);long[] p=A01.prefix1D(values);eq(n+1,p.length);
            for(int l=0;l<n;l++)for(int r=l;r<n;r++){input=data+" 闭查询="+l+","+r;eq(sum(values,l,r),A01.rangeSum(p,l,r));}
            begin("A03","random","n="+n);long[] diff=new long[n+1],naive=new long[n];
            for(int q=0;q<20&&n>0;q++){int l=next(n),r=l+next(n-l);long delta=next(21)-10;input="旧数组="+Arrays.toString(naive)+" 闭更新="+l+","+r+","+delta;A03.rangeAdd1D(diff,l,r,delta);for(int i=l;i<=r;i++)naive[i]+=delta;arr(naive,A03.restore1D(diff));}
            if(n==0)arr(new long[0],A03.restore1D(diff));
            int[] sorted=a.clone();Arrays.sort(sorted);begin("A05","random",data);
            for(int x=-11;x<=11;x++){input=Arrays.toString(sorted)+" x="+x;int lower=0,upper=0;for(int v:sorted){if(v<x)lower++;if(v<=x)upper++;}eq(lower,A05.lowerBound(sorted,x));eq(upper,A05.upperBound(sorted,x));}
            int target=next(41)-20;begin("A07","random",Arrays.toString(sorted)+" target="+target);boolean exists=false;
            for(int i=0;i<n;i++)for(int j=i+1;j<n;j++)exists|=(long)sorted[i]+sorted[j]==target;
            int[] pair=A07.twoSumSorted(sorted,target);ok(exists==(pair[0]>=0));if(exists)ok(pair[0]<pair[1]&&(long)sorted[pair[0]]+sorted[pair[1]]==target);
            target=next(25)+1;begin("A08","random",Arrays.toString(positive)+" target="+target);int min=n+1;
            for(int l=0;l<n;l++){long s=0;for(int r=l;r<n;r++){s+=positive[r];if(s>=target)min=Math.min(min,r-l+1);}}
            eq(min==n+1?0:min,A08.minWindowAtLeast(positive,target));
            begin("M01","random",data);int[] expected=new int[n];Arrays.fill(expected,-1);
            for(int i=0;i<n;i++)for(int j=i+1;j<n;j++)if(a[j]>a[i]){expected[i]=j;break;}arr(expected,M01.nextGreaterIndex(a));
            if(n>0){int k=next(n)+1;begin("M02","random",data+" k="+k);int[] maxima=new int[n-k+1];for(int l=0;l+k<=n;l++){int max=Integer.MIN_VALUE;for(int i=l;i<l+k;i++)max=Math.max(max,a[i]);maxima[l]=max;}arr(maxima,M02.windowMaximum(a,k));}
            begin("D01","random",data);long independent=0;for(int mask=0;mask<(1<<n);mask++)if((mask&(mask<<1))==0){long s=0;for(int i=0;i<n;i++)if((mask&(1<<i))!=0)s+=a[i];independent=Math.max(independent,s);}eq(independent,D01.maxNonAdjacent(values));
            if(n>0){begin("D02","random",data);long max=Long.MIN_VALUE;for(int l=0;l<n;l++)for(int r=l;r<n;r++)max=Math.max(max,sum(values,l,r));eq(max,D02.maxSubarray(values));}
            if(n>0){int k=next(n+2)+1;begin("A06","random",Arrays.toString(positive)+" k="+k);long answer=Long.MAX_VALUE;
                for(int mask=0;mask<(1<<(n-1));mask++)if(Integer.bitCount(mask)+1<=k){long s=0,max=0;for(int i=0;i<n;i++){s+=positive[i];if(i==n-1||(mask&(1<<i))!=0){max=Math.max(max,s);s=0;}}answer=Math.min(answer,max);}eq(answer,A06.minimizeMaxSegmentSum(positive,k));}
        }
        for(int trial=0;trial<180;trial++) {
            int n=next(5),m=next(5);long[][] a=new long[n][m];for(int i=0;i<n;i++)for(int j=0;j<m;j++)a[i][j]=next(21)-10;
            begin("A02","random",Arrays.deepToString(a));long[][] p=A02.prefix2D(a);eq(n+1,p.length);
            for(int x1=0;x1<n;x1++)for(int x2=x1;x2<n;x2++)for(int y1=0;y1<m;y1++)for(int y2=y1;y2<m;y2++){input=Arrays.deepToString(a)+" 闭矩形="+x1+","+y1+","+x2+","+y2;long s=0;for(int i=x1;i<=x2;i++)for(int j=y1;j<=y2;j++)s+=a[i][j];eq(s,A02.rectangleSum(p,x1,y1,x2,y2));}
            begin("A04","random","n="+n+" m="+m);long[][] diff=new long[n+1][m+1],naive=new long[n][m];
            if(n==0||m==0)eq(n,A04.restore2D(diff).length);
            for(int q=0;q<20&&n>0&&m>0;q++){int x1=next(n),x2=x1+next(n-x1),y1=next(m),y2=y1+next(m-y1);long delta=next(21)-10;input="旧矩阵="+Arrays.deepToString(naive)+" 闭更新="+x1+","+y1+","+x2+","+y2+","+delta;A04.rangeAdd2D(diff,x1,y1,x2,y2,delta);for(int i=x1;i<=x2;i++)for(int j=y1;j<=y2;j++)naive[i][j]+=delta;matrix(naive,A04.restore2D(diff));}
        }
    }
    static void selections() {
        for(int trial=0;trial<180;trial++) {
            int n=next(8);int[] a=new int[n];for(int i=0;i<n;i++)a[i]=next(4);int k=next(n+2),target=next(18);int[] sorted=a.clone();Arrays.sort(sorted);
            begin("S03","random",Arrays.toString(a)+" k="+k);Set<String> perm=new TreeSet<>();permutationBrute(a,new boolean[n],new ArrayList<>(),perm);List<List<Integer>> result=S03.permutations(a);eq(perm.toString(),canonical(result).toString());eq(perm.size(),result.size());
            Set<String> comb=new TreeSet<>();for(int mask=0;mask<(1<<n);mask++)if(Integer.bitCount(mask)==k){List<Integer> row=new ArrayList<>();for(int i=0;i<n;i++)if((mask&(1<<i))!=0)row.add(sorted[i]);comb.add(row.toString());}result=S03.combinations(a,k);eq(comb.toString(),canonical(result).toString());eq(comb.size(),result.size());
            for(int i=0;i<n;i++)a[i]++;sorted=a.clone();Arrays.sort(sorted);begin("S04","random",Arrays.toString(a)+" target="+target);Set<String> combinations=new TreeSet<>();
            for(int mask=0;mask<(1<<n);mask++){List<Integer> row=new ArrayList<>();int sum=0;for(int i=0;i<n;i++)if((mask&(1<<i))!=0){sum+=sorted[i];row.add(sorted[i]);}if(sum==target)combinations.add(row.toString());}result=S04.targetCombinations(a,target);eq(combinations.toString(),canonical(result).toString());eq(combinations.size(),result.size());
            long[][] intervals=new long[n][2];for(int i=0;i<n;i++){intervals[i][0]=next(11)-5;intervals[i][1]=intervals[i][0]+next(4)+1;}
            begin("G01","random",Arrays.deepToString(intervals));int max=0;
            for(int mask=0;mask<(1<<n);mask++){boolean valid=true;for(int i=0;i<n;i++)if((mask&(1<<i))!=0)for(int j=i+1;j<n;j++)if((mask&(1<<j))!=0&&Math.max(intervals[i][0],intervals[j][0])<Math.min(intervals[i][1],intervals[j][1]))valid=false;if(valid)max=Math.max(max,Integer.bitCount(mask));}eq(max,G01.maxActivities(intervals));
            begin("G02","random",Arrays.deepToString(intervals));long[][] merged=G02.mergeIntervals(intervals);
            for(int i=1;i<merged.length;i++)ok(merged[i-1][1]<merged[i][0]);
            for(int x=-10;x<=18;x++){input=Arrays.deepToString(intervals)+" doubledCoordinate="+x;boolean before=false,after=false;for(long[] p:intervals)before|=2*p[0]<=x&&x<=2*p[1];for(long[] p:merged)after|=2*p[0]<=x&&x<=2*p[1];ok(before==after);}
            begin("G03","random",Arrays.deepToString(intervals)+" target=[0,6]");int min=n+1;
            for(int mask=0;mask<(1<<n);mask++){boolean covers=true;for(int x=0;x<=12;x++){boolean point=false;for(int i=0;i<n;i++)if((mask&(1<<i))!=0)point|=2*intervals[i][0]<=x&&x<=2*intervals[i][1];covers&=point;}if(covers)min=Math.min(min,Integer.bitCount(mask));}eq(min==n+1?-1:min,G03.minimumCover(intervals,0,6));
        }
        for(int trial=0;trial<350;trial++) {
            int n=next(6),cap=next(18);int[] w=new int[n];long[] v=new long[n];for(int i=0;i<n;i++){w[i]=next(6)+1;v[i]=next(16)-4;}
            String data="w="+Arrays.toString(w)+" v="+Arrays.toString(v)+" C="+cap;
            begin("D03","random",data);eq(backpack(w,v,0,cap,false),D03.knapsack01(w,v,cap));
            begin("D04","random",data);eq(backpack(w,v,0,cap,true),D04.knapsackUnbounded(w,v,cap));
        }
    }
    static void graphs() {
        for(int trial=0;trial<250;trial++) {
            int n=next(7)+1;ArrayList<long[]> edges=new ArrayList<>();ArrayList<List<Integer>> list=new ArrayList<>();long[][] weighted=new long[n][n],unit=new long[n][n];boolean[][] reach=new boolean[n][n];
            for(int i=0;i<n;i++){list.add(new ArrayList<>());Arrays.fill(weighted[i],H02.INF);Arrays.fill(unit[i],H02.INF);}
            for(int u=0;u<n;u++)for(int v=0;v<n;v++)if(next(4)==0){int w=next(10);edges.add(new long[]{u,v,w});weighted[u][v]=w;unit[u][v]=1;reach[u][v]=true;list.get(u).add(v);}
            int[][] g=new int[n][];for(int i=0;i<n;i++)g[i]=list.get(i).stream().mapToInt(Integer::intValue).toArray();long[][] e=edges.toArray(new long[0][]);
            for(int k=0;k<n;k++)for(int i=0;i<n;i++)for(int j=0;j<n;j++)reach[i][j]|=reach[i][k]&&reach[k][j];
            begin("H02","random","n="+n+" edges="+Arrays.deepToString(e));long[] d=H02.dijkstra(n,e,0);for(int v=0;v<n;v++){input="n="+n+" edges="+Arrays.deepToString(e)+" source=0 target="+v;eq(shortest(weighted,0,v,1),d[v]);}
            begin("S01","random",Arrays.deepToString(g));boolean[] seen=new boolean[n];S01.dfs(g,0,seen);for(int v=0;v<n;v++)ok(seen[v]==(v==0||reach[0][v]));
            int[][] undirected=new int[n][];for(int u=0;u<n;u++){List<Integer> row=new ArrayList<>();for(int v=0;v<n;v++)if(unit[u][v]<H02.INF||unit[v][u]<H02.INF)row.add(v);undirected[u]=row.stream().mapToInt(Integer::intValue).toArray();}
            int[] labels=S01.components(undirected);for(int u=0;u<n;u++){boolean[] reachable=new boolean[n];S01.dfs(undirected,u,reachable);for(int v=0;v<n;v++)ok(reachable[v]==(labels[u]==labels[v]));}
            begin("S02","random",Arrays.deepToString(g));int[] dist=S02.bfs(g,0);for(int v=0;v<n;v++){long expected=shortest(unit,0,v,1);eq(expected==H02.INF?-1:expected,dist[v]);}
            begin("H03","random",Arrays.deepToString(g));boolean cycle=false;for(int i=0;i<n;i++)cycle|=reach[i][i];int[] order=H03.topological(g);ok((order.length<n)==cycle);if(!cycle){int[] position=new int[n];for(int i=0;i<n;i++)position[order[i]]=i;for(int u=0;u<n;u++)for(int v:g[u])ok(position[u]<position[v]);}
        }
        for(int trial=0;trial<150;trial++) {
            int n=next(18)+1;H01.DSU d=new H01.DSU(n);int[] labels=new int[n];for(int i=0;i<n;i++)labels[i]=i;begin("H01","random","n="+n);
            for(int q=0;q<30;q++){int a=next(n),b=next(n);input="labels="+Arrays.toString(labels)+" union="+a+","+b;boolean merge=labels[a]!=labels[b];ok(merge==d.union(a,b));int from=labels[b],to=labels[a];for(int i=0;i<n;i++)if(labels[i]==from)labels[i]=to;Set<Integer> components=new HashSet<>();for(int i=0;i<n;i++){components.add(labels[i]);for(int j=0;j<n;j++)ok((labels[i]==labels[j])==d.connected(i,j));}eq(components.size(),d.components);}
        }
        for(int trial=0;trial<150;trial++) {
            int n=next(4)+1,m=next(4)+1,sx=next(n),sy=next(m);int[][] grid=new int[n][m];for(int[] row:grid)for(int j=0;j<m;j++)row[j]=next(3)==0?1:0;
            begin("S02","random",Arrays.deepToString(grid)+" source="+sx+","+sy);int[][] actual=S02.gridDistances(grid,sx,sy);int[] dist=new int[n*m];Arrays.fill(dist,1000);if(grid[sx][sy]==0)dist[sx*m+sy]=0;
            for(int round=0;round<n*m;round++){int[] next=dist.clone();for(int x=0;x<n;x++)for(int y=0;y<m;y++)if(grid[x][y]==0)for(int xx=0;xx<n;xx++)for(int yy=0;yy<m;yy++)if(grid[xx][yy]==0&&Math.abs(x-xx)+Math.abs(y-yy)==1)next[x*m+y]=Math.min(next[x*m+y],dist[xx*m+yy]+1);dist=next;}
            for(int x=0;x<n;x++)for(int y=0;y<m;y++)eq(dist[x*m+y]>=1000?-1:dist[x*m+y],actual[x][y]);
        }
    }
    static String text(int n) {StringBuilder b=new StringBuilder();for(int i=0;i<n;i++)b.append((char)('a'+next(3)));return b.toString();}
    static void stringsAndMath() {
        for(int trial=0;trial<400;trial++) {
            String s=text(next(21)),p=text(next(8));begin("K01","random","text="+s+" pattern="+p);List<Integer> positions=new ArrayList<>();for(int i=0;i+p.length()<=s.length();i++)if(s.startsWith(p,i))positions.add(i);arr(positions.stream().mapToInt(Integer::intValue).toArray(),K01.kmpMatches(s,p));
            int[] pi=new int[s.length()];for(int i=0;i<s.length();i++)for(int k=1;k<=i;k++)if(s.substring(0,k).equals(s.substring(i-k+1,i+1)))pi[i]=k;arr(pi,K01.prefixFunction(s));
        }
        for(int trial=0;trial<300;trial++) {
            long a=random.nextLong(),b=random.nextLong();BigInteger A=BigInteger.valueOf(a),B=BigInteger.valueOf(b);begin("N01","random","a="+a+" b="+b);eq(A.gcd(B).longValueExact(),N01.gcd(a,b));
            BigInteger lcm=A.abs().divide(A.gcd(B)).multiply(B.abs());if(lcm.bitLength()<64)eq(lcm.longValueExact(),N01.lcm(a,b));else expect(ArithmeticException.class,()->N01.lcm(a,b));
            int n=next(2000);begin("N02","random","n="+n);List<Integer> primes=new ArrayList<>();for(int x=2;x<=n;x++){boolean prime=true;for(int p=2;p<=x/p;p++)if(x%p==0){prime=false;break;}if(prime)primes.add(x);}arr(primes.stream().mapToInt(Integer::intValue).toArray(),N02.sieve(n));
            long mod=1+Math.floorMod(random.nextLong(),3037000499L);int exp=next(1000);begin("N03","random","a="+a+" exp="+exp+" mod="+mod);eq(A.mod(BigInteger.valueOf(mod)).modPow(BigInteger.valueOf(exp),BigInteger.valueOf(mod)).longValueExact(),N03.modPower(a,exp,mod));
            int base=next(41)-20,smallExp=next(22);BigInteger power=BigInteger.valueOf(base).pow(smallExp);input="base="+base+" exp="+smallExp;if(power.compareTo(BigInteger.valueOf(Long.MIN_VALUE))>=0&&power.compareTo(BigInteger.valueOf(Long.MAX_VALUE))<=0)eq(power.longValueExact(),N03.powerExact(base,smallExp));else expect(ArithmeticException.class,()->N03.powerExact(base,smallExp));
            long largeMod=(random.nextLong()&Long.MAX_VALUE);if(largeMod==0)largeMod=1;BigInteger M=BigInteger.valueOf(largeMod);begin("N04","random","a="+a+" b="+b+" largeMod="+largeMod+" multiplyMod="+mod);eq(A.mod(M).longValueExact(),N04.normalize(a,largeMod));eq(A.add(B).mod(M).longValueExact(),N04.addMod(a,b,largeMod));eq(A.subtract(B).mod(M).longValueExact(),N04.subtractMod(a,b,largeMod));eq(A.multiply(B).mod(BigInteger.valueOf(mod)).longValueExact(),N04.multiplyMod(a,b,mod));
        }
    }
    public static void main(String[] args) { arrays();selections();graphs();stringsAndMath();report(); }
}

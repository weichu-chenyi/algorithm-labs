import java.util.*;
import java.math.BigInteger;

public class RandomTests extends TestSupport {
    static final Random random = new Random(SEED);
    static int next(int n) { return random.nextInt(n); }
    static long sum(long[] a, int l, int r) { long s=0; for(int i=l;i<r;i++)s+=a[i]; return s; }
    static int[] toInts(List<Integer> a) { return a.stream().mapToInt(Integer::intValue).toArray(); }
    static int lisBrute(int[] a) {
        int best=0;
        for(int mask=0;mask<(1<<a.length);mask++) {
            long last=Long.MIN_VALUE; int count=0; boolean valid=true;
            for(int i=0;i<a.length;i++)if((mask&(1<<i))!=0){if(a[i]<=last){valid=false;break;}last=a[i];count++;}
            if(valid)best=Math.max(best,count);
        }
        return best;
    }
    static long bounded(int[] w,long[] v,int[] count,int i,int cap) {
        if(i==w.length)return 0;
        long best=0;
        for(int k=0;k<=count[i]&&(long)k*w[i]<=cap;k++)best=Math.max(best,k*v[i]+bounded(w,v,count,i+1,cap-k*w[i]));
        return best;
    }
    static long shortest(long[][] matrix,int u,int target,int used) {
        if(u==target)return 0;
        long best=G04.INF;
        for(int v=0;v<matrix.length;v++)if((used&(1<<v))==0&&matrix[u][v]<G04.INF){
            long tail=shortest(matrix,v,target,used|(1<<v));
            if(tail<G04.INF)best=Math.min(best,matrix[u][v]+tail);
        }
        return best;
    }
    static boolean[][] reach(int[][] g) {
        boolean[][] r=new boolean[g.length][g.length];
        for(int i=0;i<g.length;i++){r[i][i]=true;for(int v:g[i])r[i][v]=true;}
        for(int k=0;k<g.length;k++)for(int i=0;i<g.length;i++)for(int j=0;j<g.length;j++)r[i][j]|=r[i][k]&&r[k][j];
        return r;
    }
    static int[] piBrute(String s) {
        int[] a=new int[s.length()];
        for(int i=0;i<s.length();i++)for(int k=1;k<=i;k++)if(s.substring(0,k).equals(s.substring(i-k+1,i+1)))a[i]=k;
        return a;
    }
    static int[] matchBrute(String s,String p) {
        ArrayList<Integer> result=new ArrayList<>();
        for(int i=0;i+p.length()<=s.length();i++)if(s.startsWith(p,i))result.add(i);
        return toInts(result);
    }
    static String text(int n) { StringBuilder b=new StringBuilder();for(int i=0;i<n;i++)b.append((char)('a'+next(3)));return b.toString(); }
    static boolean palindrome(String s){for(int l=0,r=s.length()-1;l<r;l++,r--)if(s.charAt(l)!=s.charAt(r))return false;return true;}
    static int palindromeBrute(String s,boolean subsequence){
        int best=0;
        if(subsequence){for(int mask=0;mask<(1<<s.length());mask++){StringBuilder b=new StringBuilder();for(int i=0;i<s.length();i++)if((mask&(1<<i))!=0)b.append(s.charAt(i));if(palindrome(b.toString()))best=Math.max(best,b.length());}}
        else for(int l=0;l<s.length();l++)for(int r=l+1;r<=s.length();r++)if(palindrome(s.substring(l,r)))best=Math.max(best,r-l);
        return best;
    }
    static void arrays() {
        for(int trial=0;trial<400;trial++) {
            int n=next(12);int[] a=new int[n],positive=new int[n];long[] values=new long[n];
            for(int i=0;i<n;i++){a[i]=next(21)-10;values[i]=a[i];positive[i]=next(8);}
            String input=Arrays.toString(a);int[] sorted=a.clone();Arrays.sort(sorted);
            begin("A01",input);TreeSet<Integer> set=new TreeSet<>();for(int x:a)set.add(x);arr("A01",set.stream().mapToInt(Integer::intValue).toArray(),A01.unique(a.clone()));
            begin("A08",input);for(int x=-12;x<=12;x++){int lower=0,upper=0;for(int v:sorted){if(v<x)lower++;if(v<=x)upper++;}eq("A08",lower,A08.lowerBound(sorted,x));eq("A08",upper,A08.upperBound(sorted,x));}
            begin("A02",input);long[] p=A02.prefix(values);for(int l=0;l<=n;l++)for(int r=l;r<=n;r++)eq("A02",sum(values,l,r),A02.sum(p,l,r));
            begin("A03","n="+n);long[] diff=new long[n+1],naive=new long[n];
            for(int q=0;q<20;q++){int l=next(n+1),r=next(n+1);if(l>r){int t=l;l=r;r=t;}long v=next(21)-10;context="n="+n+" 更新="+l+","+r+","+v+" 旧数组="+Arrays.toString(naive);A03.add(diff,l,r,v);for(int i=l;i<r;i++)naive[i]+=v;arr("A03",naive,A03.restore(diff));}
            int target=next(30)+1;begin("A07",Arrays.toString(positive)+" target="+target);int min=n+1;
            for(int l=0;l<n;l++)for(int r=l+1;r<=n;r++){long s=0;for(int i=l;i<r;i++)s+=positive[i];if(s>=target)min=Math.min(min,r-l);}
            eq("A07",min==n+1?0:min,A07.minLength(positive,target));
            begin("R07",input);int[] expected=new int[n];Arrays.fill(expected,-1);for(int i=0;i<n;i++)for(int j=i+1;j<n;j++)if(a[j]>a[i]){expected[i]=j;break;}arr("R07",expected,R07.nextGreater(a));
            if(n>0){int k=next(n)+1;begin("R06",input+" k="+k);int[] maxima=new int[n-k+1];for(int l=0;l+k<=n;l++){int best=Integer.MIN_VALUE;for(int i=l;i<l+k;i++)best=Math.max(best,a[i]);maxima[l]=best;}arr("R06",maxima,R06.maxWindow(a,k));}
            begin("D06",input);int best=lisBrute(a);eq("D06",best,D06.fast(a));eq("D06",best,D06.quadratic(a));
            begin("D01",input);long independent=0;for(int mask=0;mask<(1<<n);mask++)if((mask&(mask<<1))==0){long s=0;for(int i=0;i<n;i++)if((mask&(1<<i))!=0)s+=a[i];independent=Math.max(independent,s);}eq("D01",independent,D01.best(values));
            if(n>0){begin("D02",input);long maximum=Long.MIN_VALUE;for(int l=0;l<n;l++)for(int r=l+1;r<=n;r++)maximum=Math.max(maximum,sum(values,l,r));eq("D02",maximum,D02.maxSum(values));}
            begin("A06",Arrays.toString(sorted)+" target="+target);boolean found=false;for(int i=0;i<n;i++)for(int j=i+1;j<n;j++)found|=(long)sorted[i]+sorted[j]==target;int[] pair=A06.pair(sorted,target);ok("A06",found==(pair[0]>=0));if(found)ok("A06",pair[0]<pair[1]&&(long)sorted[pair[0]]+sorted[pair[1]]==target);
        }
        for(int trial=0;trial<200;trial++){
            int n=next(5),m=next(5);long[][] a=new long[n][m],d=new long[n+1][m+1];for(int i=0;i<n;i++)for(int j=0;j<m;j++)a[i][j]=next(21)-10;
            begin("A04",Arrays.deepToString(a));long[][] p=A04.prefix(a);
            for(int x1=0;x1<=n;x1++)for(int x2=x1;x2<=n;x2++)for(int y1=0;y1<=m;y1++)for(int y2=y1;y2<=m;y2++){
                // 零行矩阵在 Java 中不保留列数，prefix 的列数统一视为0。
                if(n==0&&y2>0)continue;long expected=0;for(int i=x1;i<x2;i++)for(int j=y1;j<y2;j++)expected+=a[i][j];eq("A04",expected,A04.sum(p,x1,y1,x2,y2));
            }
            long[][] expected=new long[n][m];begin("A05","n="+n+" m="+m);
            for(int q=0;q<20;q++){int x1=next(n+1),x2=next(n+1),y1=next(m+1),y2=next(m+1);if(x1>x2){int t=x1;x1=x2;x2=t;}if(y1>y2){int t=y1;y1=y2;y2=t;}long v=next(11)-5;
                context="n="+n+" m="+m+" 更新="+x1+","+y1+","+x2+","+y2+","+v+" 旧数组="+Arrays.deepToString(expected);
                A05.add(d,x1,y1,x2,y2,v);for(int i=x1;i<x2;i++)for(int j=y1;j<y2;j++)expected[i][j]+=v;long[][] actual=A05.restore(d);for(int i=0;i<n;i++)arr("A05",expected[i],actual[i]);
            }
        }
    }
    static void knapsack(){
        for(int trial=0;trial<350;trial++){
            int n=next(6),cap=next(18);int[] w=new int[n],count=new int[n],ones=new int[n],unlimited=new int[n];long[] v=new long[n];
            for(int i=0;i<n;i++){w[i]=next(6)+1;v[i]=next(15)-3;count[i]=next(4);ones[i]=1;unlimited[i]=cap/w[i];}
            String input="w="+Arrays.toString(w)+" v="+Arrays.toString(v)+" count="+Arrays.toString(count)+" C="+cap;
            begin("D03",input);eq("D03",bounded(w,v,ones,0,cap),D03.solve(w,v,cap));
            begin("D04",input);eq("D04",bounded(w,v,unlimited,0,cap),D04.solve(w,v,cap));
            begin("D05",input);eq("D05",bounded(w,v,count,0,cap),D05.solve(w,v,count,cap));
        }
    }
    static void graphs(){
        for(int trial=0;trial<220;trial++){
            int n=next(7)+1;ArrayList<long[]> edges=new ArrayList<>();ArrayList<int[]> binary=new ArrayList<>();long[][] w=new long[n][n];
            ArrayList<ArrayList<Integer>> lists=new ArrayList<>();for(int i=0;i<n;i++){lists.add(new ArrayList<>());Arrays.fill(w[i],G04.INF);}
            for(int u=0;u<n;u++)for(int v=0;v<n;v++)if(next(4)==0){int weight=next(7);edges.add(new long[]{u,v,weight});binary.add(new int[]{u,v,weight%2});w[u][v]=weight;lists.get(u).add(v);}
            long[][] e=edges.toArray(new long[0][]);int[][] be=binary.toArray(new int[0][]),g=new int[n][];for(int i=0;i<n;i++)g[i]=toInts(lists.get(i));
            String input="n="+n+" edges="+Arrays.deepToString(e);begin("G04",input);long[] actual=G04.distances(n,e,0);
            for(int v=0;v<n;v++)eq("G04",shortest(w,0,v,1),actual[v]);
            begin("G05",input);long[][] all=G05.distances(n,e);for(int u=0;u<n;u++)for(int v=0;v<n;v++)eq("G05",shortest(w,u,v,1<<u),all[u][v]);
            begin("G06",input);G06.Result bf=G06.solve(n,e,0);ok("G06",!bf.reachableNegativeCycle());arr("G06",actual,bf.distance());
            long[][] wb=new long[n][n],wu=new long[n][n];for(int i=0;i<n;i++){Arrays.fill(wb[i],G04.INF);Arrays.fill(wu[i],G04.INF);}for(int[] edge:be){wb[edge[0]][edge[1]]=edge[2];wu[edge[0]][edge[1]]=1;}
            begin("G03",Arrays.deepToString(be));int[] bd=G03.distances(n,be,0);for(int v=0;v<n;v++){long expected=shortest(wb,0,v,1);eq("G03",expected==G04.INF?Integer.MAX_VALUE:expected,bd[v]);}
            begin("G02",input);int[] ud=G02.distances(g,new int[]{0});for(int v=0;v<n;v++){long expected=shortest(wu,0,v,1);eq("G02",expected==G04.INF?-1:expected,ud[v]);}
            boolean[][] reachable=reach(g);begin("S01",input);for(int s=0;s<n;s++){boolean[] seen=S01.reachable(g,s);for(int v=0;v<n;v++)ok("S01",seen[v]==reachable[s][v]);}
            begin("G15",input);G15.Result scc=G15.scc(g);for(int u=0;u<n;u++)for(int v=0;v<n;v++)ok("G15",(scc.component()[u]==scc.component()[v])==(reachable[u][v]&&reachable[v][u]));
            // 双向搜索需要无向图；将以上边做无向闭包。
            int[][] undirected=new int[n][];for(int u=0;u<n;u++){ArrayList<Integer> ns=new ArrayList<>();for(int v=0;v<n;v++)if(wu[u][v]<G04.INF||wu[v][u]<G04.INF)ns.add(v);undirected[u]=toInts(ns);}
            begin("S05",Arrays.deepToString(undirected));for(int s=0;s<n;s++){int[] dist=G02.distances(undirected,new int[]{s});for(int v=0;v<n;v++)eq("S05",dist[v],S05.distance(undirected,s,v));}
        }
        for(int trial=0;trial<150;trial++){
            int n=next(15)+1;G07.DSU d=new G07.DSU(n);boolean[][] connected=new boolean[n][n];for(int i=0;i<n;i++)connected[i][i]=true;begin("G07","n="+n);
            for(int q=0;q<30;q++){int a=next(n),b=next(n);context="连通矩阵="+Arrays.deepToString(connected)+" union="+a+","+b;boolean merge=!connected[a][b];ok("G07",merge==d.union(a,b));
                boolean[] ca=connected[a].clone(),cb=connected[b].clone();for(int i=0;i<n;i++)for(int j=0;j<n;j++)if((ca[i]||cb[i])&&(ca[j]||cb[j]))connected[i][j]=true;
                int count=0;for(int i=0;i<n;i++){boolean earlier=false;for(int j=0;j<i;j++)earlier|=connected[i][j];if(!earlier)count++;for(int j=0;j<n;j++)ok("G07",connected[i][j]==(d.find(i)==d.find(j)));}eq("G07",count,d.components);
            }
        }
    }
    static void strings(){
        for(int trial=0;trial<400;trial++){
            String s=text(next(11)),p=text(next(6));begin("T01",s);arr("T01",piBrute(s),T01.prefix(s));begin("T02","text="+s+" pattern="+p);arr("T02",matchBrute(s,p),T02.matches(s,p));
            begin("T03",s);int[] z=new int[s.length()];for(int i=1;i<s.length();i++)while(i+z[i]<s.length()&&s.charAt(z[i])==s.charAt(i+z[i]))z[i]++;arr("T03",z,T03.z(s));
            int best=palindromeBrute(s,false);begin("T06",s);String a=T06.longest(s);eq("T06",best,a.length());ok("T06",palindrome(a)&&s.contains(a));begin("T07",s);String b=T07.longest(s);eq("T07",best,b.length());ok("T07",palindrome(b)&&s.contains(b));
            begin("D14",s);eq("D14",palindromeBrute(s,true),D14.length(s));
            begin("T05",s);T05.Hash h=new T05.Hash(s);for(int q=0;q<10;q++){int l=next(s.length()+1),r=l+next(s.length()-l+1),l2=next(s.length()+1),r2=l2+next(s.length()-l2+1);ok("T05",s.substring(l,r).equals(s.substring(l2,r2))==h.get(l,r).equals(h.get(l2,r2)));}
        }
    }
    static void structures(){
        for(int trial=0;trial<180;trial++){
            int n=next(35)+1;long[] a=new long[n];for(int i=0;i<n;i++)a[i]=next(21)-10;
            Q01.Fenwick f=new Q01.Fenwick(n);Q02.RangeFenwick rf=new Q02.RangeFenwick(n);Q03.SegmentTree st=new Q03.SegmentTree(a);Q04.LazyTree lazy=new Q04.LazyTree(a);
            for(int i=0;i<n;i++){f.add(i+1,a[i]);rf.add(i+1,i+1,a[i]);}
            for(String id:List.of("Q01","Q02","Q03","Q04"))begin(id,Arrays.toString(a));
            for(int q=0;q<60;q++){
                int l=next(n),r=l+next(n-l)+1;long v=next(21)-10;context="array="+Arrays.toString(a)+" 操作="+q+" ["+l+","+r+") v="+v;
                if(next(2)==0){for(int i=l;i<r;i++){a[i]+=v;f.add(i+1,v);st.set(i,a[i]);}rf.add(l+1,r,v);lazy.add(l,r,v);}
                else {long expected=sum(a,l,r);eq("Q01",expected,f.range(l+1,r));eq("Q02",expected,rf.range(l+1,r));eq("Q03",expected,st.sum(l,r));eq("Q04",expected,lazy.sum(l,r));}
            }
            int[] ai=new int[n];for(int i=0;i<n;i++)ai[i]=(int)a[i];Q05.SparseTable table=new Q05.SparseTable(ai);begin("Q05",Arrays.toString(ai));for(int l=0;l<n;l++)for(int r=l+1;r<=n;r++){int expected=Integer.MAX_VALUE;for(int i=l;i<r;i++)expected=Math.min(expected,ai[i]);eq("Q05",expected,table.min(l,r));}
            long[] potential=new long[n];for(int i=0;i<n;i++)potential[i]=next(100)-50;Q06.WeightedDSU d=new Q06.WeightedDSU(n);begin("Q06",Arrays.toString(potential));
            for(int q=0;q<50;q++){int x=next(n),y=next(n);context="potentials="+Arrays.toString(potential)+" union="+x+","+y;ok("Q06",d.union(x,y,potential[y]-potential[x]));eq("Q06",potential[y]-potential[x],d.difference(x,y));ok("Q06",!d.union(x,y,potential[y]-potential[x]+1));}
        }
    }
    static void math(){
        for(int trial=0;trial<300;trial++){
            long a=random.nextLong(),b=random.nextLong(),mod=(random.nextLong()&Long.MAX_VALUE);if(mod==0)mod=1;int exp=next(50);BigInteger M=BigInteger.valueOf(mod),A=BigInteger.valueOf(a),B=BigInteger.valueOf(b);
            begin("M02","a="+a+" b="+b+" mod="+mod+" exp="+exp);eq("M02",A.multiply(B).mod(M).longValueExact(),M02.multiply(a,b,mod));eq("M02",A.mod(M).modPow(BigInteger.valueOf(exp),M).longValueExact(),M02.power(a,exp,mod));
            int n=next(2000);begin("D15","n="+n);long count=0;for(int x=0;x<=n;x++)if(!Integer.toString(x).contains("4"))count++;eq("D15",count,D15.count(n));
            begin("M03","n="+n);ArrayList<Integer> primes=new ArrayList<>();for(int x=2;x<=n;x++){boolean prime=true;for(int v=2;v<=x/v;v++)if(x%v==0){prime=false;break;}if(prime)primes.add(x);}int[] expected=toInts(primes);arr("M03",expected,M03.eratosthenes(n));arr("M03",expected,M03.linear(n));
            begin("M07","a="+a+" b="+b);M07.Result eg=M07.extended(A,B);ok("M07",A.multiply(eg.x()).add(B.multiply(eg.y())).equals(eg.gcd()));eq("M07",A.gcd(B).toString(),eg.gcd().toString());
        }
    }
    public static void main(String[] args){arrays();knapsack();graphs();strings();structures();math();MoreRandomTests.run();report();}
}

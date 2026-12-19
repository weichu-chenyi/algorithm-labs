import java.util.*;
import java.math.BigInteger;

/** 较小规模全枚举基准，结果并入 RandomTests 的同一计数器。 */
public class MoreRandomTests extends TestSupport {
    static final Random random=new Random(SEED);
    static int next(int n){return random.nextInt(n);}
    static long independent(int[][] g,long[] w){
        long best=0;for(int mask=0;mask<(1<<g.length);mask++){
            long sum=0;boolean valid=true;
            for(int u=0;u<g.length;u++)if((mask&(1<<u))!=0){sum+=w[u];for(int v:g[u])if((mask&(1<<v))!=0)valid=false;}
            if(valid)best=Math.max(best,sum);
        }return best;
    }
    static long mstBrute(int n,long[][] e){
        long best=Long.MAX_VALUE;
        for(int mask=0;mask<(1<<e.length);mask++)if(Integer.bitCount(mask)==n-1){
            boolean[][] r=new boolean[n][n];long cost=0;for(int i=0;i<n;i++)r[i][i]=true;
            for(int i=0;i<e.length;i++)if((mask&(1<<i))!=0){int u=(int)e[i][0],v=(int)e[i][1];r[u][v]=r[v][u]=true;cost+=e[i][2];}
            for(int k=0;k<n;k++)for(int i=0;i<n;i++)for(int j=0;j<n;j++)r[i][j]|=r[i][k]&&r[k][j];
            boolean connected=true;for(int i=0;i<n;i++)connected&=r[0][i];if(connected)best=Math.min(best,cost);
        }return best;
    }
    static int matching(int[][] g,int u,int mask){
        if(u==g.length)return 0;int best=matching(g,u+1,mask);
        for(int v:g[u])if((mask&(1<<v))==0)best=Math.max(best,1+matching(g,u+1,mask|(1<<v)));return best;
    }
    static boolean eulerPossible(int[][] edges,int u,int used){
        if(used==(1<<edges.length)-1)return true;
        for(int i=0;i<edges.length;i++)if((used&(1<<i))==0&&edges[i][0]==u&&eulerPossible(edges,edges[i][1],used|(1<<i)))return true;return false;
    }
    static long partition(int[] a,int at,int left,long current,long maximum){
        if(at==a.length)return Math.max(maximum,current);
        long best=partition(a,at+1,left,current+a[at],maximum);
        if(at>0&&left>1)best=Math.min(best,partition(a,at+1,left-1,a[at],Math.max(maximum,current)));return best;
    }
    static int activities(long[][] a){
        int best=0;for(int mask=0;mask<(1<<a.length);mask++){
            boolean valid=true;for(int i=0;i<a.length;i++)if((mask&(1<<i))!=0)for(int j=i+1;j<a.length;j++)if((mask&(1<<j))!=0&&Math.max(a[i][0],a[j][0])<Math.min(a[i][1],a[j][1]))valid=false;
            if(valid)best=Math.max(best,Integer.bitCount(mask));
        }return best;
    }
    static int jobs(int[][] a,int mask,int time){
        int best=0;for(int i=0;i<a.length;i++)if((mask&(1<<i))==0&&time+a[i][0]<=a[i][1])best=Math.max(best,1+jobs(a,mask|(1<<i),time+a[i][0]));return best;
    }
    static void treesAndMst(){
        for(int trial=0;trial<140;trial++){
            int n=next(8)+1;ArrayList<ArrayList<Integer>> lists=new ArrayList<>();for(int i=0;i<n;i++)lists.add(new ArrayList<>());
            int[] parent=new int[n],depth=new int[n];for(int i=1;i<n;i++){parent[i]=next(i);depth[i]=depth[parent[i]]+1;lists.get(i).add(parent[i]);lists.get(parent[i]).add(i);}
            int[][] g=new int[n][];for(int i=0;i<n;i++)g[i]=lists.get(i).stream().mapToInt(Integer::intValue).toArray();long[] w=new long[n];for(int i=0;i<n;i++)w[i]=next(15)-5;
            String input=Arrays.deepToString(g)+" weights="+Arrays.toString(w);begin("D11",input);eq("D11",independent(g,w),D11.solve(g,w));
            G16.LCA lca=new G16.LCA(g,0);begin("G16",input);int diameter=0;
            for(int u=0;u<n;u++)for(int v=0;v<n;v++){
                int a=u,b=v;while(depth[a]>depth[b])a=parent[a];while(depth[b]>depth[a])b=parent[b];while(a!=b){a=parent[a];b=parent[b];}
                eq("G16",a,lca.query(u,v));int distance=depth[u]+depth[v]-2*depth[a];eq("G16",distance,lca.distance(u,v));diameter=Math.max(diameter,distance);
            }begin("G13",input);eq("G13",diameter,G13.diameter(g));
        }
        for(int trial=0;trial<130;trial++){
            int n=next(5)+1;ArrayList<long[]> list=new ArrayList<>();long[][] matrix=new long[n][n];for(int i=0;i<n;i++){Arrays.fill(matrix[i],G09.INF);matrix[i][i]=0;}
            for(int u=0;u<n;u++)for(int v=u+1;v<n;v++)if(next(3)!=0){int w=next(15)-7;list.add(new long[]{u,v,w});matrix[u][v]=matrix[v][u]=w;}
            long[][] edges=list.toArray(new long[0][]);long expected=mstBrute(n,edges);begin("G08","n="+n+" edges="+Arrays.deepToString(edges));G08.Result r=G08.mst(n,edges);ok("G08",r.connected()==(expected<Long.MAX_VALUE));if(r.connected())eq("G08",expected,r.weight());
            begin("G09",Arrays.deepToString(matrix));if(expected==Long.MAX_VALUE)throwsIA("G09",()->G09.mst(matrix));else eq("G09",expected,G09.mst(matrix));
        }
    }
    static void matchingAndEuler(){
        for(int trial=0;trial<160;trial++){
            int left=next(6),right=next(6);int[][] g=new int[left][];
            for(int u=0;u<left;u++){ArrayList<Integer> ns=new ArrayList<>();for(int v=0;v<right;v++)if(next(2)==0)ns.add(v);g[u]=ns.stream().mapToInt(Integer::intValue).toArray();}
            begin("G14",Arrays.deepToString(g)+" right="+right);int[] owner=G14.match(g,right);eq("G14",matching(g,0,0),G14.size(owner));boolean[] used=new boolean[left];
            for(int v=0;v<right;v++)if(owner[v]>=0){ok("G14",!used[owner[v]]);used[owner[v]]=true;boolean edge=false;for(int x:g[owner[v]])edge|=x==v;ok("G14",edge);}
            int n=next(4)+1,m=next(8);int[][] edges=new int[m][2];for(int i=0;i<m;i++){edges[i][0]=next(n);edges[i][1]=next(n);}
            begin("G17","n="+n+" edges="+Arrays.deepToString(edges));boolean possible=false;for(int s=0;s<n;s++)possible|=eulerPossible(edges,s,0);int[] path=G17.trail(n,edges);ok("G17",possible==(path.length>0));
            if(possible){eq("G17",m+1,path.length);boolean[] taken=new boolean[m];for(int i=1;i<path.length;i++){int edge=-1;for(int j=0;j<m;j++)if(!taken[j]&&edges[j][0]==path[i-1]&&edges[j][1]==path[i]){edge=j;break;}ok("G17",edge>=0);taken[edge]=true;}}
        }
    }
    static void greedyAndPartition(){
        for(int trial=0;trial<180;trial++){
            int n=next(7)+1;int[] a=new int[n];for(int i=0;i<n;i++)a[i]=next(10);int k=next(n+2)+1;begin("A09",Arrays.toString(a)+" k="+k);eq("A09",partition(a,0,k,0,0),A09.minimize(a,k));
            long[][] intervals=new long[n][2];int[][] tasks=new int[n][2];for(int i=0;i<n;i++){int start=next(12)-4;intervals[i][0]=start;intervals[i][1]=start+next(5)+1;tasks[i][0]=next(5)+1;tasks[i][1]=next(16);}
            begin("R01",Arrays.deepToString(intervals));eq("R01",activities(intervals),R01.select(intervals));begin("R04",Arrays.deepToString(tasks));eq("R04",jobs(tasks,0,0),R04.schedule(tasks));
            begin("Q07",Arrays.deepToString(intervals));long length=0;for(int x=-4;x<17;x++){boolean covered=false;for(long[] p:intervals)covered|=p[0]<=x&&x<p[1];if(covered)length++;}eq("Q07",length,Q07.unionLength(intervals));
        }
    }
    static void negativeDagAndCrt(){
        for(int trial=0;trial<180;trial++){
            int n=next(7)+1;ArrayList<long[]> list=new ArrayList<>();long[][] matrix=new long[n][n];for(int i=0;i<n;i++)Arrays.fill(matrix[i],G04.INF);
            for(int u=0;u<n;u++)for(int v=u+1;v<n;v++)if(next(2)==0){int w=next(21)-10;list.add(new long[]{u,v,w});matrix[u][v]=w;}
            long[][] edges=list.toArray(new long[0][]);begin("G06","负边DAG="+Arrays.deepToString(edges));G06.Result bf=G06.solve(n,edges,0);ok("G06",!bf.reachableNegativeCycle());
            begin("G05","负边DAG="+Arrays.deepToString(edges));long[][] floyd=G05.distances(n,edges);begin("G12","负边DAG="+Arrays.deepToString(edges));long[] longest=G12.longest(n,edges,0);
            for(int v=0;v<n;v++){long shortest=RandomTests.shortest(matrix,0,v,1);eq("G06",shortest,bf.distance()[v]);eq("G05",shortest,floyd[0][v]);long[][] negative=new long[n][n];for(int i=0;i<n;i++)for(int j=0;j<n;j++)negative[i][j]=matrix[i][j]==G04.INF?G04.INF:-matrix[i][j];long negDistance=RandomTests.shortest(negative,0,v,1);eq("G12",negDistance==G04.INF?G12.NEG:-negDistance,longest[v]);}
            int m1=next(12)+1,m2=next(12)+1,r1=next(41)-20,r2=next(41)-20;int period=m1*m2;int expected=-1;for(int x=0;x<period;x++)if(Math.floorMod(x-r1,m1)==0&&Math.floorMod(x-r2,m2)==0){expected=x;break;}
            begin("M09","remainders="+r1+","+r2+" moduli="+m1+","+m2);M09.Result crt=M09.solve(new BigInteger[]{BigInteger.valueOf(r1),BigInteger.valueOf(r2)},new BigInteger[]{BigInteger.valueOf(m1),BigInteger.valueOf(m2)});ok("M09",(expected>=0)==(crt!=null));if(crt!=null){eq("M09",expected,crt.remainder().longValueExact());eq("M09",M01.lcm(m1,m2),crt.modulus().longValueExact());}
        }
    }
    static void run(){treesAndMst();matchingAndEuler();greedyAndPartition();negativeDagAndCrt();}
}

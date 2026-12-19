// 此文件为边界测试的维护源；修改测试后 sync_docs.py 会同步文档。
import java.math.BigInteger;
public class BoundaryTests extends TestSupport {
public static void main(String[] args) throws Exception {
{ // BEGIN A01
arr("A01",new int[0],A01.unique(new int[0])); arr("A01",new int[]{1},A01.unique(new int[]{1,1}));
} // END A01
{ // BEGIN A02
eq("A02",0,A02.sum(A02.prefix(new long[0]),0,0)); eq("A02",3000000000L,A02.sum(A02.prefix(new long[]{1500000000,1500000000}),0,2));
} // END A02
{ // BEGIN A03
long[] d=new long[2]; A03.add(d,0,0,9); arr("A03",new long[]{0},A03.restore(d)); A03.add(d,0,1,-3); arr("A03",new long[]{-3},A03.restore(d));
} // END A03
{ // BEGIN A04
eq("A04",0,A04.sum(A04.prefix(new long[0][0]),0,0,0,0)); eq("A04",-2,A04.sum(A04.prefix(new long[][]{{-2}}),0,0,1,1));
} // END A04
{ // BEGIN A05
long[][] d=new long[2][2]; A05.add(d,0,0,1,1,-7); eq("A05",-7,A05.restore(d)[0][0]); A05.add(d,0,0,0,1,9); eq("A05",-7,A05.restore(d)[0][0]);
} // END A05
{ // BEGIN A06
arr("A06",new int[]{-1,-1},A06.pair(new int[]{2},4)); arr("A06",new int[]{0,1},A06.pair(new int[]{Integer.MAX_VALUE,Integer.MAX_VALUE},4294967294L));
} // END A06
{ // BEGIN A07
eq("A07",0,A07.minLength(new int[0],1)); eq("A07",1,A07.minLength(new int[]{0,0,3},3)); eq("A07",0,A07.minLength(new int[]{1,2},4));
} // END A07
{ // BEGIN A08
eq("A08",0,A08.lowerBound(new int[0],1)); eq("A08",2,A08.upperBound(new int[]{1,Integer.MAX_VALUE},Integer.MAX_VALUE));
} // END A08
{ // BEGIN A09
eq("A09",0,A09.minimize(new int[]{0,0},1)); eq("A09",3,A09.minimize(new int[]{1,2,3},9));
} // END A09
{ // BEGIN A10
eq("A10",0,A10.merge(new long[0][]).length); eq("A10",1,A10.merge(new long[][]{{1,1},{1,2}}).length);
} // END A10
{ // BEGIN A11
arr("A11",new int[0],A11.ranks(new int[0])); arr("A11",new int[]{0,0},A11.ranks(new int[]{9,9}));
} // END A11
{ // BEGIN A12
arr("A12",new int[]{0},A12.submasks(0)); eq("A12",8,A12.submasks(7).length);
} // END A12
{ // BEGIN D01
eq("D01",0,D01.best(new long[0])); eq("D01",0,D01.best(new long[]{-5,-2}));
} // END D01
{ // BEGIN D02
eq("D02",-2,D02.maxSum(new long[]{-8,-2,-5})); eq("D02",3,D02.maxSum(new long[]{3}));
} // END D02
{ // BEGIN D03
eq("D03",0,D03.solve(new int[0],new long[0],0)); eq("D03",3,D03.solve(new int[]{2},new long[]{3},4)); eq("D03",0,D03.solve(new int[]{1},new long[]{-2},2));
} // END D03
{ // BEGIN D04
eq("D04",6,D04.solve(new int[]{2},new long[]{3},4)); eq("D04",0,D04.solve(new int[]{2},new long[]{3},1));
} // END D04
{ // BEGIN D05
eq("D05",0,D05.solve(new int[]{2},new long[]{3},new int[]{0},5)); eq("D05",3,D05.solve(new int[]{2},new long[]{3},new int[]{1},8));
} // END D05
{ // BEGIN D06
eq("D06",0,D06.fast(new int[0])); eq("D06",1,D06.fast(new int[]{2,2})); eq("D06",1,D06.quadratic(new int[]{2,2}));
} // END D06
{ // BEGIN D07
eq("D07",0,D07.length("","abc")); eq("D07",2,D07.length("aa","aaa"));
} // END D07
{ // BEGIN D08
eq("D08",3,D08.distance("","abc")); eq("D08",0,D08.distance("a","a"));
} // END D08
{ // BEGIN D09
eq("D09",0,D09.count(new int[][]{{1}},7)); eq("D09",1,D09.count(new int[][]{{0}},7)); eq("D09",0,D09.count(new int[0][0],7));
} // END D09
{ // BEGIN D10
eq("D10",0,D10.merge(new long[0])); eq("D10",0,D10.merge(new long[]{5})); eq("D10",23,D10.merge(new long[]{1,10,1}));
} // END D10
{ // BEGIN D11
eq("D11",0,D11.solve(new int[][]{{}},new long[]{-3})); eq("D11",0,D11.solve(new int[0][],new long[0]));
} // END D11
{ // BEGIN D12
eq("D12",0,D12.tour(new long[][]{{0}})); eq("D12",5,D12.tour(new long[][]{{0,2},{3,0}}));
} // END D12
{ // BEGIN D13
arr("D13",new long[]{1,0},D13.count(new int[][]{{},{}},0,7));
} // END D13
{ // BEGIN D14
eq("D14",0,D14.length("")); eq("D14",2,D14.length("aa")); eq("D14",1,D14.length("ab"));
} // END D14
{ // BEGIN D15
eq("D15",1,D15.count(0)); eq("D15",0,D15.count(-1)); eq("D15",4,D15.count(4));
} // END D15
{ // BEGIN G01
G01.Graph g=new G01.Graph(1,1); eq("G01",-1,g.head[0]); g.add(0,0,-2); eq("G01",0,g.to[g.head[0]]); eq("G01",-2,g.weight[0]);
} // END G01
{ // BEGIN G02
arr("G02",new int[]{0,0},G02.distances(new int[][]{{1},{0}},new int[]{0,1,1})); arr("G02",new int[]{-1},G02.distances(new int[][]{{}},new int[0]));
} // END G02
{ // BEGIN G03
eq("G03",Integer.MAX_VALUE,G03.distances(2,new int[0][],0)[1]); arr("G03",new int[]{0},G03.distances(1,new int[][]{{0,0,0}},0));
} // END G03
{ // BEGIN G04
eq("G04",G04.INF,G04.distances(2,new long[0][],0)[1]); eq("G04",0,G04.distances(1,new long[][]{{0,0,0}},0)[0]); throwsIA("G04",()->G04.distances(2,new long[][]{{0,1,-1}},0));
} // END G04
{ // BEGIN G05
eq("G05",G05.INF,G05.distances(2,new long[0][])[0][1]); ok("G05",G05.hasNegativeCycle(G05.distances(2,new long[][]{{0,1,-1},{1,0,0}})));
} // END G05
{ // BEGIN G06
ok("G06",!G06.solve(3,new long[][]{{1,2,-2},{2,1,1}},0).reachableNegativeCycle()); ok("G06",G06.solve(2,new long[][]{{0,1,-1},{1,0,0}},0).reachableNegativeCycle());
} // END G06
{ // BEGIN G07
G07.DSU d=new G07.DSU(3);ok("G07",d.union(0,1));ok("G07",!d.union(1,0));eq("G07",2,d.components);eq("G07",2,d.size[d.find(0)]);
} // END G07
{ // BEGIN G08
eq("G08",0,G08.mst(0,new long[0][]).weight());ok("G08",!G08.mst(2,new long[0][]).connected());eq("G08",-2,G08.mst(2,new long[][]{{0,1,-2},{0,0,-9}}).weight());
} // END G08
{ // BEGIN G09
eq("G09",0,G09.mst(new long[0][0]));eq("G09",-3,G09.mst(new long[][]{{0,-3},{-3,0}}));throwsIA("G09",()->G09.mst(new long[][]{{0,G09.INF},{G09.INF,0}}));
} // END G09
{ // BEGIN G10
eq("G10",0,G10.order(new int[][]{{1},{0}}).length);eq("G10",0,G10.order(new int[0][]).length);
} // END G10
{ // BEGIN G11
ok("G11",G11.bipartite(new int[0][]));ok("G11",!G11.bipartite(new int[][]{{},{1}}));
} // END G11
{ // BEGIN G12
eq("G12",G12.NEG,G12.longest(2,new long[0][],0)[1]);throwsIA("G12",()->G12.longest(1,new long[][]{{0,0,0}},0));
} // END G12
{ // BEGIN G13
eq("G13",0,G13.diameter(new int[][]{{}}));eq("G13",0,G13.diameter(new int[0][]));
} // END G13
{ // BEGIN G14
eq("G14",0,G14.size(G14.match(new int[0][],3)));eq("G14",1,G14.size(G14.match(new int[][]{{0},{0}},1)));
} // END G14
{ // BEGIN G15
eq("G15",0,G15.scc(new int[0][]).count());eq("G15",1,G15.scc(new int[][]{{0}}).count());
} // END G15
{ // BEGIN G16
G16.LCA l=new G16.LCA(new int[][]{{}},0);eq("G16",0,l.query(0,0));eq("G16",0,l.distance(0,0));
} // END G16
{ // BEGIN G17
arr("G17",new int[]{0},G17.trail(1,new int[0][]));eq("G17",0,G17.trail(2,new int[][]{{0,0},{1,1}}).length);eq("G17",0,G17.trail(3,new int[][]{{0,1},{0,2}}).length);
} // END G17
{ // BEGIN J01
J01.FastScanner f = new J01.FastScanner(new java.io.ByteArrayInputStream("-9223372036854775808 9223372036854775807 0".getBytes(java.nio.charset.StandardCharsets.US_ASCII)));
eq("J01",Long.MIN_VALUE,f.nextLong()); eq("J01",Long.MAX_VALUE,f.nextLong()); eq("J01",0,f.nextInt()); ok("J01",f.nextLongOrNull()==null);
ok("J01",new J01.FastScanner(new java.io.ByteArrayInputStream(new byte[0])).next()==null);
boolean rejected=false;
try { new J01.FastScanner(new java.io.ByteArrayInputStream("9223372036854775808".getBytes(java.nio.charset.StandardCharsets.US_ASCII))).nextLong(); }
catch (NumberFormatException expected) { rejected=true; }
ok("J01",rejected);
} // END J01
{ // BEGIN J02
J02.Reader f = new J02.Reader(new java.io.ByteArrayInputStream("\n a \n\n b".getBytes(java.nio.charset.StandardCharsets.UTF_8)));
eq("J02","a",f.next()); eq("J02","b",f.next()); ok("J02",f.next()==null);
} // END J02
{ // BEGIN J03
eq("J03","1 1 4 1 3",J03.demonstrate());
} // END J03
{ // BEGIN J04
eq("J04",10000000000L,J04.product(100000,100000)); eq("J04",4,J04.normalized(-1,5)); eq("J04",64,J04.bits(-1)); ok("J04",J04.close(0.1+0.2,0.3));
ok("J04",!J04.close(Double.POSITIVE_INFINITY,1));ok("J04",!J04.close(Double.NaN,Double.NaN));
} // END J04
{ // BEGIN M01
eq("M01",0,M01.gcd(0,0));eq("M01",0,M01.lcm(0,8));eq("M01",1,M01.gcd(-1,0));
} // END M01
{ // BEGIN M02
eq("M02",0,M02.power(0,0,1));eq("M02",1,M02.multiply(Long.MAX_VALUE-1,Long.MAX_VALUE-1,Long.MAX_VALUE));eq("M02",4,M02.power(-2,3,6));
} // END M02
{ // BEGIN M03
arr("M03",new int[0],M03.eratosthenes(1));arr("M03",new int[0],M03.linear(0));arr("M03",new int[]{2},M03.linear(2));
} // END M03
{ // BEGIN M04
eq("M04",0,M04.factor(1).size());eq("M04",1,M04.factor(97).get(97L));
} // END M04
{ // BEGIN M05
arr("M05",new long[]{1},M05.divisors(1));arr("M05",new long[]{1,3,9},M05.divisors(9));
} // END M05
{ // BEGIN M06
eq("M06",1,M06.table(0,7)[0][0]);eq("M06",4,M06.table(5,6)[5][2]);eq("M06",0,M06.table(3,1)[3][1]);
} // END M06
{ // BEGIN M07
M07.Result r=M07.extended(BigInteger.valueOf(-30),BigInteger.valueOf(18));eq("M07","6",r.gcd().toString());ok("M07",BigInteger.valueOf(-30).multiply(r.x()).add(BigInteger.valueOf(18).multiply(r.y())).equals(r.gcd()));eq("M07","0",M07.extended(BigInteger.ZERO,BigInteger.ZERO).gcd().toString());
} // END M07
{ // BEGIN M08
eq("M08",3,M08.inverse(-3,10));eq("M08",1,M08.inverse(1,Long.MAX_VALUE));throwsArithmetic("M08",()->M08.inverse(2,4));
} // END M08
{ // BEGIN M09
ok("M09",M09.solve(new BigInteger[]{BigInteger.ZERO,BigInteger.ONE},new BigInteger[]{BigInteger.TWO,BigInteger.TWO})==null);eq("M09","1",M09.solve(new BigInteger[0],new BigInteger[0]).modulus().toString());
} // END M09
{ // BEGIN M10
eq("M10",1,M10.power(new long[][]{{9}},0,7)[0][0]);eq("M10",6,M10.power(new long[][]{{-1}},1,7)[0][0]);eq("M10",0,M10.power(new long[][]{{1}},0,1)[0][0]);
} // END M10
{ // BEGIN M11
eq("M11","0",M11.convert("0",2,36));eq("M11","-255",M11.convert("-ff",16,10));
} // END M11
{ // BEGIN M12
eq("M12","0",M12.sum(0).toString());eq("M12","1",M12.squares(1).toString());eq("M12","36",M12.cubes(3).toString());
} // END M12
{ // BEGIN M13
eq("M13","1 0 0 0",M13.demonstrate("0"));eq("M13","-10 121 -1 -1",M13.demonstrate("-11"));
} // END M13
{ // BEGIN Q01
Q01.Fenwick f=new Q01.Fenwick(1);f.add(1,-3);eq("Q01",-3,f.range(1,1));eq("Q01",0,f.prefix(0));eq("Q01",0,new Q01.Fenwick(0).prefix(0));
} // END Q01
{ // BEGIN Q02
Q02.RangeFenwick f=new Q02.RangeFenwick(1);f.add(1,1,-5);eq("Q02",-5,f.range(1,1));eq("Q02",0,f.prefix(0));
} // END Q02
{ // BEGIN Q03
eq("Q03",0,new Q03.SegmentTree(new long[0]).sum(0,0));Q03.SegmentTree s=new Q03.SegmentTree(new long[]{5});s.set(0,-2);eq("Q03",-2,s.sum(0,1));
} // END Q03
{ // BEGIN Q04
Q04.LazyTree t=new Q04.LazyTree(new long[0]);t.add(0,0,5);eq("Q04",0,t.sum(0,0));t=new Q04.LazyTree(new long[]{-3});t.add(0,1,4);eq("Q04",1,t.sum(0,1));
} // END Q04
{ // BEGIN Q05
eq("Q05",-3,new Q05.SparseTable(new int[]{-3}).min(0,1));eq("Q05",0,new Q05.SparseTable(new int[0]).n);
} // END Q05
{ // BEGIN Q06
Q06.WeightedDSU d=new Q06.WeightedDSU(3);ok("Q06",d.difference(0,1)==null);ok("Q06",d.union(0,1,2));ok("Q06",d.union(2,1,5));eq("Q06",-3,d.difference(0,2).longValue());ok("Q06",!d.union(0,0,1));
} // END Q06
{ // BEGIN Q07
eq("Q07",0,Q07.unionLength(new long[0][]));eq("Q07",2,Q07.unionLength(new long[][]{{-1,0},{0,1},{2,2}}));
} // END Q07
{ // BEGIN R01
eq("R01",0,R01.select(new long[0][])); eq("R01",2,R01.select(new long[][]{{-2,-1},{-1,0}}));
} // END R01
{ // BEGIN R02
eq("R02",-1,R02.cover(new long[][]{{1,3}},0,2)); eq("R02",0,R02.cover(new long[0][],1,1));
} // END R02
{ // BEGIN R03
eq("R03",0,R03.waiting(new int[0])); eq("R03",0,R03.waiting(new int[]{0,5}));
} // END R03
{ // BEGIN R04
eq("R04",0,R04.schedule(new int[][]{{5,1}})); eq("R04",2,R04.schedule(new int[][]{{3,3},{1,3},{2,3}}));
} // END R04
{ // BEGIN R05
eq("R05",0,R05.cost(new long[0])); eq("R05",0,R05.cost(new long[]{9})); eq("R05",0,R05.cost(new long[]{0,0}));
} // END R05
{ // BEGIN R06
arr("R06",new int[]{-2},R06.maxWindow(new int[]{-2},1)); arr("R06",new int[]{3,3},R06.maxWindow(new int[]{3,3,1},2));
} // END R06
{ // BEGIN R07
arr("R07",new int[0],R07.nextGreater(new int[0])); arr("R07",new int[]{-1,-1},R07.nextGreater(new int[]{2,2}));
} // END R07
{ // BEGIN S01
ok("S01",S01.reachable(new int[][]{{0}},0)[0]); ok("S01",!S01.reachable(new int[][]{{},{}},0)[1]);
} // END S01
{ // BEGIN S02
eq("S02",0,S02.area(S02.distances(new int[0][0],new int[0][0]))); eq("S02",0,S02.distances(new int[][]{{0}},new int[][]{{0,0},{0,0}})[0][0]); eq("S02",-1,S02.distances(new int[][]{{0,1,0}},new int[][]{{0,0}})[0][2]);
} // END S02
{ // BEGIN S03
eq("S03",1,S03.permutations(new int[0]).size()); eq("S03",1,S03.combinations(new int[]{1},0).size()); eq("S03",0,S03.combinations(new int[]{1},2).size()); eq("S03",6,S03.permutations(new int[]{1,2,3}).size());
} // END S03
{ // BEGIN S04
eq("S04",0,S04.longest(new int[0][0])); eq("S04",1,S04.longest(new int[][]{{5,5}}));
} // END S04
{ // BEGIN S05
eq("S05",0,S05.distance(new int[][]{{}},0,0)); eq("S05",-1,S05.distance(new int[][]{{},{}},0,1));
} // END S05
{ // BEGIN T01
arr("T01",new int[0],T01.prefix(""));arr("T01",new int[]{0,1,2,3},T01.prefix("aaaa"));
} // END T01
{ // BEGIN T02
arr("T02",new int[]{0},T02.matches("",""));arr("T02",new int[0],T02.matches("a","aa"));arr("T02",new int[]{0,1},T02.matches("a",""));
} // END T02
{ // BEGIN T03
arr("T03",new int[0],T03.z(""));arr("T03",new int[]{0},T03.z("a"));
} // END T03
{ // BEGIN T04
T04.Trie t=new T04.Trie(5);t.insert("");t.insert("a");eq("T04",1,t.count(""));eq("T04",2,t.prefixCount(""));eq("T04",0,t.count("b"));
} // END T04
{ // BEGIN T05
T05.Hash h=new T05.Hash("aba");ok("T05",h.get(0,1).equals(h.get(2,3)));ok("T05",!h.get(0,1).equals(h.get(1,2)));ok("T05",h.get(0,0).equals(h.get(3,3)));
} // END T05
{ // BEGIN T06
eq("T06","",T06.longest(""));eq("T06","bb",T06.longest("cbbd"));
} // END T06
{ // BEGIN T07
eq("T07","",T07.longest(""));eq("T07","a",T07.longest("a"));eq("T07","aaaa",T07.longest("aaaa"));
} // END T07
report();
}
}

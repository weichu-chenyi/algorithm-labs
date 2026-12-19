import java.util.*;

public class FunctionalTests extends Checks {
    public static void main(String[] args) throws Exception {
        APIBehaviorTests.run();
        begin("A01","normal","[2,-3,5],闭区间[1,2]");eq(2,A01.rangeSum(A01.prefix1D(new long[]{2,-3,5}),1,2));
        begin("A01","boundary","空构造、单格、超过int");eq(1,A01.prefix1D(new long[0]).length);eq(-4,A01.rangeSum(A01.prefix1D(new long[]{-4}),0,0));eq(3000000000L,A01.rangeSum(A01.prefix1D(new long[]{1500000000,1500000000}),0,1));
        begin("A02","normal","2x2矩阵右列");eq(6,A02.rectangleSum(A02.prefix2D(new long[][]{{1,2},{3,4}}),0,1,1,1));
        begin("A02","boundary","零行及单格");eq(1,A02.prefix2D(new long[0][0]).length);eq(-7,A02.rectangleSum(A02.prefix2D(new long[][]{{-7}}),0,0,0,0));
        begin("A03","normal","n=3,[0,1]+3,[1,2]-1");long[] d=new long[4];A03.rangeAdd1D(d,0,1,3);A03.rangeAdd1D(d,1,2,-1);arr(new long[]{3,2,-1},A03.restore1D(d));
        begin("A03","boundary","最后端点/空构造");d=new long[2];A03.rangeAdd1D(d,0,0,-2);arr(new long[]{-2},A03.restore1D(d));arr(new long[0],A03.restore1D(new long[1]));
        begin("A04","normal","2x2全加5，右下减2");long[][] dd=new long[3][3];A04.rangeAdd2D(dd,0,0,1,1,5);A04.rangeAdd2D(dd,1,1,1,1,-2);matrix(new long[][]{{5,5},{5,3}},A04.restore2D(dd));
        begin("A04","boundary","1x1负增量/空还原");dd=new long[2][2];A04.rangeAdd2D(dd,0,0,0,0,-8);matrix(new long[][]{{-8}},A04.restore2D(dd));eq(0,A04.restore2D(new long[1][1]).length);
        begin("A05","normal","[1,2,2,4],x=2");eq(1,A05.lowerBound(new int[]{1,2,2,4},2));eq(3,A05.upperBound(new int[]{1,2,2,4},2));
        begin("A05","boundary","空、全等、极值");eq(0,A05.lowerBound(new int[0],5));eq(2,A05.upperBound(new int[]{2,2},2));eq(0,A05.lowerBound(new int[]{Integer.MIN_VALUE,Integer.MAX_VALUE},Integer.MIN_VALUE));eq(2,A05.upperBound(new int[]{Integer.MIN_VALUE,Integer.MAX_VALUE},Integer.MAX_VALUE));
        begin("A06","normal","[7,2,5,10,8],k=2");eq(18,A06.minimizeMaxSegmentSum(new int[]{7,2,5,10,8},2));
        begin("A06","boundary","全0、k>n、负数拒绝");eq(0,A06.minimizeMaxSegmentSum(new int[]{0,0},1));eq(3,A06.minimizeMaxSegmentSum(new int[]{1,2,3},8));expect(IllegalArgumentException.class,()->A06.minimizeMaxSegmentSum(new int[]{-1},1));
        begin("A07","normal","[1,2,4,7],target9");arr(new int[]{1,3},A07.twoSumSorted(new int[]{1,2,4,7},9));
        begin("A07","boundary","单元素不可复用、和超int");arr(new int[]{-1,-1},A07.twoSumSorted(new int[]{2},4));arr(new int[]{0,1},A07.twoSumSorted(new int[]{Integer.MAX_VALUE,Integer.MAX_VALUE},4294967294L));
        begin("A08","normal","[2,3,1,2,4,3],target7");eq(2,A08.minWindowAtLeast(new int[]{2,3,1,2,4,3},7));
        begin("A08","boundary","空、0、无解/负数拒绝");eq(0,A08.minWindowAtLeast(new int[0],1));eq(1,A08.minWindowAtLeast(new int[]{0,0,3},3));eq(0,A08.minWindowAtLeast(new int[]{1,2},4));expect(IllegalArgumentException.class,()->A08.minWindowAtLeast(new int[]{-1},1));

        begin("S01","normal","连通边0-1与孤点2");int[][] g={{1},{0},{}};boolean[] seen=new boolean[3];S01.dfs(g,0,seen);ok(seen[0]&&seen[1]&&!seen[2]);int[] component=S01.components(g);ok(component[0]==component[1]&&component[1]!=component[2]);
        begin("S01","boundary","自环/空图/重复边");seen=new boolean[1];S01.dfs(new int[][]{{0,0}},0,seen);ok(seen[0]);eq(0,S01.components(new int[0][]).length);
        begin("S02","normal","无权图与2x2迷宫");arr(new int[]{0,1,2,-1},S02.bfs(new int[][]{{1},{2},{},{}},0));eq(2,S02.gridDistances(new int[][]{{0,1},{0,0}},0,0)[1][1]);
        begin("S02","boundary","源=目标、障碍源、不可达");arr(new int[]{0},S02.bfs(new int[][]{{0}},0));eq(-1,S02.gridDistances(new int[][]{{1}},0,0)[0][0]);eq(-1,S02.gridDistances(new int[][]{{0,1,0}},0,0)[0][2]);
        begin("S03","normal","[1,1,2]去重排列与2组合");eq(3,S03.permutations(new int[]{1,1,2}).size());eq(2,S03.combinations(new int[]{1,1,2},2).size());
        begin("S03","boundary","空排列、k=0、k>n、输入不变");eq(1,S03.permutations(new int[0]).size());eq(1,S03.combinations(new int[]{1},0).size());eq(0,S03.combinations(new int[]{1},2).size());int[] original={2,1};S03.permutations(original);arr(new int[]{2,1},original);ok(S03.permutations(new int[]{1,2}).get(0)!=S03.permutations(new int[]{1,2}).get(1));
        begin("S04","normal","[1,1,2,3],target4");eq("[[1, 1, 2], [1, 3]]",S04.targetCombinations(new int[]{1,1,2,3},4).toString());
        begin("S04","boundary","目标0、无解、非法0");eq("[[]]",S04.targetCombinations(new int[0],0).toString());eq(0,S04.targetCombinations(new int[]{3},2).size());expect(IllegalArgumentException.class,()->S04.targetCombinations(new int[]{0},1));

        begin("G01","normal","[1,3),[2,4),[3,5)");eq(2,G01.maxActivities(new long[][]{{1,3},{2,4},{3,5}}));
        begin("G01","boundary","空/相接负坐标");eq(0,G01.maxActivities(new long[0][]));eq(2,G01.maxActivities(new long[][]{{-2,-1},{-1,0}}));
        begin("G02","normal","闭区间相接");matrix(new long[][]{{1,5},{8,8}},G02.mergeIntervals(new long[][]{{3,5},{1,3},{8,8}}));
        begin("G02","boundary","空/输入保留");eq(0,G02.mergeIntervals(new long[0][]).length);long[][] input={{2,3},{1,2}};G02.mergeIntervals(input);matrix(new long[][]{{2,3},{1,2}},input);
        begin("G03","normal","[0,8]覆盖");eq(3,G03.minimumCover(new long[][]{{0,3},{2,5},{4,8}},0,8));
        begin("G03","boundary","无解/单段/退化目标拒绝");eq(-1,G03.minimumCover(new long[0][],0,1));eq(1,G03.minimumCover(new long[][]{{-1,2}},0,1));expect(IllegalArgumentException.class,()->G03.minimumCover(new long[0][],1,1));

        begin("D01","normal","[2,7,9,3,1]");eq(12,D01.maxNonAdjacent(new long[]{2,7,9,3,1}));
        begin("D01","boundary","空/全负");eq(0,D01.maxNonAdjacent(new long[0]));eq(0,D01.maxNonAdjacent(new long[]{-1,-2}));
        begin("D02","normal","混合正负");eq(6,D02.maxSubarray(new long[]{-2,1,-3,4,-1,2,1,-5,4}));
        begin("D02","boundary","全负/单元素/空拒绝");eq(-2,D02.maxSubarray(new long[]{-8,-2,-5}));eq(4,D02.maxSubarray(new long[]{4}));expect(IllegalArgumentException.class,()->D02.maxSubarray(new long[0]));
        begin("D03","normal","w[2,3,4],v[3,4,5],C5");eq(7,D03.knapsack01(new int[]{2,3,4},new long[]{3,4,5},5));
        begin("D03","boundary","单物品不可重复/零容量/零物品");eq(3,D03.knapsack01(new int[]{2},new long[]{3},4));eq(0,D03.knapsack01(new int[]{2},new long[]{3},0));eq(0,D03.knapsack01(new int[0],new long[0],4));
        begin("D04","normal","w[2,3],v[3,4],C7");eq(10,D04.knapsackUnbounded(new int[]{2,3},new long[]{3,4},7));
        begin("D04","boundary","允许重复/零容量/零物品/零重拒绝");eq(6,D04.knapsackUnbounded(new int[]{2},new long[]{3},4));eq(0,D04.knapsackUnbounded(new int[]{2},new long[]{3},0));eq(0,D04.knapsackUnbounded(new int[0],new long[0],4));expect(IllegalArgumentException.class,()->D04.knapsackUnbounded(new int[]{0},new long[]{1},1));

        begin("H01","normal","三点合并");H01.DSU ds=new H01.DSU(3);ok(ds.union(0,1));ok(ds.connected(0,1));eq(2,ds.components);eq(2,ds.size[ds.find(0)]);
        begin("H01","boundary","重复合并/孤点/空构造");ok(!ds.union(1,0));ok(!ds.connected(0,2));eq(0,new H01.DSU(0).components);
        begin("H02","normal","过期堆项与不可达");long[] distance=H02.dijkstra(4,new long[][]{{0,1,10},{0,2,1},{2,1,1}},0);arr(new long[]{0,2,1,H02.INF},distance);
        begin("H02","boundary","0权环/平行边/负边拒绝");arr(new long[]{0},H02.dijkstra(1,new long[][]{{0,0,0}},0));eq(2,H02.dijkstra(2,new long[][]{{0,1,9},{0,1,2}},0)[1]);expect(IllegalArgumentException.class,()->H02.dijkstra(2,new long[][]{{0,1,-1}},0));
        begin("H03","normal","有向DAG");arr(new int[]{0,1,2},H03.topological(new int[][]{{1,2},{2},{}}));
        begin("H03","boundary","环/自环/非连通/平行边/空");eq(0,H03.topological(new int[][]{{1},{0}}).length);eq(0,H03.topological(new int[][]{{0}}).length);eq(3,H03.topological(new int[][]{{1,1},{},{}}).length);eq(0,H03.topological(new int[0][]).length);

        begin("K01","normal","重复前后缀/重叠匹配");arr(new int[]{0,0,1,2,3},K01.prefixFunction("ababa"));arr(new int[]{0,1,2},K01.kmpMatches("aaaaa","aaa"));
        begin("K01","boundary","空模式/空文本/长模式");arr(new int[]{0,1},K01.kmpMatches("a",""));arr(new int[0],K01.kmpMatches("","a"));arr(new int[]{0},K01.kmpMatches("",""));arr(new int[0],K01.prefixFunction(""));
        begin("M01","normal","相等项不能算更大");arr(new int[]{2,2,-1,-1},M01.nextGreaterIndex(new int[]{2,2,3,1}));
        begin("M01","boundary","空/全相同/递减");arr(new int[0],M01.nextGreaterIndex(new int[0]));arr(new int[]{-1,-1},M01.nextGreaterIndex(new int[]{2,2}));arr(new int[]{-1,-1,-1},M01.nextGreaterIndex(new int[]{3,2,1}));
        begin("M02","normal","窗口3");arr(new int[]{3,3,5,5,6,7},M02.windowMaximum(new int[]{1,3,-1,-3,5,3,6,7},3));
        begin("M02","boundary","负单点/重复/全窗口/非法k");arr(new int[]{-2},M02.windowMaximum(new int[]{-2},1));arr(new int[]{3,3},M02.windowMaximum(new int[]{3,3,1},2));arr(new int[]{3},M02.windowMaximum(new int[]{3,2,1},3));expect(IllegalArgumentException.class,()->M02.windowMaximum(new int[0],0));

        begin("N01","normal","负数GCD与LCM");eq(6,N01.gcd(-18,24));eq(24,N01.lcm(6,8));
        begin("N01","boundary","零/最小数/LCM溢出");eq(0,N01.gcd(0,0));eq(0,N01.lcm(0,3));expect(IllegalArgumentException.class,()->N01.gcd(Long.MIN_VALUE,1));expect(ArithmeticException.class,()->N01.lcm(Long.MAX_VALUE,2));
        begin("N02","normal","筛到20");arr(new int[]{2,3,5,7,11,13,17,19},N02.sieve(20));
        begin("N02","boundary","0/1/2");arr(new int[0],N02.sieve(0));arr(new int[0],N02.sieve(1));arr(new int[]{2},N02.sieve(2));
        begin("N03","normal","2^10与负模幂");eq(1024,N03.powerExact(2,10));eq(1024,N03.modPower(2,10,1000000007));eq(4,N03.modPower(-2,3,6));
        begin("N03","boundary","0^0、模1、负底极限与溢出");eq(1,N03.powerExact(0,0));eq(0,N03.modPower(0,0,1));eq(Long.MIN_VALUE,N03.powerExact(-2,63));eq(Long.MAX_VALUE,N03.powerExact(Long.MAX_VALUE,1));expect(ArithmeticException.class,()->N03.powerExact(2,63));expect(IllegalArgumentException.class,()->N03.modPower(2,3,Long.MAX_VALUE));
        begin("N04","normal","负归一化/加减乘");eq(4,N04.normalize(-1,5));eq(1,N04.addMod(4,2,5));eq(3,N04.subtractMod(1,3,5));eq(3,N04.multiplyMod(-2,1,5));
        begin("N04","boundary","long大模加减/模1/乘法拒绝超界");eq(Long.MAX_VALUE-2,N04.addMod(Long.MAX_VALUE-1,Long.MAX_VALUE-1,Long.MAX_VALUE));eq(0,N04.subtractMod(Long.MIN_VALUE,Long.MIN_VALUE,Long.MAX_VALUE));eq(0,N04.multiplyMod(Long.MAX_VALUE,Long.MIN_VALUE,1));expect(IllegalArgumentException.class,()->N04.multiplyMod(2,3,Long.MAX_VALUE));
        report();
    }
}

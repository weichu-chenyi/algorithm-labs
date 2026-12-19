import java.io.*;
import java.util.*;
import java.math.BigInteger;
import java.nio.charset.StandardCharsets;

public class APIBehaviorTests extends Checks {
    static ByteArrayInputStream stream(String s) { return new ByteArrayInputStream(s.getBytes(StandardCharsets.UTF_8)); }
    record Node(int v, long dist) {}
    record Pair(int x, int y) {}
    static void run() throws Exception {
        begin("API01","normal","T组/EOF组/跨行token");
        StringWriter out = new StringWriter();
        IO01.runCountedCases(stream("2\n2 1 2\n1 -4"),out); eq("3\n-4\n",out.toString());
        out = new StringWriter(); IO01.runEOFCases(stream("2 1 2\n1 -4"),out); eq("3\n-4\n",out.toString());
        IO01.TokenReader reader = new IO01.TokenReader(stream("\n a \n\n 中文 b"));
        eq("a",reader.next()); eq("中文",reader.next()); eq("b",reader.next()); ok(reader.next()==null);
        BufferedReader br = new BufferedReader(new StringReader("\nlast")); eq("",br.readLine()); eq("last",br.readLine()); ok(br.readLine()==null);
        PrintStream previous=System.out; ByteArrayOutputStream printed=new ByteArrayOutputStream();
        try { System.setOut(new PrintStream(printed,true,StandardCharsets.UTF_8)); System.out.print("a"); System.out.println("b"); }
        finally { System.setOut(previous); }
        eq("ab\n",printed.toString(StandardCharsets.UTF_8).replace("\r\n","\n"));
        begin("API01","boundary","空输入、long边界、超界、缺数字");
        IO01.FastScanner f=new IO01.FastScanner(stream("-9223372036854775808 9223372036854775807 +0"));
        eq(Long.MIN_VALUE,f.nextLong());eq(Long.MAX_VALUE,f.nextLong());eq(0,f.nextInt());ok(f.nextLongOrNull()==null);
        expect(NumberFormatException.class,()->new IO01.FastScanner(stream("9223372036854775808")).nextLong());
        expect(NumberFormatException.class,()->new IO01.FastScanner(stream("-9223372036854775809")).nextLong());
        expect(NumberFormatException.class,()->new IO01.FastScanner(stream("-")).nextLong());
        expect(EOFException.class,()->new IO01.FastScanner(stream("")).nextLong());
        expect(ArithmeticException.class,()->new IO01.FastScanner(stream("2147483648")).nextInt());
        out=new StringWriter(); IO01.runCountedCases(stream("0"),out);eq("",out.toString());
        out=new StringWriter(); IO01.runEOFCases(stream(""),out);eq("",out.toString());

        begin("API02","normal","Arrays与二维复制");
        int[] a={3,1,2};Arrays.sort(a);arr(new int[]{1,2,3},a);eq(-4,Arrays.binarySearch(a,4));eq(1,Arrays.binarySearch(a,2));
        int[] copy=Arrays.copyOf(a,5);eq(0,copy[4]);ok(Arrays.equals(a,new int[]{1,2,3}));eq("[1, 2, 3]",Arrays.toString(a));
        int[][] matrix=new int[2][2];for(int[] row:matrix)Arrays.fill(row,-1);eq("[[-1, -1], [-1, -1]]",Arrays.deepToString(matrix));
        int[][] shallow=matrix.clone();ok(shallow[0]==matrix[0]);int[][] deep=new int[2][];for(int i=0;i<2;i++)deep[i]=matrix[i].clone();deep[0][0]=7;eq(-1,matrix[0][0]);
        begin("API02","boundary","空数组/重复定位");eq(-1,Arrays.binarySearch(new int[0],1));int[] dup={2,2};eq(2,dup[Arrays.binarySearch(dup,2)]);ok(Arrays.copyOf(new int[0],0).length==0);

        begin("API03","normal","String与StringBuilder");
        String s="abca";eq(4,s.length());eq('b',s.charAt(1));eq("bc",s.substring(1,3));eq(1,s.indexOf("bc"));eq(-1,s.indexOf("z"));
        ok(s.equals(new String("abca")));ok(s.compareTo("b")<0);eq('a',s.toCharArray()[0]);eq(2,"a.b".split("\\.").length);eq(3,"a,b,".split(",",-1).length);
        StringBuilder sb=new StringBuilder();sb.append("ab").append(3);eq("ab3",sb.toString());sb.reverse();sb.deleteCharAt(1);sb.setCharAt(0,'x');eq("xa",sb.toString());
        begin("API03","boundary","空串与身份比较");eq("",s.substring(2,2));ok(new String("a")!=new String("a"));eq("",new StringBuilder().reverse().toString());eq(2,"a,b,".split(",").length);

        begin("API04","normal","Deque三种使用");
        ArrayDeque<Integer> q=new ArrayDeque<>();q.offerFirst(2);q.offerLast(3);eq(2,q.peekFirst());eq(3,q.peekLast());eq(2,q.pollFirst());eq(3,q.pollLast());q.push(4);q.push(5);eq(5,q.pop());eq(4,q.pop());ok(q.isEmpty());
        begin("API04","boundary","空/禁止null");ok(q.pollFirst()==null&&q.pollLast()==null&&q.peekFirst()==null&&q.peekLast()==null);expect(NoSuchElementException.class,q::pop);expect(NoSuchElementException.class,q::getFirst);expect(NoSuchElementException.class,q::removeFirst);expect(NullPointerException.class,()->q.offer(null));

        begin("API05","normal","小根/大根/数组/对象堆");
        PriorityQueue<Integer> pq=new PriorityQueue<>();pq.offer(3);pq.offer(1);eq(2,pq.size());eq(1,pq.peek());eq(1,pq.poll());eq(3,pq.poll());
        PriorityQueue<Integer> max=new PriorityQueue<>(Comparator.reverseOrder());max.offer(-2);max.offer(5);eq(5,max.poll());
        PriorityQueue<int[]> states=new PriorityQueue<>(Comparator.comparingInt(x->x[1]));states.offer(new int[]{0,Integer.MAX_VALUE});states.offer(new int[]{1,Integer.MIN_VALUE});eq(1,states.poll()[0]);
        PriorityQueue<Node> nodes=new PriorityQueue<>(Comparator.comparingLong(Node::dist));nodes.offer(new Node(0,Long.MAX_VALUE));nodes.offer(new Node(1,Long.MIN_VALUE));eq(1,nodes.poll().v());
        begin("API05","boundary","空堆");ok(pq.poll()==null&&pq.peek()==null);expect(NullPointerException.class,()->pq.offer(null));

        begin("API06","normal","Map频数/分组/Set去重");
        Map<String,Integer> map=new HashMap<>();map.put("a",2);eq(2,map.get("a"));eq(0,map.getOrDefault("b",0));ok(map.containsKey("a"));eq(2,map.remove("a"));
        Map<Integer,Integer> freq=new HashMap<>();for(int x:new int[]{2,1,2})freq.merge(x,1,Integer::sum);eq(2,freq.get(2));int total=0;for(var e:freq.entrySet()){ok(e.getKey()>0);total+=e.getValue();}eq(3,total);
        Map<Integer,List<Integer>> groups=new HashMap<>();groups.computeIfAbsent(1,k->new ArrayList<>()).add(7);eq(7,groups.get(1).get(0));
        Set<Integer> seen=new HashSet<>();ok(seen.add(2));ok(!seen.add(2));ok(seen.contains(2));ok(seen.remove(2));
        begin("API06","boundary","缺键/空集合");ok(map.get("none")==null);ok(!seen.contains(2));ok(!seen.remove(2));

        begin("API07","normal","List与Collections");
        List<Integer> list=new ArrayList<>();list.add(3);list.add(1);list.add(2);list.set(0,4);eq(4,list.get(0));eq(3,list.size());Collections.sort(list);eq(1,Collections.min(list));eq(4,Collections.max(list));eq(1,Collections.binarySearch(list,2));eq(-3,Collections.binarySearch(list,3));Collections.reverse(list);eq(4,list.get(0));list.remove(0);ok(list.remove(Integer.valueOf(1)));eq("[2]",list.toString());
        begin("API07","boundary","空列表/不可变列表");expect(NoSuchElementException.class,()->Collections.min(List.<Integer>of()));expect(UnsupportedOperationException.class,()->List.of(1).add(2));eq(-1,Collections.binarySearch(new ArrayList<Integer>(),1));

        begin("API08","normal","Tree导航");
        TreeMap<Integer,Integer> tm=new TreeMap<>();TreeSet<Integer> ts=new TreeSet<>();for(int x:new int[]{2,5,9}){tm.put(x,x);ts.add(x);}
        eq(2,tm.firstKey());eq(9,tm.lastKey());eq(5,tm.floorKey(5));eq(9,tm.ceilingKey(6));eq(2,tm.lowerKey(5));eq(9,tm.higherKey(5));
        eq(2,ts.first());eq(9,ts.last());eq(5,ts.floor(5));eq(9,ts.ceiling(6));eq(2,ts.lower(5));eq(9,ts.higher(5));
        begin("API08","boundary","无邻点/空树");ok(tm.lowerKey(2)==null&&ts.higher(9)==null);expect(NoSuchElementException.class,()->new TreeMap<Integer,Integer>().firstKey());expect(NoSuchElementException.class,()->new TreeSet<Integer>().last());

        begin("API09","normal","Math/BigInteger");
        eq(3,Math.abs(-3));eq(2,Math.min(2,3));eq(3,Math.max(2,3));ok(Math.sqrt(9)==3);ok(Math.pow(2,10)==1024);ok(Math.ceil(-1.2)==-1&&Math.floor(-1.2)==-2);
        BigInteger bi=BigInteger.valueOf(7),three=new BigInteger("3");eq("10",bi.add(three).toString());eq("4",bi.subtract(three).toString());eq("21",bi.multiply(three).toString());eq("2",bi.divide(three).toString());eq("1",bi.mod(three).toString());eq("7",bi.toString());eq(7,bi.longValueExact());eq("1",bi.gcd(three).toString());eq("24",BigInteger.TWO.modPow(BigInteger.TEN,BigInteger.valueOf(1000)).toString());
        begin("API09","boundary","最小整数/精确转换/负除法");eq(Integer.MIN_VALUE,Math.abs(Integer.MIN_VALUE));eq(Long.MIN_VALUE,Math.abs(Long.MIN_VALUE));eq("-2",BigInteger.valueOf(-7).divide(three).toString());eq("2",BigInteger.valueOf(-7).mod(three).toString());expect(ArithmeticException.class,()->BigInteger.valueOf(Long.MAX_VALUE).add(BigInteger.ONE).longValueExact());

        begin("API10","normal","位运算");
        eq(1,5&3);eq(7,5|3);eq(6,5^3);eq(-6,~5);eq(2,Integer.bitCount(5));eq(3,Integer.numberOfTrailingZeros(8));eq(4,Integer.highestOneBit(7));eq(2,Integer.lowestOneBit(6));eq(-1,-1>>1);eq(Integer.MAX_VALUE,-1>>>1);
        long mask=0;mask|=1L<<63;ok((mask&(1L<<63))!=0);mask&=~(1L<<63);eq(0,mask);int count=0;for(int sub=5;;sub=(sub-1)&5){count++;if(sub==0)break;}eq(4,count);
        begin("API10","boundary","0/符号位/移位掩码");eq(32,Integer.bitCount(-1));eq(32,Integer.numberOfTrailingZeros(0));eq(0,Integer.lowestOneBit(0));eq(Integer.MIN_VALUE,Integer.highestOneBit(-1));eq(1,1<<32);eq(1,1L<<64);

        begin("API11","normal","安全比较与双关键字");
        Pair[] pairs={new Pair(1,3),new Pair(0,9),new Pair(1,2)};Comparator<Pair> cmp=Comparator.comparingInt(Pair::x).thenComparingInt(Pair::y);Arrays.sort(pairs,cmp);eq(0,pairs[0].x());eq(2,pairs[1].y());List<Pair> lp=new ArrayList<>(Arrays.asList(pairs));lp.sort(cmp.reversed());eq(3,lp.get(0).y());
        begin("API11","boundary","极值比较");ok(Integer.compare(Integer.MIN_VALUE,Integer.MAX_VALUE)<0);ok(Long.compare(Long.MIN_VALUE,Long.MAX_VALUE)<0);eq(0,cmp.compare(new Pair(1,2),new Pair(1,2)));

        begin("API12","normal","字符/数值/进制转换");
        eq(123,Integer.parseInt("123"));eq(10000000000L,Long.parseLong("10000000000"));eq("123",String.valueOf(123));eq("123",Integer.toString(123));ok(Character.isDigit('7'));ok(Character.isLetter('中'));eq('a',Character.toLowerCase('A'));eq(7,'7'-'0');eq('7',(char)('0'+7));eq(255,Integer.parseInt("ff",16));eq("11111111",Integer.toString(255,2));
        begin("API12","boundary","Unicode数字与溢出");ok(Character.isDigit('７'));eq(7,Character.digit('７',10));expect(NumberFormatException.class,()->Integer.parseInt("2147483648"));expect(NumberFormatException.class,()->Long.parseLong(""));
    }
}

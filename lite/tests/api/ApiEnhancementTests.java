import java.io.*;
import java.util.*;
import java.util.regex.*;
import java.math.BigInteger;

/** 本轮仅测试新增API行为；不执行算法回归或随机对拍。 */
public class ApiEnhancementTests extends Checks {
    record Item(int score, int id) {}
    static void stringsAndRegex() {
        begin("API03","update","字面替换、正则替换、双quote和分组");
        String s="a.b.a";
        eq("a-b-a",s.replace(".","-"));eq("a.b.a",s);
        eq("xbx","aba".replace('a','x'));
        eq("a# b#","a1 b22".replaceAll("\\d+","#"));
        eq("a# b22","a1 b22".replaceFirst("\\d+","#"));
        eq("12-ab","ab12".replaceAll("([a-z]+)(\\d+)","$2-$1"));
        String value="$5\\x";
        eq("a$5\\xb","a.b".replaceAll(Pattern.quote("."),Matcher.quoteReplacement(value)));
        eq("a$5\\xb","a.b".replace(".",value));
        eq("12","x12".replaceAll("x(?<num>\\d+)","${num}"));
        begin("API03","update","split正limit、负limit、首尾空项与动态分隔");
        String[] fields="a,,b,".split(",");eq(3,fields.length);eq("",fields[1]);
        fields="a,,b,".split(",",-1);eq(4,fields.length);eq("",fields[3]);
        fields="a,,b,".split(",",2);eq(2,fields.length);eq(",b,",fields[1]);
        fields=",a".split(",");eq(2,fields.length);eq("",fields[0]);
        fields="".split(",");eq(1,fields.length);eq("",fields[0]);
        fields="abc".split("(?=a)");eq(1,fields.length);eq("abc",fields[0]);
        eq(3,"red|green|blue".split("\\|").length);
        eq(2,"a\\b".split("\\\\").length);
        eq(2,"a.b".split(Pattern.quote(".")).length);
        String line="  a\tb  ";fields=line.isBlank()?new String[0]:line.strip().split("\\s+");eq(2,fields.length);eq("b",fields[1]);
        begin("API03","update","Java17双层转义、字符类、数量、标志和锚点");
        eq(1,"a\tb".split("\s+").length); // Java17中\s字符串转义为普通空格
        eq(2,"a\tb".split("\\s+").length);
        ok(!"７".matches("\\d+"));ok("７".matches("(?U)\\d+"));
        ok("a_9".matches("\\w+"));ok("中".matches("(?U)\\w+"));
        ok("a".matches("[a-zA-Z_]"));ok("x".matches("[^0-9]"));
        ok("".matches("a*"));ok(!"".matches("a+"));ok("".matches("a?"));
        ok("123".matches("\\d{3}"));ok("1234".matches("\\d{2,4}"));
        ok("dog".matches("(?:cat|dog)"));ok("abab".matches("(?:ab)+"));
        ok("ABC".matches("(?i)abc"));ok(!"\n".matches("."));ok("\n".matches("(?s)."));
        ok(Pattern.compile("(?m)^x$").matcher("a\nx\nb").find());
        ok("abc".matches("\\Aabc\\z"));ok(!"abc\n".matches("\\Aabc\\z"));
        ok(Pattern.compile("\\bcat\\b").matcher("cat scat").find());
        Matcher greedy=Pattern.compile("<.*>").matcher("<a><b>");ok(greedy.find());eq("<a><b>",greedy.group());
        Matcher reluctant=Pattern.compile("<.*?>").matcher("<a><b>");ok(reluctant.find());eq("<a>",reluctant.group());
        expect(PatternSyntaxException.class,()->Pattern.compile("["));
        begin("API03","update","matches/find/lookingAt、分组、边界与reset状态");
        Pattern p=Pattern.compile("([A-Za-z]+)=([+-]?\\d+)");Matcher m=p.matcher("x=-12; y=7");
        expect(IllegalStateException.class,()->m.group());ok(m.find());eq("x",m.group(1));eq(-12,Long.parseLong(m.group(2)));eq(0,m.start());eq(5,m.end());eq("x=-12",m.group());
        ok(m.find());eq("y",m.group(1));eq(7,Long.parseLong(m.group(2)));ok(!m.find());
        m.reset("z=8");expect(IllegalStateException.class,()->m.start());ok(m.matches());eq("8",m.group(2));
        ok(!Pattern.compile("\\d+").matcher("a12b").matches());ok(Pattern.compile("\\d+").matcher("a12b").find());
        ok(Pattern.compile("\\d+").matcher("12ab").lookingAt());ok(!Pattern.compile("\\d+").matcher("a12").lookingAt());
        Matcher optional=Pattern.compile("(a)?(b*)").matcher("");ok(optional.matches());ok(optional.group(1)==null);eq("",optional.group(2));
        begin("API03","update","普通字符串补充与StringBuilder范围/容量");
        ok(" \t".isBlank());ok(!" \t".isEmpty());ok("prefix.txt".contains("fix"));ok("prefix.txt".startsWith("pre"));ok("prefix.txt".endsWith(".txt"));
        eq(2,"ababa".indexOf("ab",1));eq(4,"ababa".lastIndexOf('a'));
        eq("　x　","　x　".trim());eq("x","　x　".strip());eq("x　","　x　".stripLeading());eq("　x","　x　".stripTrailing());
        eq("i","I".toLowerCase(Locale.ROOT));eq("ABC","abc".toUpperCase(Locale.ROOT));ok("Ab".equalsIgnoreCase("aB"));
        eq("ababab","ab".repeat(3));eq("a,b",String.join(",",List.of("a","b")));eq("a,null",String.join(",",Arrays.asList("a",null)));
        eq("ab",new String(new char[]{'a','b'}));expect(IllegalArgumentException.class,()->"x".repeat(-1));
        StringBuilder sb=new StringBuilder(100);eq(0,sb.length());sb.ensureCapacity(200);ok(sb.capacity()>=200);
        sb.append("ab").insert(1,"XY");eq("aXYb",sb.toString());sb.delete(1,3);eq("ab",sb.toString());sb.replace(0,1,"zz");eq("zzb",sb.toString());
        eq(0,sb.indexOf("zz"));eq(2,sb.lastIndexOf("b"));eq('z',sb.charAt(1));String snapshot=sb.toString();sb.setLength(0);eq("zzb",snapshot);sb.setLength(2);eq(0,sb.charAt(0));
        sb.setLength(0);sb.append(new char[]{'a','b'});eq("ab",sb.toString());ok(!sb.equals(new StringBuilder("ab")));ok(sb.toString().equals(new StringBuilder("ab").toString()));
    }
    static void containers() {
        begin("API02","update","区间版数组API、视图、深浅拷贝");
        int[] a={9,3,1,8};Arrays.sort(a,1,3);arr(new int[]{9,1,3,8},a);Arrays.fill(a,1,3,-1);arr(new int[]{9,-1,-1,8},a);
        arr(new int[]{2,3,0,0},Arrays.copyOfRange(new int[]{1,2,3},1,5));ok(Arrays.deepEquals(new int[][]{{1}},new int[][]{{1}}));
        ok(Arrays.compare(new int[]{1,2},new int[]{1,3})<0);eq(-1,Arrays.mismatch(new int[]{1},new int[]{1}));eq(1,Arrays.mismatch(new int[]{1},new int[]{1,2}));
        Integer[] boxed={1,2};List<Integer> view=Arrays.asList(boxed);view.set(0,9);eq(9,boxed[0]);boxed[1]=8;eq(8,view.get(1));expect(UnsupportedOperationException.class,()->view.add(3));
        eq(1,Arrays.asList(new int[]{1,2}).size());List<Integer> editable=new ArrayList<>(view);editable.add(7);eq(3,editable.size());
        begin("API05","update","堆对象不自动重排、复制容器");
        PriorityQueue<int[]> heap=new PriorityQueue<>(Comparator.comparingInt(x->x[0]));int[] first={1},second={2};heap.offer(first);heap.offer(second);second[0]=0;ok(heap.peek()==first);
        PriorityQueue<int[]> copied=new PriorityQueue<>(heap);eq(2,copied.size());copied.poll();eq(2,heap.size());ok(copied.peek()==second); // 元素引用共享
        begin("API06","update","Map的null、条件写删、merge/compute、视图");
        Map<String,Integer> map=new HashMap<>();map.put("a",null);ok(map.getOrDefault("a",9)==null);map.putIfAbsent("a",3);eq(3,map.get("a"));ok(!map.remove("a",4));ok(map.replace("a",3,5));eq(5,map.replace("a",7));ok(!map.containsKey("missing"));ok(map.replace("missing",2)==null);
        map.merge("a",1,(oldV,addV)->null);ok(!map.containsKey("a"));map.put("a",null);map.merge("a",2,Integer::sum);eq(2,map.get("a"));
        int[] calls={0};ok(map.computeIfAbsent("n",k->{calls[0]++;return null;})==null);ok(!map.containsKey("n"));map.computeIfAbsent("n",k->{calls[0]++;return 6;});eq(2,calls[0]);eq(6,map.get("n"));
        map.keySet().remove("a");ok(!map.containsKey("a"));map.values().remove(6);ok(map.isEmpty());map.put(null,1);eq(1,map.get(null));Set<String> set=new HashSet<>();ok(set.add(null));ok(!set.add(null));
        begin("API07","update","List批量操作、子视图、不可变与只读视图");
        List<Integer> list=new ArrayList<>(List.of(1,-2,3));list.addAll(List.of(4,3));ok(list.contains(4));eq(2,list.indexOf(3));list.removeIf(x->x<0);list.replaceAll(x->x*2);eq("[2, 6, 8, 6]",list.toString());eq(4,list.toArray(new Integer[0]).length);
        Collections.swap(list,0,1);eq(6,list.get(0));eq(2,Collections.frequency(list,6));Collections.fill(list,1);eq("[1, 1, 1, 1]",list.toString());
        list=new ArrayList<>(List.of(1,2,3,4));List<Integer> sub=list.subList(1,3);sub.set(0,8);eq(8,list.get(1));List<Integer> independent=new ArrayList<>(sub);sub.clear();eq("[1, 4]",list.toString());eq("[8, 3]",independent.toString());
        List<Integer> parent=new ArrayList<>(List.of(1,2));List<Integer> stale=parent.subList(0,1);parent.add(3);expect(ConcurrentModificationException.class,()->stale.size());
        List<Integer> live=Collections.unmodifiableList(parent);List<Integer> snapshot=List.copyOf(parent);parent.add(4);eq(4,live.size());eq(3,snapshot.size());expect(UnsupportedOperationException.class,()->live.add(5));expect(NullPointerException.class,()->List.copyOf(Arrays.asList(1,null)));
        List<Integer> removable=new ArrayList<>(List.of(-1,2,-3));for(Iterator<Integer> it=removable.iterator();it.hasNext();)if(it.next()<0)it.remove();eq("[2]",removable.toString());
        removable.addAll(List.of(3,4));removable.removeAll(Set.of(3));eq("[2, 4]",removable.toString());removable.retainAll(Set.of(4));eq("[4]",removable.toString());
        StringBuilder common=new StringBuilder();List<StringBuilder> repeated=Collections.nCopies(2,common);ok(repeated.get(0)==repeated.get(1));
        begin("API08","update","有序导航取出、范围/反向活视图");
        TreeMap<Integer,String> tree=new TreeMap<>();ok(tree.firstEntry()==null&&tree.lastEntry()==null&&tree.pollFirstEntry()==null);
        tree.put(1,"a");tree.put(3,"b");tree.put(5,"c");eq(3,tree.floorEntry(4).getKey());eq(5,tree.ceilingEntry(4).getKey());
        NavigableMap<Integer,String> middle=tree.subMap(1,true,5,false);middle.put(3,"changed");eq("changed",tree.get(3));expect(IllegalArgumentException.class,()->middle.put(5,"outside"));
        eq(1,tree.headMap(3,false).size());eq(2,tree.tailMap(3,true).size());middle.clear();eq(1,tree.size());eq(5,tree.pollLastEntry().getKey());ok(tree.isEmpty());
        TreeSet<Integer> ts=new TreeSet<>(List.of(1,3,5));NavigableSet<Integer> descending=ts.descendingSet();eq(5,descending.first());eq(3,descending.floor(2));ts.subSet(1,true,5,false).clear();eq(5,ts.pollFirst());ok(ts.pollLast()==null);
    }
    static void numbers() throws Exception {
        begin("API01","update","字符write、Tokenizer、固定Locale格式化");
        StringWriter out=new StringWriter();out.write(65);out.write("123");eq("A123",out.toString());StringTokenizer st=new StringTokenizer(",,a,",",");eq(1,st.countTokens());eq("a",st.nextToken());ok(!st.hasMoreTokens());eq("1.25",String.format(Locale.ROOT,"%.2f",1.25));
        BufferedReader br=new BufferedReader(new StringReader("x"));eq('x',br.read());eq(-1,br.read());
        begin("API09","update","舍入、精确算术、BigInteger除法与转换");
        eq(-2,-7/3);eq(-1,-7%3);eq(-3,Math.floorDiv(-7,3));eq(2,Math.floorMod(-7,3));eq(-1,Math.round(-1.5));
        eq(7,Math.addExact(3,4));eq(-1,Math.subtractExact(3,4));eq(12,Math.multiplyExact(3,4));eq(8,Math.toIntExact(8L));expect(ArithmeticException.class,()->Math.addExact(Integer.MAX_VALUE,1));expect(ArithmeticException.class,()->Math.multiplyExact(Long.MAX_VALUE,2));expect(ArithmeticException.class,()->Math.toIntExact(Long.MAX_VALUE));
        ok(!Double.isFinite(Double.parseDouble("Infinity")));ok(Double.isNaN(Double.parseDouble("NaN")));ok(Double.compare(1,2)<0);
        BigInteger a=BigInteger.valueOf(-7),m=BigInteger.valueOf(3);BigInteger[] qr=a.divideAndRemainder(m);eq("-2",qr[0].toString());eq("-1",qr[1].toString());eq("-1",a.remainder(m).toString());eq("2",a.mod(m).toString());
        eq(-1,a.signum());eq("7",a.abs().toString());eq("7",a.negate().toString());eq("3",a.max(m).toString());eq("-7",a.min(m).toString());ok(a.compareTo(m)<0);ok(a.equals(new BigInteger("-7")));
        eq("1024",BigInteger.TWO.pow(10).toString());eq("7",BigInteger.valueOf(3).modInverse(BigInteger.TEN).toString());expect(ArithmeticException.class,()->BigInteger.TWO.modInverse(BigInteger.valueOf(4)));
        eq(4,BigInteger.TEN.bitLength());ok(BigInteger.TEN.testBit(1));eq("40",BigInteger.TEN.shiftLeft(2).toString());eq(10,BigInteger.TEN.intValueExact());expect(ArithmeticException.class,()->BigInteger.ONE.shiftLeft(40).intValueExact());
        begin("API11","update","混合升降序与null位置");
        Comparator<Item> cmp=Comparator.comparingInt(Item::score).reversed().thenComparingInt(Item::id);Item[] items={new Item(1,2),new Item(3,2),new Item(3,1)};Arrays.sort(items,cmp);eq(3,items[0].score());eq(1,items[0].id());eq(1,items[2].score());
        Integer[] nullable={1,null,3};Arrays.sort(nullable,Comparator.nullsLast(Comparator.reverseOrder()));eq(3,nullable[0]);ok(nullable[2]==null);Arrays.sort(nullable,Comparator.nullsLast(Comparator.<Integer>naturalOrder()).reversed());ok(nullable[0]==null);
        begin("API12","update","无符号位模式、进制、数字转换与码点");
        eq(5,Integer.parseInt("101",2));expect(NumberFormatException.class,()->Integer.parseInt(" 12 "));
        int unsigned=Integer.parseUnsignedInt("4294967295");eq(-1,unsigned);eq("4294967295",Integer.toUnsignedString(unsigned));long unsignedLong=Long.parseUnsignedLong("18446744073709551615");eq(-1,unsignedLong);eq("18446744073709551615",Long.toUnsignedString(unsignedLong));
        ok(Double.parseDouble("1.25e2")==125.0);eq(15,Character.digit('f',16));eq(-1,Character.digit('z',10));eq('f',Character.forDigit(15,16));eq(0,Character.forDigit(20,16));
        String face="\uD83D\uDE00";eq(2,face.length());eq(1,face.codePointCount(0,face.length()));eq(0x1F600,face.codePointAt(0));eq(2,Character.charCount(face.codePointAt(0)));
    }
    public static void main(String[] args) throws Exception { stringsAndRegex();containers();numbers();report(); }
}

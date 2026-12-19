import java.util.*;
public class J03 {
    record Pair(int first, int second) {
    }
    record Edge(int from, int to, long weight) {
    }
    record Node(int vertex, long distance) {
    }
    static String demonstrate() {
        int[] a = {
            3, 1, 2
        };
        Arrays.sort(a);
        Pair[] p = {
            new Pair(1, 2), new Pair(1, 1)
        };
        Arrays.sort(p, Comparator.comparingInt(Pair::first).thenComparingInt(Pair::second));
        ArrayList<Integer> list = new ArrayList<>(List.of(2, 1));
        list.sort(Integer::compare);
        ArrayDeque<Integer> queue = new ArrayDeque<>();
        queue.addLast(4);
        int front = queue.removeFirst();
        queue.push(9);
        int top = queue.pop();
        PriorityQueue<Node> heap = new PriorityQueue<>(Comparator.comparingLong(Node::distance));
        heap.add(new Node(0, Long.MAX_VALUE));
        heap.add(new Node(1, -1));
        HashMap<String, Integer> count = new HashMap<>();
        count.merge("x", 1, Integer::sum);
        HashSet<String> seen = new HashSet<>();
        seen.add(new String("x"));
        TreeMap<Integer, String> map = new TreeMap<>();
        map.put(3, "v");
        TreeSet<Integer> set = new TreeSet<>(List.of(1, 3));
        if (!"x".equals(new String("x")) || !seen.contains("x") || top != 9 || count.get("x") != 1 || map.floorKey(4) != 3) throw new AssertionError();
        return a[0] + " " + p[0].second() + " " + front + " " + heap.remove().vertex() + " " + set.ceiling(2);
    }
    public static void main(String[] args) throws Exception {
        System.out.println(demonstrate());
    }
}

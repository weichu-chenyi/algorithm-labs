import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Deque;
import java.util.List;
import java.util.Random;

/**
 * 二叉树中序遍历：同一个算法的四种写法。
 *
 *   0. rec         —— 递归版（起点）
 *   1. iterFrame   —— 按四步法机械翻译（保证对，但笨）
 *   2. iterClassic —— 从 1 化简出来的经典写法（教科书上那段）
 *   3. iterMarker  —— 另一种通用技巧：颜色/标记法，不用推 pc
 *
 * 关键结论：
 *   中序的第二次递归调用是【尾调用】，所以右子树不需要"回到我"，
 *   帧可以退化成"一个节点"，于是 pc 和 Frame 类全都消失了。
 */
public class InorderTraversal {

    static class Node {
        final int val;
        Node left, right;
        Node(int v) { val = v; }
    }

    // ============================================================
    // 0. 递归版
    // ============================================================
    static void rec(Node t, List<Integer> out) {
        if (t == null) return;
        rec(t.left, out);       // [1]
        out.add(t.val);         // 访问：夹在两次调用之间
        rec(t.right, out);      // [2]
    }

    // ============================================================
    // 1. 机械翻译版：Frame + pc
    //    pc: 0=刚进入  1=左子树回来了  2=右子树回来了  3=结束
    //    没有返回值 —— 结果是靠 out.add 这个副作用收集的，
    //    所以不需要 ret 字段，也不需要 childRet。
    // ============================================================
    static class Frame {
        Node node;
        int pc;
        Frame(Node n) { this.node = n; }
    }

    static void iterFrame(Node root, List<Integer> out) {
        Deque<Frame> st = new ArrayDeque<>();
        st.push(new Frame(root));

        while (!st.isEmpty()) {
            Frame f = st.peek();
            switch (f.pc) {
                case 0: {                                   // 刚进入
                    if (f.node == null) { f.pc = 3; }
                    else { f.pc = 1; st.push(new Frame(f.node.left)); }
                    break;
                }
                case 1: {                                   // 左子树回来了
                    out.add(f.node.val);                    // ← 访问在这里
                    f.pc = 2;
                    st.push(new Frame(f.node.right));
                    break;
                }
                case 2: {                                   // 右子树回来了
                    f.pc = 3;                               // ← 这里什么都没干（重点！）
                    break;
                }
                case 3: {
                    st.pop();
                    break;
                }
            }
        }
    }

    // ============================================================
    // 2. 经典写法：从 1 化简而来
    //    栈里只剩"左子树已走完、但还没访问"的节点 = 根到 cur 的路径
    // ============================================================
    static void iterClassic(Node root, List<Integer> out) {
        Deque<Node> st = new ArrayDeque<>();
        Node cur = root;
        while (cur != null || !st.isEmpty()) {
            while (cur != null) {       // 一路向左，边压栈 —— 对应 case 0 的循环
                st.push(cur);
                cur = cur.left;
            }
            cur = st.pop();             // 左边空了，栈顶就是该访问的 —— 对应 case 1 的访问
            out.add(cur.val);
            cur = cur.right;            // 转向右子树（尾调用，不再压帧）
        }
    }

    // ============================================================
    // 3. 标记法：不推 pc，靠"入栈顺序 = 输出顺序的反向"
    // ============================================================
    static class Item {
        final Node node;
        final boolean visited;
        Item(Node n, boolean v) { node = n; visited = v; }
    }

    static void iterMarker(Node root, List<Integer> out) {
        Deque<Item> st = new ArrayDeque<>();
        st.push(new Item(root, false));
        while (!st.isEmpty()) {
            Item it = st.pop();
            if (it.node == null) continue;
            if (it.visited) {                  // 第二次碰到，才输出
                out.add(it.node.val);
                continue;
            }
            st.push(new Item(it.node.right, false));  // ③ 最后处理
            st.push(new Item(it.node, true));         // ② 中间输出自己
            st.push(new Item(it.node.left, false));   // ① 最先处理
        }
    }

    // ============================================================
    // 跟踪：机械版每访问一个节点时，栈里长什么样
    // ============================================================
    static void traceFrame(Node root) {
        Deque<Frame> st = new ArrayDeque<>();
        st.push(new Frame(root));
        while (!st.isEmpty()) {
            Frame f = st.peek();
            switch (f.pc) {
                case 0 -> {
                    if (f.node == null) f.pc = 3;
                    else { f.pc = 1; st.push(new Frame(f.node.left)); }
                }
                case 1 -> {
                    System.out.printf("  访问 %d   栈(底→顶) = %s%n", f.node.val, path(st));
                    f.pc = 2;
                    st.push(new Frame(f.node.right));
                }
                case 2 -> f.pc = 3;
                case 3 -> st.pop();
            }
        }
    }

    /** 把栈里所有非 null 的节点值列出来，底 → 顶 */
    static String path(Deque<Frame> st) {
        List<Integer> v = new ArrayList<>();
        for (var it = st.descendingIterator(); it.hasNext(); ) {
            Frame f = it.next();
            if (f.node != null) v.add(f.node.val);
        }
        return v.toString();
    }

    // ============================================================
    // 辅助
    // ============================================================
    /** 按层序（LeetCode 风格）建树，null 表示空位 */
    static Node build(Integer... a) {
        if (a.length == 0 || a[0] == null) return null;
        Node root = new Node(a[0]);
        Deque<Node> q = new ArrayDeque<>();
        q.add(root);
        int i = 1;
        while (!q.isEmpty() && i < a.length) {
            Node cur = q.poll();
            if (i < a.length) {
                if (a[i] != null) { cur.left = new Node(a[i]); q.add(cur.left); }
                i++;
            }
            if (i < a.length) {
                if (a[i] != null) { cur.right = new Node(a[i]); q.add(cur.right); }
                i++;
            }
        }
        return root;
    }

    /** 随机二叉搜索树 */
    static Node randomBst(int n, Random rnd) {
        List<Integer> v = new ArrayList<>();
        for (int i = 0; i < n; i++) v.add(i);
        java.util.Collections.shuffle(v, rnd);
        Node root = null;
        for (int x : v) root = insert(root, x);
        return root;
    }

    static Node insert(Node t, int x) {
        if (t == null) return new Node(x);
        if (x < t.val) t.left = insert(t.left, x); else t.right = insert(t.right, x);
        return t;
    }

    /** 一条全是左孩子的链，深度 = n */
    static Node leftChain(int n) {
        Node root = new Node(0), cur = root;
        for (int i = 1; i < n; i++) { cur.left = new Node(i); cur = cur.left; }
        return root;
    }

    static boolean same(List<Integer> a, List<Integer> b) { return a.equals(b); }

    // ============================================================
    public static void main(String[] args) {
        // ---- 1. 四种写法对拍 ----
        System.out.println("===== 四种写法对拍 =====");
        Node t = build(4, 2, 6, 1, 3, 5, 7);

        List<Integer> a = new ArrayList<>(), b = new ArrayList<>(),
                      c = new ArrayList<>(), d = new ArrayList<>();
        rec(t, a);
        iterFrame(t, b);
        iterClassic(t, c);
        iterMarker(t, d);

        System.out.println("递归      : " + a);
        System.out.println("机械翻译  : " + b + (same(a, b) ? "   OK" : "   FAIL"));
        System.out.println("经典写法  : " + c + (same(a, c) ? "   OK" : "   FAIL"));
        System.out.println("标记法    : " + d + (same(a, d) ? "   OK" : "   FAIL"));

        // ---- 2. 机械版访问时栈的样子 ----
        System.out.println("\n===== 机械翻译版：每访问一个节点，栈里是什么 =====");
        System.out.println("（树：4 为根，2/6 为子，1/3/5/7 为叶）");
        traceFrame(t);

        System.out.println("\n看懂这张表，经典写法就自己出来了：");
        System.out.println("  「访问 x 时，栈 = 根到 x 的路径」，所以栈里根本不需要 pc，只需要节点。");

        // ---- 3. 随机树大规模对拍 ----
        System.out.println("\n===== 随机 BST 对拍（200 棵）=====");
        Random rnd = new Random(2024);
        int ok = 0;
        for (int k = 0; k < 200; k++) {
            Node r = randomBst(1 + rnd.nextInt(60), rnd);
            List<Integer> x = new ArrayList<>(), y = new ArrayList<>(), z = new ArrayList<>();
            rec(r, x); iterClassic(r, y); iterMarker(r, z);
            if (x.equals(y) && x.equals(z)) ok++;
        }
        System.out.println("通过 " + ok + "/200");

        // ---- 4. 深左链：递归爆栈，手写栈不会 ----
        System.out.println("\n===== 10 万层左斜链 =====");
        Node deep = leftChain(100_000);
        List<Integer> big = new ArrayList<>();
        iterClassic(deep, big);
        System.out.println("经典写法：访问了 " + big.size() + " 个节点，首尾 = " + big.get(0) + " .. " + big.get(big.size() - 1));
        try {
            List<Integer> tmp = new ArrayList<>();
            rec(deep, tmp);
            System.out.println("递归版：居然没爆栈");
        } catch (StackOverflowError e) {
            System.out.println("递归版：StackOverflowError（深度 10 万）");
        }
    }
}

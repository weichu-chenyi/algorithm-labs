import java.util.ArrayDeque;
import java.util.Deque;

/**
 * 例子 2：二叉树高度 —— 真正的"帧"：两次递归调用 + 暂存第一个结果。
 *
 *       int h(node):
 *           if (node == null) return 0;
 *           int l = h(node.left);     // 调用点 ①
 *           int r = h(node.right);    // 调用点 ②
 *           return 1 + max(l, r);
 *
 * 两个调用点 -> 帧里需要 pc ∈ {0,1,2,3}，并且需要 l 这个"临时变量"活着。
 * 这一句是重点：递归版里 `int l` 是局部变量，它跨越了第二次调用，所以必须进帧。
 */
public class TreeHeight {

    static class Node {
        final int val;
        Node left, right;
        Node(int v) { val = v; }
    }

    // ==================== 递归版 ====================
    static int rec(Node t) {
        if (t == null) return 0;
        int l = rec(t.left);
        int r = rec(t.right);
        return 1 + Math.max(l, r);
    }

    // ==================== 手写栈版 ====================
    static class Frame {
        Node node;
        int pc;       // 0=刚进入  1=左边回来了  2=右边回来了  3=准备 return
        int leftH;    // 对应递归版里的 `int l`，必须跨调用点存活
        int ret;

        Frame(Node node) { this.node = node; }
    }

    static int iter(Node root) {
        Deque<Frame> stack = new ArrayDeque<>();
        stack.push(new Frame(root));
        int childRet = 0;

        while (!stack.isEmpty()) {
            Frame f = stack.peek();
            switch (f.pc) {
                case 0: {                       // 刚进入
                    if (f.node == null) {
                        f.ret = 0;
                        f.pc = 3;
                    } else {
                        f.pc = 1;               // 记下"左子树回来后从 1 继续"
                        stack.push(new Frame(f.node.left));
                    }
                    break;
                }
                case 1: {                       // 左子树回来了
                    f.leftH = childRet;         // 存住 int l
                    f.pc = 2;                   // 下一个恢复点是 2
                    stack.push(new Frame(f.node.right));
                    break;
                }
                case 2: {                       // 右子树回来了
                    f.ret = 1 + Math.max(f.leftH, childRet);
                    f.pc = 3;
                    break;
                }
                case 3: {                       // return
                    stack.pop();
                    childRet = f.ret;
                    break;
                }
            }
        }
        return childRet;
    }

    // ==================== 辅助：建树 ====================
    /** 一棵完全平衡的树，高度为 h */
    static Node balanced(int h, int[] counter) {
        if (h == 0) return null;
        Node n = new Node(counter[0]++);
        n.left = balanced(h - 1, counter);
        n.right = balanced(h - 1, counter);
        return n;
    }

    /** 一条长度为 depth 的"斜树"（每个节点只有左孩子），高度 = depth */
    static Node chain(int depth) {
        Node root = new Node(0), cur = root;
        for (int i = 1; i < depth; i++) {
            cur.left = new Node(i);
            cur = cur.left;
        }
        return root;
    }

    public static void main(String[] args) {
        // 1) 普通规模：两种写法结果必须一致
        for (int h = 0; h <= 8; h++) {
            Node t = balanced(h, new int[]{0});
            int a = rec(t), b = iter(t);
            System.out.printf("高度=%2d  rec=%d iter=%d %s%n", h, a, b, a == b ? "OK" : "FAIL");
        }

        // 2) 为什么要有手写栈：深链上递归会爆栈，显式栈不会
        int depth = 200_000;
        Node deep = chain(depth);
        System.out.println("\n--- 深度 " + depth + " 的斜树 ---");
        try {
            System.out.println("递归版: " + rec(deep));
        } catch (StackOverflowError e) {
            System.out.println("递归版: StackOverflowError（JVM 调用栈只有 ~1MB）");
        }
        System.out.println("手写栈: " + iter(deep) + "  （栈帧在堆上，可以到几百万）");
    }
}

import java.util.Scanner;

public class HuffmanTree {
    private static class Node {
        final long weight;
        int parent = -1;
        int left = -1;
        int right = -1;

        Node(long weight) {
            this.weight = weight;
        }
    }

    private static Node[] createTable(long[] weights) {
        int count = weights.length;
        int size = count == 0 ? 0 : Math.toIntExact(2L * count - 1);
        Node[] tree = new Node[size];
        for (int i = 0; i < count; i++) {
            tree[i] = new Node(weights[i]);
        }
        return tree;
    }

    private static int selectMinimum(Node[] tree, int end, int excluded) {
        int min = -1;
        for (int i = 0; i < end; i++) {
            if (i != excluded && tree[i].parent == -1
                    && (min == -1 || tree[i].weight < tree[min].weight)) {
                min = i;
            }
        }
        // 相同权值保留先扫到的下标，保证编码结果固定。
        return min;
    }

    private static long buildTree(Node[] tree, int leafCount) {
        long wpl = 0;
        for (int i = leafCount; i < tree.length; i++) {
            int left = selectMinimum(tree, i, -1);
            int right = selectMinimum(tree, i, left);
            long weight = Math.addExact(tree[left].weight, tree[right].weight);
            tree[i] = new Node(weight);
            tree[i].left = left;
            tree[i].right = right;
            tree[left].parent = i;
            tree[right].parent = i;
            // 每次合并让两棵子树里的所有叶子各多走一条边。
            wpl = Math.addExact(wpl, weight);
        }
        return wpl;
    }

    private static String[] buildCodes(Node[] tree, int leafCount) {
        String[] codes = new String[leafCount];
        for (int i = 0; i < leafCount; i++) {
            StringBuilder path = new StringBuilder();
            int current = i;
            while (tree[current].parent != -1) {
                int parent = tree[current].parent;
                path.append(tree[parent].left == current ? '0' : '1');
                current = parent;
            }
            // 回溯时得到的是从叶子到根的顺序，所以要反转。
            codes[i] = path.length() == 0 ? "0" : path.reverse().toString();
        }
        return codes;
    }

    private static long[] readWeights(Scanner input) {
        if (!input.hasNextInt()) {
            throw new IllegalArgumentException("请输入整数形式的叶子数量");
        }
        int count = input.nextInt();
        if (count < 0 || count > Integer.MAX_VALUE / 2 + 1) {
            throw new IllegalArgumentException("叶子数量超出结点数组可表示的范围");
        }
        long[] weights = new long[count];
        for (int i = 0; i < count; i++) {
            if (!input.hasNextLong()) {
                throw new IllegalArgumentException("缺少权值或权值超出 long 范围");
            }
            weights[i] = input.nextLong();
            if (weights[i] < 0) {
                throw new IllegalArgumentException("权值必须是非负整数");
            }
        }
        return weights;
    }

    private static void printResult(long wpl, String[] codes) {
        System.out.println(wpl);
        for (String code : codes) {
            System.out.println(code);
        }
    }

    public static void main(String[] args) {
        try (Scanner input = new Scanner(System.in)) {
            if (!input.hasNext()) {
                return;
            }
            long[] weights = readWeights(input);
            Node[] tree = createTable(weights);
            long wpl = buildTree(tree, weights.length);
            String[] codes = buildCodes(tree, weights.length);
            printResult(wpl, codes);
        } catch (IllegalArgumentException e) {
            System.err.println(e.getMessage());
        } catch (ArithmeticException e) {
            System.err.println("结点权值或带权路径长度超出 long 范围");
        }
    }
}

import java.util.ArrayDeque;
import java.util.Arrays;
import java.util.Deque;

/**
 * 例子 3：归并排序 —— 没有返回值，但"调用之后还有活干"。
 *
 * 这是很典型的一类：void 递归，两次调用之后要 merge。
 * 因为没有返回值，所以【不需要】childRet 那套回传机制；
 * 但"回来后要做什么"这件事只要存在，就必须有 pc。
 *
 * 想清楚这一点，你就抓住了本质：要不要帧，取决于"调用点之后是否还有代码"，
 * 而不是取决于"有没有返回值"。
 */
public class MergeSort {

    // ==================== 递归版 ====================
    static void rec(int[] a, int l, int r) {
        if (l >= r) return;
        int m = (l + r) >>> 1;
        rec(a, l, m);        // 调用点 ①
        rec(a, m + 1, r);    // 调用点 ②
        merge(a, l, m, r);   // 必须在两次调用都回来之后
    }

    static void merge(int[] a, int l, int m, int r) {
        int[] tmp = new int[r - l + 1];
        int i = l, j = m + 1, k = 0;
        while (i <= m && j <= r) tmp[k++] = (a[i] <= a[j]) ? a[i++] : a[j++];
        while (i <= m) tmp[k++] = a[i++];
        while (j <= r) tmp[k++] = a[j++];
        System.arraycopy(tmp, 0, a, l, tmp.length);
    }

    // ==================== 手写栈版 ====================
    static class Frame {
        int l, r, m;
        int pc;   // 0=刚进入 1=左半回来了 2=右半回来了 3=结束
        Frame(int l, int r) { this.l = l; this.r = r; }
    }

    static void iter(int[] a) {
        Deque<Frame> stack = new ArrayDeque<>();
        stack.push(new Frame(0, a.length - 1));

        while (!stack.isEmpty()) {
            Frame f = stack.peek();
            switch (f.pc) {
                case 0: {
                    if (f.l >= f.r) { f.pc = 3; break; }   // 出口
                    f.m = (f.l + f.r) >>> 1;
                    f.pc = 1;
                    stack.push(new Frame(f.l, f.m));        // 左半
                    break;
                }
                case 1: {
                    f.pc = 2;
                    stack.push(new Frame(f.m + 1, f.r));    // 右半
                    break;
                }
                case 2: {
                    merge(a, f.l, f.m, f.r);                // 回到这里才 merge
                    f.pc = 3;
                    break;
                }
                case 3: {
                    stack.pop();
                    break;                                  // 没有返回值，无需回传
                }
            }
        }
    }

    public static void main(String[] args) {
        java.util.Random rnd = new java.util.Random(42);
        for (int t = 0; t < 5; t++) {
            int n = 1 + rnd.nextInt(40);
            int[] src = new int[n];
            for (int i = 0; i < n; i++) src[i] = rnd.nextInt(100) - 50;

            int[] x = src.clone(), y = src.clone();
            rec(x, 0, x.length - 1);
            iter(y);

            boolean ok = Arrays.equals(x, y) && isSorted(y);
            System.out.printf("n=%-3d %s  %s%n", n, ok ? "OK  " : "FAIL", Arrays.toString(y));
        }

        // 大规模：递归深度只有 log n，但演示一下栈版本同样正确
        int n = 1_000_000;
        int[] big = new int[n];
        for (int i = 0; i < n; i++) big[i] = rnd.nextInt();
        iter(big);
        System.out.println("100 万个数排序后有序: " + isSorted(big));
    }

    static boolean isSorted(int[] a) {
        for (int i = 1; i < a.length; i++) if (a[i - 1] > a[i]) return false;
        return true;
    }
}

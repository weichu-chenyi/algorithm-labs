import java.util.ArrayDeque;
import java.util.Arrays;
import java.util.Deque;
import java.util.Random;

/**
 * 例子 5：快速排序 —— 反过来看：这里【不需要帧】。
 *
 * 递归版把两个子问题都调完之后，什么都不用做（partition 已经在调用之前做完了）。
 * 这种"只有向下、没有向上汇总"的递归，只需要一个"待办任务栈"：
 * 栈里存的不是"暂停的函数"，而是"还没做的活"。
 *
 * 事实上 JDK 里早期的 DualPivotQuicksort 就是这么写的。
 * 这也是你以后写递归转迭代时，应该优先检查的第一种简化。
 */
public class QuickSort {

    // ==================== 递归版 ====================
    static void rec(int[] a, int lo, int hi) {
        if (lo >= hi) return;
        int p = partition(a, lo, hi);   // 活干完了
        rec(a, lo, p - 1);              // 调用点 ① 之后没有代码
        rec(a, p + 1, hi);              // 调用点 ② 之后没有代码
    }

    // ==================== 手写栈版：栈里只放"任务" ====================
    static void iter(int[] a) {
        Deque<int[]> tasks = new ArrayDeque<>();
        tasks.push(new int[]{0, a.length - 1});

        while (!tasks.isEmpty()) {
            int[] range = tasks.pop();
            int lo = range[0], hi = range[1];
            if (lo >= hi) continue;

            int p = partition(a, lo, hi);      // 和递归版一样，先干当前这层的活
            tasks.push(new int[]{lo, p - 1});  // 把两个子任务压进去
            tasks.push(new int[]{p + 1, hi});
        }
    }

    /** 以 a[hi] 为枢轴，返回枢轴最终下标 */
    static int partition(int[] a, int lo, int hi) {
        int pivot = a[hi];
        int i = lo - 1;
        for (int j = lo; j < hi; j++) {
            if (a[j] <= pivot) {
                int t = a[++i]; a[i] = a[j]; a[j] = t;
            }
        }
        int t = a[i + 1]; a[i + 1] = a[hi]; a[hi] = t;
        return i + 1;
    }

    public static void main(String[] args) {
        Random rnd = new Random(7);
        for (int t = 0; t < 5; t++) {
            int n = 1 + rnd.nextInt(30);
            int[] src = new int[n];
            for (int i = 0; i < n; i++) src[i] = rnd.nextInt(100);

            int[] x = src.clone(), y = src.clone();
            rec(x, 0, x.length - 1);
            iter(y);

            boolean ok = Arrays.equals(x, y) && isSorted(y);
            System.out.printf("n=%-3d %s  %s%n", n, ok ? "OK  " : "FAIL", Arrays.toString(y));
        }

        // 100 万个随机数：手写栈版本不怕"最坏情况"导致的深递归
        int n = 1_000_000;
        int[] big = new int[n];
        for (int i = 0; i < n; i++) big[i] = rnd.nextInt();
        iter(big);
        System.out.println("100 万个数排序后有序: " + isSorted(big));

        // 而递归版在一个已排好序的数组上会退化成深度 n 的递归 —— 试试就逝世
        int[] sorted = new int[200_000];
        for (int i = 0; i < sorted.length; i++) sorted[i] = i;
        try {
            rec(sorted, 0, sorted.length - 1);
            System.out.println("递归版在有序数组上：居然没爆栈（取决于 JIT 优化）");
        } catch (StackOverflowError e) {
            System.out.println("递归版在有序数组上：StackOverflowError");
        }
        System.out.println("手写栈版在同一数组上：" + runIterOnSorted(sorted.length));
    }

    static String runIterOnSorted(int n) {
        int[] a = new int[n];
        for (int i = 0; i < n; i++) a[i] = n - i;   // 逆序，同样是最坏情况
        iter(a);
        return isSorted(a) ? "正常排好" : "FAIL";
    }

    static boolean isSorted(int[] a) {
        for (int i = 1; i < a.length; i++) if (a[i - 1] > a[i]) return false;
        return true;
    }
}

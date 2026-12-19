import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Deque;
import java.util.List;

/**
 * 例子 4：全排列 —— 回溯的显式栈。最难也最实用的一类。
 *
 * 递归版：
 *     void dfs(int k) {
 *         if (k == n) { 输出; return; }
 *         for (int i = 0; i < n; i++) {      // 这个 for 的"进度"必须存进帧
 *             if (used[i]) continue;
 *             used[i] = true; path.add(a[i]);   // 做选择
 *             dfs(k + 1);                       // 调用点
 *             used[i] = false; path.remove();   // 撤销选择
 *         }
 *     }
 *
 * 三件事要进帧：
 *   1. k            —— 参数
 *   2. i            —— for 循环执行到哪了（这是最容易漏的！）
 *   3. chosen       —— 本帧选了哪个，回来时才知道要撤销谁
 * 而 used / path 这类"共享可变状态"留在栈外面就好，它们是所有帧共用的同一份。
 */
public class Permutations {

    // ==================== 递归版 ====================
    static void rec(int[] a, boolean[] used, Deque<Integer> path, List<String> out) {
        if (path.size() == a.length) {
            out.add(path.toString());
            return;
        }
        for (int i = 0; i < a.length; i++) {
            if (used[i]) continue;
            used[i] = true;
            path.addLast(a[i]);
            rec(a, used, path, out);
            used[i] = false;
            path.removeLast();
        }
    }

    // ==================== 手写栈版 ====================
    static class Frame {
        int k;        // 已经选了几个数（= path.size()）
        int i;        // for 循环的下一个候选下标
        int chosen;   // 本帧挑中的下标，用于回来时撤销
        int pc;       // 0=刚进入 1=在 for 里找候选 2=子调用回来了 3=结束

        Frame(int k) { this.k = k; }
    }

    static List<String> iter(int[] a) {
        int n = a.length;
        boolean[] used = new boolean[n];          // 共享状态，放在栈外
        Deque<Integer> path = new ArrayDeque<>(); // 同上
        List<String> out = new ArrayList<>();

        Deque<Frame> stack = new ArrayDeque<>();
        stack.push(new Frame(0));

        while (!stack.isEmpty()) {
            Frame f = stack.peek();
            switch (f.pc) {
                case 0: {                                   // 刚进入
                    if (f.k == n) { out.add(path.toString()); f.pc = 3; break; }  // 出口
                    f.i = 0;
                    f.pc = 1;
                    break;
                }
                case 1: {                                   // for 循环：找下一个候选
                    while (f.i < n && used[f.i]) f.i++;     // 相当于 for 的 i++ / continue
                    if (f.i == n) { f.pc = 3; break; }      // 循环结束 -> return

                    int c = f.i;
                    used[c] = true;                         // 做选择
                    path.addLast(a[c]);
                    f.chosen = c;

                    f.i = c + 1;    // 恢复后从这个 i 继续，别重头来
                    f.pc = 2;       // 回来后要做的是"撤销"
                    stack.push(new Frame(f.k + 1));
                    break;
                }
                case 2: {                                   // 子调用回来了：撤销选择
                    used[f.chosen] = false;
                    path.removeLast();
                    f.pc = 1;       // 回到 for 循环继续找下一个
                    break;
                }
                case 3: {
                    stack.pop();
                    break;
                }
            }
        }
        return out;
    }

    public static void main(String[] args) {
        for (int n = 1; n <= 5; n++) {
            int[] a = new int[n];
            for (int i = 0; i < n; i++) a[i] = i + 1;

            List<String> x = new ArrayList<>();
            rec(a, new boolean[n], new ArrayDeque<>(), x);
            List<String> y = iter(a);

            System.out.printf("n=%d  rec=%d 种  iter=%d 种  %s%n",
                    n, x.size(), y.size(), x.equals(y) ? "OK（且顺序完全一致）" : "FAIL");
        }
        System.out.println("\n3 个数的全排列：" + iter(new int[]{1, 2, 3}));
    }
}

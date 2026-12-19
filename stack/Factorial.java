import java.util.ArrayDeque;
import java.util.Deque;

/**
 * 例子 1：阶乘 —— 认识"帧"与 pc 的最小例子。
 *
 * 递归：f(n) = n * f(n-1)
 * 注意：乘法发生在递归调用【之后】，所以它【不是】尾递归，不能简单改成 for 循环。
 */
public class Factorial {

    // ==================== 递归版 ====================
    static long rec(int n) {
        if (n <= 1) return 1;      // 出口
        return n * rec(n - 1);     // 调用点：这一行在"从 rec(n-1) 回来之后"还要做乘法
    }

    // ==================== 手写栈版 ====================

    /**
     * 一帧 = 函数"暂停"时需要记住的一切。
     * 对照递归版，函数体里出现过的、需要跨"暂停点"存活的变量，都要搬进来：
     *   n      -> 参数
     *   没有临时变量，所以只多一个 ret
     *   pc     -> 恢复到哪一步（这就是编译器偷偷存的"返回地址"）
     */
    static class Frame {
        int n;       // 参数
        int pc;      // 程序计数器：0=刚进入，1=从子调用返回后，2=准备 return
        long ret;    // 这一帧的返回值

        Frame(int n) { this.n = n; }
    }

    static long iter(int n) {
        Deque<Frame> stack = new ArrayDeque<>();
        stack.push(new Frame(n));

        long childRet = 0;  // 刚从栈顶弹出的那一帧的返回值 = 递归版里"那次调用的结果"

        while (!stack.isEmpty()) {
            Frame f = stack.peek();          // 只观察栈顶，不弹出
            switch (f.pc) {
                case 0: {                    // —— 函数入口 ——
                    if (f.n <= 1) {
                        f.ret = 1;           // 走出口
                        f.pc = 2;
                    } else {
                        f.pc = 1;            // 关键一行：先记住"回来后从 1 继续"
                        stack.push(new Frame(f.n - 1));   // 然后才压入子帧
                    }
                    break;
                }
                case 1: {                    // —— 从 rec(n-1) 返回了 ——
                    f.ret = f.n * childRet;  // 乘法终于可以做了
                    f.pc = 2;
                    break;
                }
                case 2: {                    // —— return ——
                    stack.pop();             // 出栈，把值交给"调用者"
                    childRet = f.ret;
                    break;
                }
            }
        }
        return childRet;                     // 最后一个弹出的就是最初那一帧
    }

    public static void main(String[] args) {
        for (int n = 0; n <= 12; n++) {
            long a = rec(n), b = iter(n);
            System.out.printf("fact(%2d)  rec=%-12d iter=%-12d %s%n", n, a, b, a == b ? "OK" : "FAIL");
        }
        System.out.println("20! = " + iter(20));
    }
}

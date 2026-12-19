import java.util.Arrays;

/** 演示朴素递归与备忘录递归求 Fibonacci 数。 */
public class FibonacciDemo {
    public static long fibonacciRecursive(int n) {
        requireNonNegative(n);
        if (n <= 1) {
            return n;
        }
        return fibonacciRecursive(n - 1) + fibonacciRecursive(n - 2);
    }

    public static long fibonacciMemoized(int n) {
        requireNonNegative(n);
        long[] memo = new long[n + 1];
        Arrays.fill(memo, -1L);
        memo[0] = 0L;
        if (n >= 1) {
            memo[1] = 1L;
        }
        return fibonacciMemoized(n, memo);
    }

    private static long fibonacciMemoized(int n, long[] memo) {
        if (memo[n] != -1L) {
            return memo[n];
        }
        memo[n] = fibonacciMemoized(n - 1, memo)
                + fibonacciMemoized(n - 2, memo);
        return memo[n];
    }

    private static void requireNonNegative(int n) {
        if (n < 0) {
            throw new IllegalArgumentException("n 必须是非负整数");
        }
    }

    public static void main(String[] args) {
        int n = args.length == 0 ? 6 : Integer.parseInt(args[0]);
        System.out.println("朴素递归 F(" + n + ") = " + fibonacciRecursive(n));
        System.out.println("备忘录递归 F(" + n + ") = " + fibonacciMemoized(n));
    }
}

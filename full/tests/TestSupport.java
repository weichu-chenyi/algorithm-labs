import java.util.*;

public class TestSupport {
    static final long SEED = 20261025L;
    static final Map<String,Integer> counts = new TreeMap<>();
    static final Map<String,Integer> trials = new TreeMap<>();
    static String context = "固定边界用例";
    static void begin(String id, String input) {
        context = input;
        trials.merge(id, 1, Integer::sum);
    }
    static void fail(String id, Object expected, Object actual) {
        throw new AssertionError("编号=" + id + " seed=" + SEED + " 输入=" + context
                + " 期望=" + expected + " 实际=" + actual);
    }
    static void eq(String id, long expected, long actual) {
        counts.merge(id, 1, Integer::sum);
        if (expected != actual) fail(id, expected, actual);
    }
    static void eq(String id, String expected, String actual) {
        counts.merge(id, 1, Integer::sum);
        if (!Objects.equals(expected, actual)) fail(id, expected, actual);
    }
    static void ok(String id, boolean condition) { eq(id, 1, condition ? 1 : 0); }
    static void arr(String id, int[] expected, int[] actual) {
        counts.merge(id, 1, Integer::sum);
        if (!Arrays.equals(expected, actual)) fail(id, Arrays.toString(expected), Arrays.toString(actual));
    }
    static void arr(String id, long[] expected, long[] actual) {
        counts.merge(id, 1, Integer::sum);
        if (!Arrays.equals(expected, actual)) fail(id, Arrays.toString(expected), Arrays.toString(actual));
    }
    static void throwsIA(String id, Runnable action) {
        counts.merge(id, 1, Integer::sum);
        try { action.run(); } catch (IllegalArgumentException expected) { return; }
        fail(id, "IllegalArgumentException", "未抛出");
    }
    static void throwsArithmetic(String id, Runnable action) {
        counts.merge(id, 1, Integer::sum);
        try { action.run(); } catch (ArithmeticException expected) { return; }
        fail(id, "ArithmeticException", "未抛出");
    }
    static void report() {
        for (var entry : counts.entrySet()) {
            System.out.println(entry.getKey() + "\t" + entry.getValue() + "\t" + trials.getOrDefault(entry.getKey(), 0));
        }
    }
}

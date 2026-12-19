import java.util.*;

public class Checks {
    static final long SEED = 20261025L;
    static final Map<String,Integer> assertions = new TreeMap<>();
    static final Map<String,Integer> cases = new TreeMap<>();
    static String id, phase, input;
    static void begin(String name, String kind, String value) {
        id = name; phase = kind; input = value;
        cases.merge(id + "\t" + phase, 1, Integer::sum);
    }
    static void count() { assertions.merge(id + "\t" + phase, 1, Integer::sum); }
    static void fail(Object expected, Object actual) {
        throw new AssertionError("编号=" + id + " 类型=" + phase + " seed=" + SEED
                + " 输入=" + input + " 期望=" + expected + " 实际=" + actual);
    }
    static void eq(long expected, long actual) { count(); if (expected != actual) fail(expected,actual); }
    static void eq(String expected, String actual) { count(); if (!Objects.equals(expected,actual)) fail(expected,actual); }
    static void ok(boolean actual) { count(); if (!actual) fail(true,false); }
    static void arr(int[] expected, int[] actual) {
        count(); if (!Arrays.equals(expected,actual)) fail(Arrays.toString(expected),Arrays.toString(actual));
    }
    static void arr(long[] expected, long[] actual) {
        count(); if (!Arrays.equals(expected,actual)) fail(Arrays.toString(expected),Arrays.toString(actual));
    }
    static void matrix(long[][] expected, long[][] actual) {
        count(); if (!Arrays.deepEquals(expected,actual)) fail(Arrays.deepToString(expected),Arrays.deepToString(actual));
    }
    interface Action { void run() throws Exception; }
    static void expect(Class<? extends Throwable> type, Action action) {
        count();
        try { action.run(); }
        catch (Throwable error) { if(type.isInstance(error))return; fail(type.getSimpleName(),error); }
        fail(type.getSimpleName(),"未抛出异常");
    }
    static void report() {
        for (var entry : assertions.entrySet())
            System.out.println(entry.getKey() + "\t" + entry.getValue() + "\t" + cases.getOrDefault(entry.getKey(),0));
    }
}

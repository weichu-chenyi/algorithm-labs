public class J04 {
    static long product(int a, int b) {
        return (long)a * b;
    }
    static long normalized(long a, long mod) {
        if (mod <= 0) throw new IllegalArgumentException();
        return Math.floorMod(a, mod);
    }
    static boolean close(double a, double b) {
        if(!Double.isFinite(a)||!Double.isFinite(b))return a==b;
        return Math.abs(a-b) <= 1e-9 * Math.max(1.0, Math.max(Math.abs(a),Math.abs(b)));
    }
    static int bits(long mask) {
        return Long.bitCount(mask);
    }
    public static void main(String[] args) throws Exception {
        System.out.println(product(100000, 100000) + " " + normalized(-1, 5) + " " + bits(7));
    }
}

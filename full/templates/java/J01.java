public class J01 {
    static final class FastScanner {
        private final java.io.InputStream in;
        private final byte[] buffer = new byte[1 << 16];
        private int pointer, length;
        FastScanner(java.io.InputStream in) {
            this.in = in;
        }
        private int read() throws java.io.IOException {
            if (pointer >= length) {
                length = in.read(buffer);
                pointer = 0;
                if (length < 0) return -1;
            }
            return buffer[pointer++] & 255;
        }
        String next() throws java.io.IOException {
            int c = firstNonSpace();
            if (c < 0) return null;
            StringBuilder s = new StringBuilder();
            while (c > 32 && c >= 0) {
                s.append((char)c);
                c = read();
            }
            return s.toString();
        }
        private int firstNonSpace() throws java.io.IOException {
            int c;
            do {
                c = read();
            }
            while (c >= 0 && c <= 32);
            return c;
        }
        Long nextLongOrNull() throws java.io.IOException {
            int c = firstNonSpace();
            return c < 0 ? null : parseLong(c);
        }
        private long parseLong(int c) throws java.io.IOException {
            boolean negative = c == '-';
            if (negative || c == '+') c = read();
            long limit = negative ? Long.MIN_VALUE : -Long.MAX_VALUE;
            long value = 0;
            boolean digit = false;
            while (c > 32) {
                if (c < '0' || c > '9') throw new NumberFormatException();
                int d = c - '0';
                digit = true;
                if (value < limit / 10) throw new NumberFormatException("整数越界");
                value *= 10;
                if (value < limit + d) throw new NumberFormatException("整数越界");
                value -= d;
                c = read();
            }
            if (!digit) throw new NumberFormatException();
            return negative ? value : -value;
        }
        long nextLong() throws java.io.IOException {
            int c = firstNonSpace();
            if (c < 0) throw new java.io.EOFException();
            // 热路径直接返回原生 long，避免每个数字创建 Long 对象。
            return parseLong(c);
        }
        int nextInt() throws java.io.IOException {
            return Math.toIntExact(nextLong());
        }
    }
    public static void main(String[] args) throws Exception {
        FastScanner in = new FastScanner(System.in);
        Long first = in.nextLongOrNull();
        if (first == null) return;
        int n = Math.toIntExact(first);
        long sum = 0;
        for (int i = 0; i < n; i++) sum = Math.addExact(sum, in.nextLong());
        System.out.println(sum);
    }
}

import java.io.*;
import java.util.*;

public class IO01 {
    static final class TokenReader {
        final BufferedReader br;
        StringTokenizer st = new StringTokenizer("");
        TokenReader(InputStream in) {
            br = new BufferedReader(new InputStreamReader(
                    in, java.nio.charset.StandardCharsets.UTF_8));
        }
        String next() throws IOException {
            while (!st.hasMoreTokens()) {
                String line = br.readLine();
                if (line == null) return null;
                st = new StringTokenizer(line);
            }
            return st.nextToken();
        }
    }
    static final class FastScanner {
        final InputStream in;
        final byte[] buffer = new byte[1 << 16];
        int at, length;
        FastScanner(InputStream in) { this.in = in; }
        private int read() throws IOException {
            while (at >= length) {
                length = in.read(buffer); at = 0;
                if (length < 0) return -1;
            }
            return buffer[at++] & 255;
        }
        private int first() throws IOException {
            int c;
            do { c = read(); } while (c >= 0 && c <= 32);
            return c;
        }
        private long parse(int c) throws IOException {
            boolean negative = c == '-';
            if (negative || c == '+') c = read();
            long limit = negative ? Long.MIN_VALUE : -Long.MAX_VALUE;
            long value = 0;
            boolean digit = false;
            while (c > 32) {
                if (c < '0' || c > '9') throw new NumberFormatException();
                int d = c - '0'; digit = true;
                if (value < limit / 10) throw new NumberFormatException();
                value *= 10;
                if (value < limit + d) throw new NumberFormatException();
                value -= d; c = read();
            }
            if (!digit) throw new NumberFormatException();
            return negative ? value : -value;
        }
        Long nextLongOrNull() throws IOException {
            int c = first();
            return c < 0 ? null : parse(c);
        }
        long nextLong() throws IOException {
            int c = first();
            if (c < 0) throw new EOFException();
            return parse(c);
        }
        int nextInt() throws IOException { return Math.toIntExact(nextLong()); }
    }
    static long sumCase(FastScanner in, int n) throws IOException {
        if (n < 0) throw new IllegalArgumentException();
        long sum = 0;
        for (int i = 0; i < n; i++) sum = Math.addExact(sum, in.nextLong());
        return sum;
    }
    static void runSums(InputStream input, Writer writer, boolean counted)
            throws IOException {
        FastScanner in = new FastScanner(input);
        BufferedWriter out = new BufferedWriter(writer);
        Long first = in.nextLongOrNull();
        if (first == null) { out.flush(); return; }
        int cases = counted ? Math.toIntExact(first) : 0;
        if (cases < 0) throw new IllegalArgumentException();
        Long n = counted ? null : first;
        StringBuilder block = new StringBuilder();
        while (counted ? cases-- > 0 : n != null) {
            if (counted) n = in.nextLong();
            if (n == null) break;
            block.append(sumCase(in, Math.toIntExact(n))).append('\n');
            if (block.length() >= 8192) {
                out.write(block.toString()); block.setLength(0);
            }
            if (!counted) n = in.nextLongOrNull();
        }
        out.write(block.toString()); out.flush();
    }
    static void runCountedCases(InputStream in, Writer out) throws IOException {
        runSums(in, out, true);
    }
    static void runEOFCases(InputStream in, Writer out) throws IOException {
        runSums(in, out, false);
    }
}

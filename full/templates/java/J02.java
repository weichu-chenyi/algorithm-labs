import java.util.*;
public class J02 {
    static final class Reader {
        final java.io.BufferedReader br;
        StringTokenizer st = new StringTokenizer("");
        Reader(java.io.InputStream in) {
            br = new java.io.BufferedReader(new java.io.InputStreamReader(in, java.nio.charset.StandardCharsets.UTF_8));
        }
        String next() throws java.io.IOException {
            while (!st.hasMoreTokens()) {
                String line = br.readLine();
                if (line == null) return null;
                st = new StringTokenizer(line);
            }
            return st.nextToken();
        }
    }
    public static void main(String[] args) throws Exception {
        Reader in = new Reader(System.in);
        java.io.BufferedWriter out = new java.io.BufferedWriter(new java.io.OutputStreamWriter(System.out, java.nio.charset.StandardCharsets.UTF_8));
        StringBuilder block = new StringBuilder();
        for (String s; (s = in.next()) != null;) {
            block.append(s).append('\n');
            if (block.length() >= 8192) {
                out.write(block.toString());
                block.setLength(0);
            }
        }
        out.write(block.toString());
        out.flush();
    }
}

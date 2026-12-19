import java.util.*;

public class K01 {
    static int[] prefixFunction(String s) {
        int[] pi = new int[s.length()];
        for (int i = 1; i < s.length(); i++) {
            int j = pi[i - 1];
            while (j > 0 && s.charAt(i) != s.charAt(j)) j = pi[j - 1];
            if (s.charAt(i) == s.charAt(j)) j++;
            pi[i] = j;
        }
        return pi;
    }
    static int[] kmpMatches(String text, String pattern) {
        if (pattern.isEmpty()) {
            int[] a = new int[text.length() + 1];
            for (int i = 0; i < a.length; i++) a[i] = i;
            return a;
        }
        int[] pi = prefixFunction(pattern), positions = new int[text.length()];
        int j = 0, size = 0;
        for (int i = 0; i < text.length(); i++) {
            while (j > 0 && text.charAt(i) != pattern.charAt(j)) j = pi[j - 1];
            if (text.charAt(i) == pattern.charAt(j)) j++;
            if (j == pattern.length()) {
                positions[size++] = i - pattern.length() + 1;
                j = pi[j - 1];
            }
        }
        return Arrays.copyOf(positions, size);
    }
}

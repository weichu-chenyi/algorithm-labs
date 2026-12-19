import java.util.*;

public class M02 {
    static int[] windowMaximum(int[] a, int k) {
        if (k < 1 || k > a.length) throw new IllegalArgumentException();
        int[] q = new int[a.length], answer = new int[a.length - k + 1];
        int head = 0, tail = 0;
        for (int i = 0; i < a.length; i++) {
            while (head < tail && q[head] <= i - k) head++;
            while (head < tail && a[q[tail - 1]] <= a[i]) tail--;
            q[tail++] = i;
            if (i >= k - 1) answer[i - k + 1] = a[q[head]];
        }
        return answer;
    }
}

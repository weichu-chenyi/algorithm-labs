import java.util.*;

public class M01 {
    static int[] nextGreaterIndex(int[] a) {
        int[] stack = new int[a.length], answer = new int[a.length];
        Arrays.fill(answer, -1);
        int top = 0;
        for (int i = 0; i < a.length; i++) {
            while (top > 0 && a[stack[top - 1]] < a[i])
                answer[stack[--top]] = i;
            stack[top++] = i;
        }
        return answer;
    }
}

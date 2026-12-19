import java.util.*;
public class A01 {
    static int[] unique(int[] a) {
        Arrays.sort(a);
        int size = 0;
        for (int x : a) if (size == 0 || x != a[size-1]) a[size++] = x;
        return Arrays.copyOf(a, size);
    }
    public static void main(String[] args) throws Exception {
        System.out.println(Arrays.toString(unique(new int[] {
            3,1,3,-1
        })));
    }
}

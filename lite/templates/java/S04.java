import java.util.*;

public class S04 {
    static List<List<Integer>> targetCombinations(int[] input, int target) {
        if (target < 0) throw new IllegalArgumentException();
        int[] a = input.clone();
        Arrays.sort(a);
        for (int x : a) if (x <= 0) throw new IllegalArgumentException();
        List<List<Integer>> out = new ArrayList<>();
        targetDfs(a, 0, target, new ArrayList<>(), out);
        return out;
    }
    static void targetDfs(int[] a, int start, int remaining,
            ArrayList<Integer> path, List<List<Integer>> out) {
        if (remaining == 0) { out.add(new ArrayList<>(path)); return; }
        for (int i = start; i < a.length; i++) {
            if (i > start && a[i] == a[i - 1]) continue;
            if (a[i] > remaining) break;
            path.add(a[i]);
            targetDfs(a, i + 1, remaining - a[i], path, out);
            path.remove(path.size() - 1); // 恢复当前路径
        }
    }
}

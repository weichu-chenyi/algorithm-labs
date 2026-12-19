import java.util.*;

public class S03 {
    static List<List<Integer>> permutations(int[] input) {
        int[] a = input.clone();
        Arrays.sort(a);
        List<List<Integer>> out = new ArrayList<>();
        permutationDfs(a, new boolean[a.length], new ArrayList<>(), out);
        return out;
    }
    static void permutationDfs(int[] a, boolean[] used,
            ArrayList<Integer> path, List<List<Integer>> out) {
        if (path.size() == a.length) { out.add(new ArrayList<>(path)); return; }
        for (int i = 0; i < a.length; i++) {
            if (used[i] || (i > 0 && a[i] == a[i - 1] && !used[i - 1])) continue;
            used[i] = true;
            path.add(a[i]);
            permutationDfs(a, used, path, out);
            path.remove(path.size() - 1);
            used[i] = false;
        }
    }
    static List<List<Integer>> combinations(int[] input, int k) {
        if (k < 0) throw new IllegalArgumentException();
        int[] a = input.clone();
        Arrays.sort(a);
        List<List<Integer>> out = new ArrayList<>();
        combinationDfs(a, 0, k, new ArrayList<>(), out);
        return out;
    }
    static void combinationDfs(int[] a, int start, int left,
            ArrayList<Integer> path, List<List<Integer>> out) {
        if (left == 0) { out.add(new ArrayList<>(path)); return; }
        for (int i = start; i <= a.length - left; i++) {
            if (i > start && a[i] == a[i - 1]) continue;
            path.add(a[i]);
            combinationDfs(a, i + 1, left - 1, path, out);
            path.remove(path.size() - 1);
        }
    }
}

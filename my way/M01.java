import java.util.HashSet;
public class M01 {
    static boolean threeSumExists(int[] a, int S) {
        int n = a.length;
        for (int i = 0; i < n; i++) {
            HashSet<Integer> set = new HashSet<>();
            for (int j = i + 1; j < n; j++) {
                int needed = S - a[i] - a[j];
                if (set.contains(needed)) {
                    return true;
                }
                set.add(a[j]);
            }
        }
        return false;
    }
    public static void main(String[] args) {
        int[][] arrays = {
                {1, 2, 3, 4, 5},
                {-1, 0, 1, 2, -2},
                {10, 20, 30},
                {5, 5, 5, 5},
                {3, 7, 9, 2}
        };
        int[] targets = {9, 0, 60, 16, 100};
        for (int i = 0; i < arrays.length; i++) {
            System.out.println("S=" + targets[i] + " -> " + threeSumExists(arrays[i], targets[i]));
        }
    }
}
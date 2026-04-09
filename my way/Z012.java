public class Z012 {

    static boolean subsetSumExactlyK(int[] a, int S, int K) {
        return dfs(a, 0, S, K);
    }

    static boolean dfs(int[] a, int index, int S, int K) {
        if (K == 0) return S == 0;
        if (index == a.length) return false;
        return dfs(a, index + 1, S - a[index], K - 1) || dfs(a, index + 1, S, K);
    }

    public static void main(String[] args) {
        int[] a1 = {3, 5, 7, 10};
        System.out.println(subsetSumExactlyK(a1, 15, 2));
        System.out.println(subsetSumExactlyK(a1, 15, 3));
        System.out.println(subsetSumExactlyK(a1, 17, 2));

        int[] a2 = {1, 2, 4, 8, 16};
        System.out.println(subsetSumExactlyK(a2, 10, 2));
        System.out.println(subsetSumExactlyK(a2, 10, 3));
    }
}

public class E06 {
    static int countDivisors(int n) {
        if (n <= 0) return 0;
        int count = 0;
        for (int d = 1; d * d <= n; d++) {
            if (n % d == 0) {
                if (d * d == n) count++;
                else count += 2;
            }
        }
        return count;
    }
    public static void main(String[] args) {
        int[] tests = {1, 6, 10, 28, 36};
        for (int n : tests) {
            System.out.println(n + " -> " + countDivisors(n));
        }
    }
}
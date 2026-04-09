
import java.util.Arrays;
public class M03 {
    static int threeSumClosest(int[] a, int S) {
        Arrays.sort(a);
        int n = a.length;
        int bestSum = a[0] + a[1] + a[2];
        for (int i = 0; i < n - 2; i++) {
            int left = i + 1;
            int right = n - 1;

            while (left < right) {
                int sum = a[i] + a[left] + a[right];
                if (Math.abs(sum - S) < Math.abs(bestSum - S) ||
                        (Math.abs(sum - S) == Math.abs(bestSum - S) && sum < bestSum)) {
                    bestSum = sum;
                }

                if (sum < S) {
                    left++;
                } else if (sum > S) {
                    right--;
                } else {
                    return sum;
                }
            }
        }

        return bestSum;
    }

    public static void main(String[] args) {
        int[][] arrays = {
                {1, 2, 3, 4, 5},
                {-1, 2, 1, -4},
                {10, 20, 30, 40},
                {0, 0, 0, 1},
                {-5, -2, 7, 9}
        };

        int[] targets = {10, 1, 55, 2, 3};

        for (int i = 0; i < arrays.length; i++) {
            System.out.println("S=" + targets[i] + " -> " + threeSumClosest(arrays[i], targets[i]));
        }
    }
}
import java.util.Arrays;

public class M02 {

    static int threeSumCount(int[] a, int S) {
        Arrays.sort(a);
        int n = a.length;
        int count = 0;

        for (int i = 0; i < n; i++) {
            int left = i + 1;
            int right = n - 1;

            while (left < right) {
                int sum = a[i] + a[left] + a[right];

                if (sum == S) {


                    if (a[left] == a[right]) {
                        int k = right - left + 1;
                        count += k * (k - 1) / 2;
                        break;
                    }

                    int leftCount = 1;
                    while (left + 1 < right && a[left] == a[left + 1]) {
                        leftCount++;
                        left++;
                    }


                    int rightCount = 1;
                    while (right - 1 > left && a[right] == a[right - 1]) {
                        rightCount++;
                        right--;
                    }

                    count += leftCount * rightCount;

                    left++;
                    right--;
                }

                else if (sum < S) {
                    left++;
                }

                else {
                    right--;
                }
            }
        }

        return count;
    }

    public static void main(String[] args) {
        int[][] arrays = {
                {1, 2, 3, 4, 5},
                {0, 0, 0, 0},
                {-1, 0, 1, 2, -2},
                {5, 5, 5, 5, 5},
                {2, 2, 2, 2}
        };

        int[] targets = {9, 0, 0, 15, 6};

        for (int i = 0; i < arrays.length; i++) {
            System.out.println("S=" + targets[i] + " -> " + threeSumCount(arrays[i], targets[i]));
        }
    }
}
public class Z04 {

    static int[][] grid = {
            {1, 2, 3, 4},
            {2, 1, 4, 3},
            {3, 4, 1, 2},
            {4, 3, 2, 1}
    };

    static void print() {
        for (int i = 0; i < 4; i++) {
            for (int j = 0; j < 4; j++)
                System.out.print(grid[i][j] + " ");
            System.out.println();
        }
    }

    public static void main(String[] args) {
        print();
    }
}

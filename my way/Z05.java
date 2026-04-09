public class Z05 {

    static int[][] build() {
        int[][] m = new int[3][3];


        m[1][1] = 5;


        m[0][0] = 8; m[0][1] = 1; m[0][2] = 6;
        m[1][0] = 3;             m[1][2] = 7;
        m[2][0] = 4; m[2][1] = 9; m[2][2] = 2;

        return m;
    }

    static void print(int[][] m) {
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                System.out.print(m[i][j] + " ");
            }
            System.out.println();
        }
    }

    public static void main(String[] args) {
        int[][] square = build();
        print(square);
    }
}
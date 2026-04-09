public class E03 {

    static int reverseNumber(int n) {
        int sign = n < 0 ? -1 : 1;
        n = Math.abs(n);

        String s = String.valueOf(n);
        String reversed = "";

        for (int i = s.length() - 1; i >= 0; i--) {
            reversed += s.charAt(i);
        }

        int result = Integer.parseInt(reversed);
        return result * sign;
    }

    public static void main(String[] args) {
        int[] tests = {0, 7, 42, 120, -507};
        for (int n : tests) {
            System.out.println(n + " -> " + reverseNumber(n));
        }
    }
}
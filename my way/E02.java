public class E02 {

    static int calcSum(int value) {
        int num = value < 0 ? -value : value;

        String str = Integer.toString(num);
        int result = 0;

        for (char ch : str.toCharArray()) {
            result += Character.getNumericValue(ch);
        }

        return result;
    }

    public static void main(String[] args) {
        int[] data = {0, 7, 42, 1000, -987654};

        for (int i = 0; i < data.length; i++) {
            int current = data[i];
            System.out.println(current + " -> " + calcSum(current));
        }
    }
}
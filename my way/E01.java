public class E01 {

  static int digits(int number) {
    int temp = number < 0 ? -number : number;

    char[] arr = Integer.toString(temp).toCharArray();
    return arr.length;
  }

  public static void main(String[] args) {
    int[] values = {0, 7, 42, 1000, -987654};

    for (int i = 0; i < values.length; i++) {
      int x = values[i];
      System.out.println(x + " -> " + digits(x));
    }
  }
}
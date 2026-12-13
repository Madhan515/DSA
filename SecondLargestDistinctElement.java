package D13T.Primeb;

public class SecondLargestDistinctElement {
    public static void main(String[] args) {
        int[] a = {10, 20, 5, 8, 30};

        int max = Integer.MIN_VALUE;
        int second = Integer.MIN_VALUE;

        for (int n : a) {
            if (n > max) {
                second = max;
                max = n;
            } else if (n > second && n < max) {
                second = n;
            }
        }

        System.out.println(second == Integer.MIN_VALUE
                ? "No second largest" : second);
    }
}
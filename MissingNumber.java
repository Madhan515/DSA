package D13T;

public class MissingNumber {
    public static void main(String[] args) {
        int[] a = {1, 2, 4, 5};
        int n = a.length + 1;

        int sum = n * (n + 1) / 2;

        for (int x : a)
            sum -= x;

        System.out.println(sum);
    }
}
package D4T2;

public class FindMissingElements {
    public static void main(String[] args) {
        int[] arr = {1, 2, 4, 5};
        int n = 5;

        int sum = n * (n + 1) / 2;

        for (int x : arr)
            sum -= x;

        System.out.println("Missing: " + sum);
    }
}
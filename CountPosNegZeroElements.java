package D4T2;

public class CountPosNegZeroElements {
    public static void main(String[] args) {
        int[] a = {10, -5, 0, 20, -3, 0};

        int pos = 0, neg = 0, zero = 0;

        for (int x : a) {
            if (x > 0) pos++;
            else if (x < 0) neg++;
            else zero++;
        }

        System.out.println("Positive: " + pos);
        System.out.println("Negative: " + neg);
        System.out.println("Zeros: " + zero);
    }
}

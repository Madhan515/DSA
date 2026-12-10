package D4T2;

public class DiffMINMAX {
    public static void main(String[] args) {
        int[] a = {10, 5, 30, 2, 20};

        int max = a[0], min = a[0];

        for (int x : a) {
            if (x > max) max = x;
            if (x < min) min = x;
        }

        System.out.println("Difference: " + (max - min));
    }
}

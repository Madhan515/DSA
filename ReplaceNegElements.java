package D4T2;

public class ReplaceNegElements {
    public static void main(String[] args) {
        int[] a = {10, -5, 20, -3, 0};

        for (int i = 0; i < a.length; i++) {
            if (a[i] < 0)
                a[i] = 0;
        }

        for (int x : a)
            System.out.print(x + " ");
    }
}

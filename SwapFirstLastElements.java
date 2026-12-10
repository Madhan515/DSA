package D4T2;

public class SwapFirstLastElements {
    public static void main(String[] args) {
        int[] a = {10, 20, 30, 40, 50};

        int temp = a[0];
        a[0] = a[a.length - 1];
        a[a.length - 1] = temp;

        for (int x : a)
            System.out.print(x + " ");
    }
}

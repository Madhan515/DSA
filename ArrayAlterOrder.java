package D4T2;

public class ArrayAlterOrder {
    public static void main(String[] args) {
        int[] a = {10, 20, 30, 40, 50, 60};

        for (int i = 0; i < a.length; i += 2)
            System.out.print(a[i] + " ");

        for (int i = 1; i < a.length; i += 2)
            System.out.print(a[i] + " ");
    }
}

package D4T2;

public class CopyArrayElements {
    public static void main(String[] args) {
        int[] a = {10, 20, 30, 40};
        int[] b = new int[a.length];

        for (int i = 0; i < a.length; i++)
            b[i] = a[i];

        for (int x : b)
            System.out.print(x + " ");
    }
}
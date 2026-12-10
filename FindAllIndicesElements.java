package D4T2;

public class FindAllIndicesElements {
    public static void main(String[] args) {
        int[] a = {10, 20, 30, 20, 40, 20};
        int k = 20;

        for (int i = 0; i < a.length; i++) {
            if (a[i] == k)
                System.out.print(i + " ");
        }
    }
}

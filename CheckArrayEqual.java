package D4T2;

public class CheckArrayEqual {
    public static void main(String[] args) {
        int[] a = {1, 2, 3, 4};
        int[] b = {1, 2, 3, 4};

        boolean equal = a.length == b.length;

        for (int i = 0; equal && i < a.length; i++) {
            if (a[i] != b[i])
                equal = false;
        }

        System.out.println(equal ? "Equal" : "Not Equal");
    }
}
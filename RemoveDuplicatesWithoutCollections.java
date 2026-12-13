package D13T.Primeb;
    
import java.util.Arrays;

public class RemoveDuplicatesWithoutCollections {
    public static void main(String[] args) {
        int[] a = {1, 2, 2, 3, 4, 4, 5};
        int k = 0;

        for (int i = 0; i < a.length; i++) {
            boolean found = false;

            for (int j = 0; j < k; j++) {
                if (a[i] == a[j]) {
                    found = true;
                    break;
                }
            }

            if (!found)
                a[k++] = a[i];
        }

        System.out.println(Arrays.toString(Arrays.copyOf(a, k)));
    }
}
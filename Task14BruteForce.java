package D3T1;
    
import java.util.Arrays;

public class Task14BruteForce {
    public static void main(String[] args) {

        int[] a = {10, 20, 30, 50};
        int[] b = {15, 25, 35, 40};

        int n = a.length;
        int m = b.length;

        int[] result = new int[n + m];

        for (int i = 0; i < n; i++) {
            result[i] = a[i];
        }

        for (int i = 0; i < m; i++) {
            result[n + i] = b[i];
        }

        Arrays.sort(result);

        System.out.println(Arrays.toString(result));
    }
}
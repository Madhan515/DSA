package D13T;
    
import java.util.Arrays;

public class MoveZerostoEnd {
    public static void main(String[] args) {
        int[] a = {0, 1, 0, 3, 12};

        int index = 0;

        for (int x : a) {
            if (x != 0)
                a[index++] = x;
        }

        while (index < a.length)
            a[index++] = 0;

        System.out.println(Arrays.toString(a));
    }
}
package D3T1;
    
import java.util.Arrays;

public class Task4BruteForce {
    public static void main(String[] args) {

        int[] arr = {0, 15, 0, 25, 40, 0, 10};
        int[] temp = new int[arr.length];

        int index = 0;

        for (int i = 0; i < arr.length; i++) {
            if (arr[i] != 0) {
                temp[index++] = arr[i];
            }
        }

        System.out.println(Arrays.toString(temp));
    }
}
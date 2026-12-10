package D4T2;

import java.util.Arrays;

public class RightRotateArrays {
    public static void main(String[] args) {
        int[] arr = {1,2,3,4,5};

        int left = arr[arr.length-1];

        for(int i = arr.length-1;i>0;i--){
            arr[i] = arr[i - 1];
        }
        arr[0] = left;
        System.out.println(Arrays.toString(arr));
    }
}

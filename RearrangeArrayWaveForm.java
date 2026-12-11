package D5T;

import java.util.Arrays;

public class RearrangeArrayWaveForm {
    public static void main(String[] args) {
        int[] arr = {1,2,3,4,5};

        for(int i = 0; i < arr.length; i+= 2){
            if(i > 0 && arr[i] < arr[i - 1]){
                swap(arr, i , i - 1);
            }
            if(i < arr.length - 1 && arr[i] < arr[i + 1]){
                swap(arr, i, i + 1);
            }
            System.out.println(Arrays.toString(arr));        
        }
    }

    static void swap(int[] arr, int i, int j){
        int temp = arr[i];
        arr[i] = arr[j];
        arr[j] = temp;
    }
}

package D4T1;

import java.util.Arrays;

public class ProductOfArray {
    public static void main(String[] args) {
        int[] arr = {1,2,3,4};

        int len = arr.length;

        int[] result = new int[len];

        for(int i = 0;i<len; i++){
            int product = 1;

            for(int j = 0;j<len;j++){
                if(i != j){
                    product *= arr[j];
                }
            }
            result[i] = product;
        }
        for(int num : result){
            System.out.println(num + " ");
        }
    }
}

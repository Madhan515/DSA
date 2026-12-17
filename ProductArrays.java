package D15T;

public class ProductArrays {
    public static void main(String[] args) {
        int[] arr = {2,3,-2,4};
        int max = arr[0],min = arr[0],ans = arr[0];
        int start = 0,end = 0,temp = 0;

        for(int i = 1; i < arr.length; i++){
            int x = arr[i];

            if(x < 0){
                int t = max;
                max = min;
                min = t;
            }

            max = Math.max(x, max * x);
            min = Math.min(x, min * x);

            if(max == x){
                temp = i;
            }

            if(max > ans){
                ans = max;
                start = temp;
                end = i;
            }
        }
        System.out.println("Maximum Product:" + ans);
        System.out.println("Subarray:");

        for(int i = start; i <= end; i++){
            System.out.println(arr[i] +     " ");
        }
    }
}

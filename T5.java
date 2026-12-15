package D15T;

public class T5 {
    public static void main(String[] args) {
        int[] arr = {1,2,3};
        int max = Integer.MIN_VALUE;

        for(int i = 0; i < arr.length; i++){
            for(int j = i; j<arr.length; j++){
                int sum = 0;
                for(int k = i; k <= j; k++){
                    sum += arr[i];
                }
                max = Math.max(max, sum);
            }
        }
        System.out.println("Maximum sum:" + max);
    }
}

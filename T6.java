package D15T;

public class T6 {
    public static void main(String[] args) {
        int[] arr = {1,2,3};
        int min = Integer.MAX_VALUE;
        for(int i = 0; i<arr.length;i++){
            for(int j = i; j < arr.length;j++){
                int sum = 0;
                for(int k = i; k <= j; k++){
                    sum += arr[i];
                }
                min = Math.min(min, sum);
            }
        }
        System.out.println("Minimum:" + min);
    }
}

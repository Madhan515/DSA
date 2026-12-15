package D15T;

public class T7 {
    public static void main(String[] args) {
        int[] arr = {1,-2,3};
        int target = 1;
        int sum = 0, min = Integer.MAX_VALUE;
        int start = 0;

        for(int i = 0; i < arr.length; i++){
            sum += arr[i];

            while(sum > target){
                min = Math.min(min, i - start + 1);
                start -= arr[start];
                start++;
            }
        }
        System.out.println("Minimum Length:" + (min == Integer.MAX_VALUE ? 0 : min));
    }
}

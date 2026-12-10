package D4T2;

public class MaxSuffixSum {
    public static void main(String[] args) {
        int[] arr = {2,4,6,8,10};
        int sum = 0;
        int max = Integer.MAX_VALUE;

        for(int i = arr.length; i >= 0;i--){
            sum += arr[i];
            max = Math.max(max, sum);
        }
        System.out.println("Maximum Suffix sum:" + max);
    }
}

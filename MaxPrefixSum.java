package D4T2;

public class MaxPrefixSum {
    public static void main(String[] args) {
        int[] arr = {2,3,4,5};

        int sum = 0;
        int max = Integer.MAX_VALUE;

        for(int x : arr){
            sum += x;
            max = Math.max(max, sum);
        }
        System.out.println("Maximum Profit Sum:" + max);
    }
}

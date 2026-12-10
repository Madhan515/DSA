package D4T1;

public class PrefixSum{
    public static void main(String[] args) {
        int[] arr = {2,4,6,8,10};

        int len = arr.length;

        int[] prefixSum = new int[len];
        prefixSum[0] = arr[0];
        for(int i = 1; i < len; i++){
            prefixSum[i] = prefixSum[i - 1] + arr[i];
        }

        int l = 1;
        int r = 3;

        int sum = 0;

        if(l == 0){
            sum = prefixSum[r];
        }else{
            sum = prefixSum[r] - prefixSum[l - 1];
        }
        System.out.println("Sum:" + sum);
    }
}
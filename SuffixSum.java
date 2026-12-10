package D4T1;

public class SuffixSum {
    public static void main(String[] args) {
        int[] arr = {2,4,6,8,10};

        int n = arr.length;

        int[] suffix = new int[n];

        suffix[n - 1] = arr[n - 1];

        for(int i = n - 2; i >= 0; i--){
            suffix[i] = arr[i] + suffix[i + 1];
        }

        for(int num : suffix){
            System.out.println(num + " ");
        }
    }
}

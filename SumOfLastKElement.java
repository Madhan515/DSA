package D4T1;

public class SumOfLastKElement {
    public static void main(String[] args) {
        int[] arr = {2,4,6,8,10};

        int k = 3;
        int n = arr.length;
        int[] suffix = new int[n];
        suffix[n - 1] = arr[n - 1];

        for(int i = n - 2; i >=0; i--){
            suffix[i] = suffix[i + 1] + arr[i];
        }
        System.out.println(suffix[n - k]);
    }
}

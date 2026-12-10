package D4T1;

public class UpdatePerfixSum {
    public static void main(String[] args) {
        int[] arr = {2,4,6,8,10};

        int index = 2;
        int newvalue = 20;

        arr[index] = newvalue;

        int[] prefix = new int[arr.length];

        prefix[0] = arr[0];

        int sum = 0;
        for(int i = 1; i < arr.length;i++){
            prefix[i] = prefix[i - 1] + arr[i];
            sum = prefix[i];
        }
        System.out.println(sum + " ");
    }
}

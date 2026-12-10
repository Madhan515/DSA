package D4T1;

public class UpdatedSuffix {
    public static void main(String[] args) {
        int[] arr = {2,4,6,8,10};

        int index = 2;
        int newvalue = 20;

        arr[index] = newvalue;

        int n = arr.length;
        int[] suffix = new int[n];

        suffix[n - 1] = arr[n - 1];

        int sum = 0;
        for(int i = n - 2; i >= 0; i --){
            suffix[i] = suffix[i + 1] + arr[i];
            sum = suffix[i];
        }
        System.out.println(sum + " ");
    }
}

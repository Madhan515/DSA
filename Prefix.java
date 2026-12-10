package D4T1;

public class Prefix {
    public static void main(String[] args) {
        int[] arr = {2,4,6,8,10};
        int n = arr.length;

        int[] prefix = new int[n];

        prefix[0] = arr[0];

        int sum = 0;
        for(int i = 1; i < n; i++){
            prefix[i] = prefix[i - 1] + arr[i];
            sum = prefix[i];
        }
        System.out.println(sum + " ");
    }
}

//t.c = O(n)
//s.c = O(n)
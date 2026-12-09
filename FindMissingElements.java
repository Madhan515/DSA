package D3T1;

import java.util.Scanner;

public class FindMissingElements {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();

        if(n < 1){
            System.out.println("Invalid N");
            return;
        }

        int[] arr = new int[n-1];

        long sum = 0;

        for(int i = 0; i < n-1; i++){
            arr[i] = sc.nextInt();
            sum += arr[i];
        }

        long total = (long) n * (n + 1) / 2;
        long missing = total - sum;

        System.out.println("Missing Number:" + missing);

    }
}

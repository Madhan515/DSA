package D3T1;

import java.util.Scanner;

public class CountEvenOROdd {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter an arrays:");
        int n = sc.nextInt();
        int[] arr = new int[n];

        int even = 0, odd = 0;

        for(int i = 0; i < n; i++){
            arr[i] = sc.nextInt();

            if(arr[i] % 2 == 0){
                even++;
            }else{
                odd++;
            }
        }
        System.out.println("Even:" + even);
        System.out.println("Odd:" + odd) ;
    }
}

package D3T1;

import java.util.Scanner;

public class PosNegzero {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter an array size:");
        int n = sc.nextInt();
        int[] arr = new int[n];

        int positive = 0;
        int negative = 0;
        int zero = 0;
        int count = 0;

        for(int i = 0;i<n;i++){
            arr[i] = sc.nextInt();

            if(arr[i] > 0){
                positive++;
            }else if(arr[i] < 0){
                negative++;
            }else{
                zero++;
            }
        }

        System.out.println("Positive:" + positive);
        System.out.println("Negative:" + negative);
        System.out.println("Zero:" + zero);

    }
}

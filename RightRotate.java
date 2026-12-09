package D3T1;

import java.util.Scanner;

public class RightRotate {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        int[] arr = new int[n];

        for(int i = 0; i < n; i++){
            arr[i] = sc.nextInt();
        }

        System.out.println("Enter k values:");
        int k = sc.nextInt();

        k = k % n;

        int[] temp = new int[n];

        for(int i = 0; i < n;i++){
            temp[(i + k) % n] = arr[i];
        }

        System.out.println("Right Rotated Arrays:");
        for(int i = 0; i < n; i++){
            System.out.println(temp[i] + " ");
        }
    }
}

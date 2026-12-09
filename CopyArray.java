package D3T1;

import java.util.Scanner;

public class CopyArray {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        int[] arr1 = new int[n];
        int[] arr2 = new int[n];

        for(int i = 0; i < n; i++){
            arr1[i] = sc.nextInt();
        }

        for(int i = 0; i<n;i++){
            arr2[i] = arr1[i];
        }

        System.out.println("Original Arrays:");

        for(int i = 0; i<n;i++){
            System.out.println(arr1[i] + " ");
        }

        System.out.println("Copy Arrays:");

        for(int i = 0; i < n; i++){
            System.out.println(arr2[i] + " ");
        }
    }
}

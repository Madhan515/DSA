package D3T1;

import java.util.HashSet;
import java.util.Scanner;

public class FindCommonElements {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n1 = sc.nextInt();
        int[] arr1 = new int[n1];

        for(int i = 0; i < n1; i++){
            arr1[i] = sc.nextInt();
        }

        int n2 = sc.nextInt();

        HashSet<Integer> set = new HashSet<>();

        System.out.println("Enter second array elements:");

        for(int i = 0; i < n2; i++){
            set.add(sc.nextInt());
        }

        HashSet<Integer> printer = new HashSet<>();

        System.out.println("Common Elements:");

        for(int i = 0; i < n1; i++){
            if(set.contains(arr1[i]) && printer.add(arr1[i])){

                System.out.println(arr1[i] + " ");
            }
        }
    }
}

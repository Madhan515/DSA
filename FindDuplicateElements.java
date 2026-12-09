package D3T1;

import java.util.HashSet;
import java.util.Scanner;

public class FindDuplicateElements {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        int[] arr = new int[n];

        for(int i = 0;i<n;i++){
            arr[i] = sc.nextInt();
        }

        HashSet<Integer> seen = new HashSet<>();
        HashSet<Integer> duplicate = new HashSet<>();

        for(int i =0; i < n; i++){
            if(!seen.add(arr[i])){
                duplicate.add(arr[i]);
            }
        }

        System.out.println("Duplicate Elements:");

        if(duplicate.isEmpty()){
            System.out.println("No duplicate found");
        }else{
            for(int num : arr){
                if(duplicate.remove(num)){
                    System.out.println(num + " ");
                }
            }
        }
    }
}

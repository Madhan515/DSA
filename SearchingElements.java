package D3T1;

import java.util.Scanner;

public class SearchingElements {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter array size:");
        int n = sc.nextInt();
        int[] arr = new int[n];

        System.out.println("Enter an array elements:");
        for(int i = 0; i < n; i++){
            arr[i] = sc.nextInt();
        }

        System.out.println("Enter search array:");
        int key = sc.nextInt();

        int index = -1;

        for(int i = 0; i < n;i++){
            if(arr[i] == key){
                index = i;
                break;
            }
        }

        if(index != -1){
            System.out.println("Elements found!");
            System.out.println("Index:" + index);
        }else{
            System.out.println("Elements not found");
        }
    }
}

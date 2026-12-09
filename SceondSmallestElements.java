package D3T1;

import java.util.Scanner;

public class SceondSmallestElements {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter an array size:");
        int n = sc.nextInt();
        int[] arr = new int[n];

        for(int i = 0; i < n; i++){
            arr[i] = sc.nextInt();
        }

        int Smallest = 0, second = 0;
        boolean foundSmallest = false;
        boolean foundsecond = false;
        for(int i = 0; i < n; i++){
            if(!foundSmallest || arr[i] > second){
                second = Smallest;
                foundsecond = foundSmallest;

                Smallest  = arr[i];
                foundSmallest = true;
            }else if(arr[i] != Smallest && (!foundSmallest || arr[i] > second)){
                second = arr[i];
                foundsecond = true;
            }
        }

        if(foundsecond){
            System.out.println("Second Largest:" + second);
        }else{
            System.out.println("Second Largest does not exists");
        }
    }
}

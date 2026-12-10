package D3T1;

import java.util.Scanner;

public class SecondLargestElements {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter an array size:");
        int n = sc.nextInt();
        int[] arr = new int[n];

        for(int i = 0; i < n; i++){
            arr[i] = sc.nextInt();
        }

        int largest = 0, second = 0;
        boolean foundlargest = false;
        boolean foundsecond = false;

        for(int i = 0; i < n; i++){
            if(!foundlargest || arr[i] > largest){
                second = largest;
                foundsecond = foundlargest;

                largest = arr[i];
                foundlargest = true;
            }else if(arr[i] != largest && (!foundsecond || arr[i] > second)){
                second = arr[i];
                foundsecond = true;
            }
        }

        if(foundsecond){
            System.out.println("Second Largest:" + second);
        }else{
            System.out.println("Second largest does not exist!");
        }
    }
}

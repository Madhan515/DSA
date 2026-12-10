package D3T1;

import java.util.LinkedHashSet;
import java.util.Scanner;

public class RemoveDuplicateElements {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        
        LinkedHashSet<Integer> set = new LinkedHashSet<>();

        for (int i = 0; i < n; i++){
            set.add(sc.nextInt());
        }
        System.out.println("Unique Elements:");

        for(int num : set){
            System.out.println(num + " ");
        }
    }
}

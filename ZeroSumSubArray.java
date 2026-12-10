package D4T2;

import java.util.HashSet;

public class ZeroSumSubArray {
    public static void main(String[] args) {
        int[] arr = {1,2,3,4,5};
        int sum = 0;

        HashSet<Integer> set = new HashSet<>();
        set.add(0);

        for(int x : arr){
            sum += x;

            if(!set.add(sum)){
                System.out.println("Yes");
                return;
            }
        }
        System.out.println("No");
    }
}

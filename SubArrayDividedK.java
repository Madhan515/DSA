package D4T2;

import java.util.HashMap;

public class SubArrayDividedK {
    public static void main(String[] args) {
        int[] arr = {1,2,3,4,5};
        int k = 3,sum = 0, count = 0;

        HashMap<Integer, Integer> map = new HashMap<>();
        map.put(0, 1);

        for(int x : arr){
            sum += x;

            int rem = ((sum % k) + k) % k;

            count += map.getOrDefault(rem, 0);
            map.put(rem, map.getOrDefault(rem, 0) + 1);
        }
        System.out.println(count);
    }
}

package D4T2;

import java.util.HashMap;

public class LongestSubArraySumK {
    public static void main(String[] args) {
        int[] arr = {1,2,3,4};
        int k = 15,sum = 0,max = 0;

        HashMap<Integer, Integer> map = new HashMap<>();
        map.put(0,-1);

        for(int i = 0; i < arr.length;i++){
            sum += arr[i];

            if(map.containsKey(sum - k)){
                max = Math.max(max, i - map.get(sum -k));
            }else{
                map.putIfAbsent(sum, i);
            }
            System.out.println(max);
        }
    }
}

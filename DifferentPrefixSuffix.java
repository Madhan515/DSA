package D4T2;

public class DifferentPrefixSuffix {
    public static void main(String[] args) {
        int[] arr = {1,2,3,4,5};

        int total = 0, left = 0;
        int minDiff = Integer.MAX_VALUE;
        int index = -1;

        for(int x : arr){
            total += x;
        }

        for(int i = 0; i < arr.length; i++){
            int right = total - left - arr[i];

            int diff = Math.abs(left - right);

            if(diff < minDiff){
                minDiff = diff;
                index = i;
            }
            left += arr[i];
        }
        System.out.println("Index:" + index);
        System.out.println("Minimum Difference:" + minDiff);
    }
}

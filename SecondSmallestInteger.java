package D4T2;

public class SecondSmallestInteger {
    public static void main(String[] args) {
        int[] arr = {1,2,3,4,5};
        int min = Integer.MAX_VALUE;
        int second = Integer.MAX_VALUE;

        for(int x : arr){
            if(x < min){
                second = min;
                min = x;
            }else if(x < second && x != min){
                second = x;
            }
        }
        System.out.println(second == Integer.MAX_VALUE? " not found" : second);
    }
}

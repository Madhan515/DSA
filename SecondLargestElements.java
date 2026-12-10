package D4T2;

public class SecondLargestElements {
    public static void main(String[] args) {
        int[] arr = {2,4,6,8,10};
        int max = Integer.MIN_VALUE;
        int second = Integer.MIN_VALUE;

        for(int x : arr){
            if(x > max){
                second = max;
                max = x;
            }else if(x > second && x != max){
                second = x;
            }
        }
        System.out.println(second == Integer.MIN_VALUE?"not found" : second);
    }
}

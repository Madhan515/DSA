package D5T;

public class MinDistanceTwoElements {
    public static void main(String[] args) {
        int[] arr = {3,4,5,6,7,8};
        int x = 2,y= 4;

        int last = -1, min = Integer.MAX_VALUE;

        for(int i = 0; i < arr.length; i++){
            if(arr[i] == x || arr[i] == y){
                if(last != -1 && arr[i] != arr[last]){
                    min = Math.min(min, i - last);
                }
                last = i;
            }
        }
        if (min == Integer.MAX_VALUE) {
            System.out.println(-1);
        } else {
            System.out.println(min);
        }
    }
}

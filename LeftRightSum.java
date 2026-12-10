package D4T2;

public class LeftRightSum {
    public static void main(String[] args) {
        int[] arr = {1,2,3,4};

        int total = 0, left = 0;

        for(int x : arr){
            total += x;
        }

        for(int i = 0; i < arr.length;i++){
            int right = total - left - arr[i];

            System.out.println("Index:" + i + "Left:" + left + "Right:" + right);
            left += arr[i];
        }
    }
}

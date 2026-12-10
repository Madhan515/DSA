package D4T2;

public class SpiltArraySumParts {
    public static void main(String[] args) {
        int[] arr = {1,2,3,4,0};

        int total = 0, left = 0;

        for(int x : arr){
            total += x;
        }

        for(int i = 0; i < arr.length - 1; i++){
            left += arr[i];

            if(left == total - left){
                System.out.println("Can Split");
                return;
            }
        }
        System.out.println("Cannot Split");
    }
}

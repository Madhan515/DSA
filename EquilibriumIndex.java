package D4T2;

public class EquilibriumIndex {
    public static void main(String[] args) {
        int[] arr = {2,4,6,8,10};
        int total = 0, left = 0;
        
        for(int x : arr){
            total += x;
        }

        for(int i = 0; i < arr.length;i++){
            if(left == total - left - arr[i]){
                System.out.println(i);
                return;
            }
            left += arr[i];
        }
        System.out.println(-1);
    }
}

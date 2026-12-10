package D4T2;

public class PivotIndex {
    public static void main(String[] args) {
        int[] arr = {2,4,6,8,10};
        long total = 0;
        for(int x : arr){
            total += x;
        }

        long leftsum = 0;
        for(int i = 0; i < arr.length;i++){
            long rightsum = total - leftsum - arr[i];

            if(leftsum == rightsum){
                System.out.println(i);
                return;
            }
            leftsum += arr[i];
        }
        System.out.println(-1);
    }   
}

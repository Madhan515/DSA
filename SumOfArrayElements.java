package D4T2;

public class SumOfArrayElements {
    public static void main(String[] args) {
        int[] arr = {20,30,40};

        int sum = 0;

        for(int x : arr){
            sum += x;
        }
        System.out.println(sum + " ");
    }
}

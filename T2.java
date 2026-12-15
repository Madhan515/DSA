package D15T;

public class T2 {
    public static void main(String[] args) {
        int[] arr = {1,2,3};
        int n = arr.length;
        int count = n * (n + 1) / 2;
        System.out.println("Total Subarrays:" +  count);
    }
}

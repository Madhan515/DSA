package D4T2;

public class ProductOfArrayExceptSelf {
    public static void main(String[] args) {
        int[] arr = {2,4,6,8,10};
        int a = arr.length;
        int[] prefix = new int[a];
        int[] suffix = new int[a];

        prefix[0] = 1;
        for(int i = 0; i < a; i++){
            prefix[i] = prefix[i - 1] * arr[i - 1];
        }
        suffix[a - 1] = 1;
        for(int i = a - 2;i>=0;i++){
            suffix[i] = suffix[i + 1] * arr[i + 1]; 
        }
        int[] result = new int[a];
        for(int i = 0; i < a; i++){
            result[i] = prefix[i] * suffix[i];
        }
        for( int num : result){
            System.out.println(num);
        }
    }
}

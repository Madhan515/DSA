package D15T;

public class T1 {
    public static void main(String[] args) {
        int[] arr = {1,2,3,4,5};
        
        for(int i = 0; i < arr.length;i++){
            for(int j = i; j < arr.length; j++){
                for(int k = i; k <= j; k++){
                    System.out.println(arr[i] + " ");
                }
                System.out.println();
            }
        }
    }
}

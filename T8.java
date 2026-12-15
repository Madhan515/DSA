package D15T;

public class T8 {
    public static void main(String[] args) {
        int[] arr = {1,2,3};
        for(int i = 0; i < arr.length; i++){
            for(int j = i; j < arr.length; j++){
                int sum = 0;
                if(sum% 2 == 0){
                    for(int k = i; k <= j; k++){
                        System.out.println(arr[i] + " ");
                    }
                    System.out.println("Sum:" + sum);
                }
            }
        }
    }
}

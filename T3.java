package D15T;

public class T3 {
    public static void main(String[] args) {
        int[] arr = {1,2,3};

        for(int i = 0; i  < arr.length; i++){
            for(int j = i; j < arr.length; j++){
                System.out.println("Start:" + i + "end:" + j);
                System.out.println("Subarrays: [");

                for(int k = i; k <= j; k++){
                    System.out.println(arr[i]);
                    if(k < j) System.out.println(",");
                }
                System.out.println("]");
            }
        }
    }
}

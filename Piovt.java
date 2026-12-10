package D4T1;

public class Piovt {
    public static void main(String[] args) {
        int[] arr = {1,1,1,1,5,2,2};

        int len = arr.length;
        int Piovt = -1;

        for(int k = -1; k < len - 2; k ++){
            int leftsum = 0;
            int rightsum = 0;
            Piovt = k;

            for(int i = 0; i < len; i++){
                if(i < Piovt){
                    leftsum = leftsum + arr[i];
                }else if( i > Piovt){
                    rightsum = rightsum + arr[i];
                }
            }
            if(leftsum == rightsum){
                System.out.println("Index:" + Piovt);
                break;
            }
        }
    }
}

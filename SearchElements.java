package D4T2;

public class SearchElements {
    public static void main(String[] args) {
        int[] arr = {1,2,3,4,5};
        int k = 4;

        boolean found  = false;

        for(int x : arr){
            if(k == x){
                found = true;
                break;
            }
        }
        System.out.println(found);
    }
}

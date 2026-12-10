package D4T2;

public class AverageArrayElements {
    public static void main(String[] args) {
        int[] arr = {1,2,3,4,5};

        int sum = 0;

        for(int x : arr){
            sum += x;
        }

        double avg = (double) sum / arr.length;
        System.out.println(avg + "" );
    }
}

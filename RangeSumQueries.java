package D4T1;

public class RangeSumQueries {
    public static void main(String[] args) {
        int[] arr = {2,4,6,8,10};

        int [] prefix = new int[arr.length];

        prefix[0] = arr[0];

        for(int i = 1; i < arr.length;i++){
            prefix[i] = prefix[i - 1] + arr[i];
        }

        int[][] queries = {
            {1,2},
            {0,2},
            {2,3}
        };

        for(int[] q : queries){
            int l = q[0];
            int r = q[1];

            int sum = prefix[r] - (l > 0 ? prefix[l -1] : 0);
            System.out.println(sum + " ");
        }
    }
}

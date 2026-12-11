package D5T;

public class ArrayMaxSumRectangle {
    public static void main(String[] args) {
        int[][] a = {
            {1, 2, -1, -3},
            {4, 5, -2, 1},
            {-1, 3, 2, 4}
        };

        int rows = a.length;
        int cols = a[0].length;
        int max = Integer.MIN_VALUE;

        for (int left = 0; left < cols; left++) {
            int[] temp = new int[rows];

            for (int right = left; right < cols; right++) {

                for (int i = 0; i < rows; i++)
                    temp[i] += a[i][right];

                int curr = temp[0];
                int best = temp[0];

                for (int i = 1; i < rows; i++) {
                    curr = Math.max(temp[i], curr + temp[i]);
                    best = Math.max(best, curr);
                }

                max = Math.max(max, best);
            }
        }

        System.out.println(max);
    }
}
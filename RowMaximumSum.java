package D3T1;
    
import java.util.Scanner;

public class RowMaximumSum {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter rows and columns: ");
        int r = sc.nextInt();
        int c = sc.nextInt();

        int[][] a = new int[r][c];

        System.out.println("Enter elements:");
        for (int i = 0; i < r; i++) {
            for (int j = 0; j < c; j++) {
                a[i][j] = sc.nextInt();
            }
        }

        int max = Integer.MIN_VALUE;
        int row = 0;

        for (int i = 0; i < r; i++) {
            int sum = 0;

            for (int j = 0; j < c; j++) {
                sum += a[i][j];
            }

            if (sum > max) {
                max = sum;
                row = i + 1;
            }
        }

        System.out.println("Maximum Sum: " + max);
        System.out.println("Row Number: " + row);
    }
}
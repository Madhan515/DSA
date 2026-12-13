package D13T;


import java.util.Scanner;

public class NQueensProblem {

    static int n, count = 0;
    static boolean[] col, diag1, diag2;
    static int[] board;

    static void solve(int row) {

        if (row == n) {
            count++;

            for (int i = 0; i < n; i++) {
                for (int j = 0; j < n; j++) {
                    System.out.print(board[i] == j ? "Q " : ". ");
                }
                System.out.println();
            }

            System.out.println();
            return;
        }

        for (int c = 0; c < n; c++) {

            int d1 = row - c + n - 1;
            int d2 = row + c;

            if (!col[c] && !diag1[d1] && !diag2[d2]) {

                board[row] = c;

                col[c] = true;
                diag1[d1] = true;
                diag2[d2] = true;

                solve(row + 1);

                col[c] = false;
                diag1[d1] = false;
                diag2[d2] = false;
            }
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        n = sc.nextInt();

        col = new boolean[n];
        diag1 = new boolean[2 * n - 1];
        diag2 = new boolean[2 * n - 1];
        board = new int[n];

        solve(0);

        if (count == 0)
            System.out.println("No Solution");

        System.out.println("Total Solutions = " + count);
    }
}

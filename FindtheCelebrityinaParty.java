package D13T;


import java.util.Scanner;

public class FindtheCelebrityinaParty {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        int[][] a = new int[n][n];

        for (int i = 0; i < n; i++)
            for (int j = 0; j < n; j++)
                a[i][j] = sc.nextInt();

        int candidate = 0;

        // Find candidate
        for (int i = 1; i < n; i++) {
            if (a[candidate][i] == 1)
                candidate = i;
        }

        // Verify candidate
        for (int i = 0; i < n; i++) {
            if (i != candidate &&
                (a[candidate][i] == 1 || a[i][candidate] == 0)) {
                System.out.println("No Celebrity");
                return;
            }
        }

        System.out.println("Celebrity = " + candidate);
    }
}
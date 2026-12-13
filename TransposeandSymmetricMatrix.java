package D13T;

public class TransposeandSymmetricMatrix {
    public static void main(String[] args) {
        int[][] a = {{1, 2}, {2, 1}};
        int n = a.length;

        boolean symmetric = true;

        System.out.println("Transpose:");

        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                System.out.print(a[j][i] + " ");

                if (a[i][j] != a[j][i])
                    symmetric = false;
            }
            System.out.println();
        }

        System.out.println("Symmetric: " +
                (symmetric ? "Yes" : "No"));
    }
}
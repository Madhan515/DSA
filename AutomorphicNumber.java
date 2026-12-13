package D13T;


import java.util.Scanner;

public class AutomorphicNumber {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        long n = sc.nextLong();
        long square = n * n;
        long temp = n;

        long divisor = 1;

        while (temp > 0) {
            divisor *= 10;
            temp /= 10;
        }

        if (square % divisor == n)
            System.out.println("Automorphic");
        else
            System.out.println("Not Automorphic");
    }
}

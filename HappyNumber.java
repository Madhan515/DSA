package D13T;


import java.util.Scanner;

public class HappyNumber {

    static int sumSquare(int n) {
        int sum = 0;

        while (n > 0) {
            int d = n % 10;
            sum += d * d;
            n /= 10;
        }

        return sum;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();

        int slow = n, fast = n;

        do {
            slow = sumSquare(slow);
            fast = sumSquare(sumSquare(fast));
        } while (slow != fast);

        System.out.println(slow == 1 ?
            "Happy Number" : "Not Happy Number");
    }
}
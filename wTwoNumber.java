package D13T.Primeb;

public class wTwoNumber {
    public static void main(String[] args) {
        int start = 10, end = 30;

        for (int n = start; n <= end; n++) {
            boolean prime = n >= 2;

            for (int i = 2; i <= n / i && prime; i++) {
                if (n % i == 0)
                    prime = false;
            }

            if (prime)
                System.out.print(n + " ");
        }
    }
}
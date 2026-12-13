package D13T.Primeb;

public class ArmstrongNumber {
    public static void main(String[] args) {
        int n = 153, temp = n, sum = 0;
        int digits = String.valueOf(n).length();

        while (temp > 0) {
            int digit = temp % 10;
            sum += (int) Math.pow(digit, digits);
            temp /= 10;
        }

        System.out.println(n == sum ? "Armstrong" : "Not Armstrong");
    }
}
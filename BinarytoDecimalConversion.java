package D13T;


import java.util.Scanner;

public class BinarytoDecimalConversion {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        String s = sc.next();
        int decimal = 0;

        for (int i = 0; i < s.length(); i++) {
            decimal = decimal * 2 + (s.charAt(i) - '0');
        }

        System.out.println(decimal);
    }
}
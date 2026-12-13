package D13T;


import java.util.Scanner;

public class ValidateaPassword {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        String s = sc.nextLine();

        boolean upper = false;
        boolean lower = false;
        boolean digit = false;
        boolean special = false;
        boolean space = false;

        for (char c : s.toCharArray()) {

            if (Character.isUpperCase(c))
                upper = true;
            else if (Character.isLowerCase(c))
                lower = true;
            else if (Character.isDigit(c))
                digit = true;
            else if (Character.isWhitespace(c))
                space = true;
            else
                special = true;
        }

        if (s.length() >= 8 && upper && lower &&
            digit && special && !space) {

            System.out.println("Valid Password");
        }
        else {
            System.out.println("Invalid Password");
        }
    }
}
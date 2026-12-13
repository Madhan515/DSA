package D13T;


import java.util.Scanner;

public class FindAllPermutationsofaString {

    static void permute(String s, int index) {

        if (index == s.length()) {
            System.out.print(s + " ");
            return;
        }

        for (int i = index; i < s.length(); i++) {

            char[] a = s.toCharArray();

            char temp = a[index];
            a[index] = a[i];
            a[i] = temp;

            permute(new String(a), index + 1);
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        String s = sc.nextLine();

        permute(s, 0);
    }
}
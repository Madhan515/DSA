package D13T;


import java.util.Scanner;

public class ReverseWordsinaSentence {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        String s = sc.nextLine();

        String[] words = s.trim().split("\\s+");

        StringBuilder ans = new StringBuilder();

        for (int i = words.length - 1; i >= 0; i--) {
            ans.append(words[i]).append(" ");
        }

        System.out.println(ans.toString().trim());
    }
}
package D13T.Primeb;

public class AnagramStrings {
    public static void main(String[] args) {
        String s1 = "Dormitory".toLowerCase().replace(" ", "");
        String s2 = "Dirty room".toLowerCase().replace(" ", "");

        int[] freq = new int[128];

        for (char c : s1.toCharArray())
            freq[c]++;

        for (char c : s2.toCharArray())
            freq[c]--;

        boolean anagram = s1.length() == s2.length();

        for (int n : freq) {
            if (n != 0) {
                anagram = false;
                break;
            }
        }

        System.out.println(anagram ? "Anagram" : "Not Anagram");
    }
}
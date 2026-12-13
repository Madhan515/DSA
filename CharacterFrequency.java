package D13T.Primeb;

public class CharacterFrequency {
    public static void main(String[] args) {
        String s = "banana";
        int[] freq = new int[128];

        for (char c : s.toCharArray())
            freq[c]++;

        for (int i = 0; i < 128; i++) {
            if (freq[i] > 0)
                System.out.print((char)i + "=" + freq[i] + " ");
        }
    }
}
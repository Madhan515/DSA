package D13T;

public class FirstNonRepeatingCharacter {
    public static void main(String[] args) {
        String s = "swiss";
        int[] freq = new int[128];

        for (char c : s.toCharArray())
            freq[c]++;

        for (char c : s.toCharArray()) {
            if (freq[c] == 1) {
                System.out.println(c);
                return;
            }
        }

        System.out.println("No unique character");
    }
}
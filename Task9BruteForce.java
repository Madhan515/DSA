package D3T1;

public class Task9BruteForce {
    public static void main(String[] args) {

        int[] arr = {100, 4, 200, 1, 3, 2, 5};

        int maxLength = 0;
        int bestStart = 0;

        for (int i = 0; i < arr.length; i++) {

            int current = arr[i];
            int length = 1;

            while (true) {

                boolean found = false;

                for (int j = 0; j < arr.length; j++) {

                    if (arr[j] == current + 1) {
                        current++;
                        length++;
                        found = true;
                        break;
                    }
                }

                if (!found) {
                    break;
                }
            }

            if (length > maxLength) {
                maxLength = length;
                bestStart = current - length + 1;
            }
        }

        System.out.print("Longest Consecutive Sequence: ");

        for (int i = 0; i < maxLength; i++) {
            System.out.print(bestStart + i);

            if (i < maxLength - 1) {
                System.out.print(", ");
            }
        }

        System.out.println();
        System.out.println("Length: " + maxLength);
    }
}
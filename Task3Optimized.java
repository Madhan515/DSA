package D3T1;

public class Task3Optimized {
    public static void main(String[] args) {

        int[] arr = {45000, 65000, 35000, 90000, 65000, 80000};

        int highest = 0;
        int second = 0;

        boolean firstFound = false;
        boolean secondFound = false;

        for (int num : arr) {

            if (!firstFound || num > highest) {

                if (firstFound) {
                    second = highest;
                    secondFound = true;
                }

                highest = num;
                firstFound = true;

            } else if (num < highest &&
                       (!secondFound || num > second)) {

                second = num;
                secondFound = true;
            }
        }

        if (secondFound) {
            System.out.println("Second Highest Salary: " + second);
        } else {
            System.out.println("Second highest not found");
        }
    }
}
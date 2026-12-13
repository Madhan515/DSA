package D13T;

public class MajorityElement {
    public static void main(String[] args) {
        int[] a = {3, 3, 4, 2, 3, 3, 3};

        int candidate = 0, count = 0;

        for (int x : a) {
            if (count == 0)
                candidate = x;

            count += (x == candidate) ? 1 : -1;
        }

        count = 0;

        for (int x : a) {
            if (x == candidate)
                count++;
        }

        if (count > a.length / 2)
            System.out.println(candidate);
        else
            System.out.println("No Majority Element");
    }
}
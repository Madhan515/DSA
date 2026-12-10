package D4T2;

public class MajorityElements {
    public static void main(String[] args) {
        int[] arr = {2, 2, 1, 1, 2, 2, 2};

        int candidate = 0, count = 0;

        for (int x : arr) {
            if (count == 0)
                candidate = x;

            count += (x == candidate) ? 1 : -1;
        }

        count = 0;

        for (int x : arr)
            if (x == candidate)
                count++;

        System.out.println(count > arr.length / 2
                ? candidate : "No Majority Element");
    }
}
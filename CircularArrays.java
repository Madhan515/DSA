package D15T;

public class CircularArrays {
    public static void main(String[] args) {
        int[] a = {5, -3, 5};

        int total = 0;
        int max = a[0], min = a[0];
        int sumMax = 0, sumMin = 0;

        for (int x : a) {

            sumMax = Math.max(x, sumMax + x);
            max = Math.max(max, sumMax);

            sumMin = Math.min(x, sumMin + x);
            min = Math.min(min, sumMin);

            total += x;
        }

        int circular = total - min;

        int ans = (max < 0) ? max : Math.max(max, circular);

        System.out.println("Maximum Circular Sum = " + ans);
    }
}

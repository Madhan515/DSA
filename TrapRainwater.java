package D4T2;

public class TrapRainwater {
    public static void main(String[] args) {
        int[] a = {3, 0, 2, 0, 4};

        int left = 0, right = a.length - 1;
        int leftMax = 0, rightMax = 0, water = 0;

        while (left < right) {
            if (a[left] < a[right]) {
                leftMax = Math.max(leftMax, a[left]);
                water += leftMax - a[left++];
            } else {
                rightMax = Math.max(rightMax, a[right]);
                water += rightMax - a[right--];
            }
        }

        System.out.println("Trapped Water: " + water);
    }
}
package D13T;

public class SearchinRotatedSortedArray {
    public static void main(String[] args) {
        int[] a = {4, 5, 6, 7, 0, 1, 2};
        int target = 0;

        int left = 0, right = a.length - 1;
        int ans = -1;

        while (left <= right) {
            int mid = left + (right - left) / 2;

            if (a[mid] == target) {
                ans = mid;
                break;
            }

            if (a[left] <= a[mid]) {
                if (target >= a[left] && target < a[mid])
                    right = mid - 1;
                else
                    left = mid + 1;
            } else {
                if (target > a[mid] && target <= a[right])
                    left = mid + 1;
                else
                    right = mid - 1;
            }
        }

        System.out.println(ans);
    }
}
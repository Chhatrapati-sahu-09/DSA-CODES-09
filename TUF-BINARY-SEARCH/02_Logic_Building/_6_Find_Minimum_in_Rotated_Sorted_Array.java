
public class _6_Find_Minimum_in_Rotated_Sorted_Array {

    // Brute Force - Linear Search
    public static int brute(int[] arr) {
        int mini = Integer.MAX_VALUE;

        for (int i = 0; i < arr.length; i++) {
            mini = Math.min(mini, arr[i]);
        }

        return mini;
    }

    // Optimal - Binary Search
    public static int optimal(int[] arr) {
        int low = 0;
        int high = arr.length - 1;
        int ans = Integer.MAX_VALUE;

        while (low <= high) {
            int mid = low + (high - low) / 2;

            // Entire search space is sorted
            if (arr[low] <= arr[high]) {
                ans = Math.min(ans, arr[low]);
                break;
            }

            // Left half is sorted
            if (arr[low] <= arr[mid]) {
                ans = Math.min(ans, arr[low]);
                low = mid + 1;
            }

            // Right half is sorted
            else {
                ans = Math.min(ans, arr[mid]);
                high = mid - 1;
            }
        }

        return ans;
    }

    public static void main(String[] args) {
        int[] arr = { 4, 5, 6, 7, 0, 1, 2 };

        System.out.println("Brute: " + brute(arr));
        System.out.println("Optimal: " + optimal(arr));
    }
}

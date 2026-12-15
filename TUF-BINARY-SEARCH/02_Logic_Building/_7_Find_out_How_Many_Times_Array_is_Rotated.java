
public class _7_Find_out_How_Many_Times_Array_is_Rotated {

    // Brute Force
    public static int brute(int[] arr) {
        int mini = Integer.MAX_VALUE;
        int index = -1;

        for (int i = 0; i < arr.length; i++) {
            if (arr[i] < mini) {
                mini = arr[i];
                index = i;
            }
        }

        return index;
    }

    // Optimal - Binary Search
    public static int optimal(int[] arr) {
        int low = 0;
        int high = arr.length - 1;

        while (low <= high) {

            // Entire search space is sorted
            if (arr[low] <= arr[high]) {
                return low;
            }

            int mid = low + (high - low) / 2;

            // Left half is sorted
            if (arr[low] <= arr[mid]) {
                low = mid + 1;
            }

            // Right half is sorted
            else {
                high = mid;
            }
        }

        return 0;
    }

    public static void main(String[] args) {
        int[] arr = { 4, 5, 6, 7, 0, 1, 2 };

        System.out.println("Brute: " + brute(arr));
        System.out.println("Optimal: " + optimal(arr));
    }
}

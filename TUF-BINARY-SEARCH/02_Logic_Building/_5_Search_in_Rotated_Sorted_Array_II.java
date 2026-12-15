
public class _5_Search_in_Rotated_Sorted_Array_II {

    // Brute Force
    public static boolean brute(int[] arr, int target) {
        for (int num : arr) {
            if (num == target) {
                return true;
            }
        }

        return false;
    }

    // Optimal - Binary Search
    public static boolean optimal(int[] arr, int target) {
        int low = 0;
        int high = arr.length - 1;

        while (low <= high) {
            int mid = low + (high - low) / 2;

            if (arr[mid] == target) {
                return true;
            }

            // Duplicates make sorted half ambiguous
            if (arr[low] == arr[mid] && arr[mid] == arr[high]) {
                low++;
                high--;
                continue;
            }

            // Left half is sorted
            if (arr[low] <= arr[mid]) {

                if (target >= arr[low] && target < arr[mid]) {
                    high = mid - 1;
                } else {
                    low = mid + 1;
                }
            }

            // Right half is sorted
            else {

                if (target > arr[mid] && target <= arr[high]) {
                    low = mid + 1;
                } else {
                    high = mid - 1;
                }
            }
        }

        return false;
    }

    public static void main(String[] args) {
        int[] arr = { 3, 1, 2, 3, 3, 3, 3 };
        int target = 1;

        System.out.println("Brute: " + brute(arr, target));
        System.out.println("Optimal: " + optimal(arr, target));
    }
}

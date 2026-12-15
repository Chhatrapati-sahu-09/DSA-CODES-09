
public class _9_Count_Occurrences_in_Sorted_Array {

    // Brute Force
    public static int brute(int[] arr, int target) {
        int count = 0;

        for (int i = 0; i < arr.length; i++) {
            if (arr[i] == target) {
                count++;
            }
        }

        return count;
    }

    // Lower Bound
    private static int lowerBound(int[] arr, int target) {
        int low = 0;
        int high = arr.length - 1;
        int ans = arr.length;

        while (low <= high) {
            int mid = low + (high - low) / 2;

            if (arr[mid] >= target) {
                ans = mid;
                high = mid - 1;
            } else {
                low = mid + 1;
            }
        }

        return ans;
    }

    // Upper Bound
    private static int upperBound(int[] arr, int target) {
        int low = 0;
        int high = arr.length - 1;
        int ans = arr.length;

        while (low <= high) {
            int mid = low + (high - low) / 2;

            if (arr[mid] > target) {
                ans = mid;
                high = mid - 1;
            } else {
                low = mid + 1;
            }
        }

        return ans;
    }

    // Optimal
    public static int optimal(int[] arr, int target) {

        int first = lowerBound(arr, target);

        // Target does not exist
        if (first == arr.length || arr[first] != target) {
            return 0;
        }

        int last = upperBound(arr, target);

        return last - first;
    }

    public static void main(String[] args) {
        int[] arr = { 1, 2, 2, 2, 3, 4, 4, 5 };
        int target = 2;

        System.out.println("Brute: " + brute(arr, target));
        System.out.println("Optimal: " + optimal(arr, target));
    }
}

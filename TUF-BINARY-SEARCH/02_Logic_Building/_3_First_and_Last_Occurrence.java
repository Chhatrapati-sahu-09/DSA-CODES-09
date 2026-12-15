
import java.util.Arrays;

public class _3_First_and_Last_Occurrence {

    // Brute Force
    public static int[] brute(int[] arr, int target) {
        int first = -1;
        int last = -1;

        for (int i = 0; i < arr.length; i++) {
            if (arr[i] == target) {
                if (first == -1) {
                    first = i;
                }
                last = i;
            }
        }

        return new int[] { first, last };
    }

    // Find First Occurrence
    private static int firstOccurrence(int[] arr, int target) {
        int low = 0;
        int high = arr.length - 1;
        int ans = -1;

        while (low <= high) {
            int mid = low + (high - low) / 2;

            if (arr[mid] == target) {
                ans = mid;
                high = mid - 1;
            } else if (arr[mid] < target) {
                low = mid + 1;
            } else {
                high = mid - 1;
            }
        }

        return ans;
    }

    // Find Last Occurrence
    private static int lastOccurrence(int[] arr, int target) {
        int low = 0;
        int high = arr.length - 1;
        int ans = -1;

        while (low <= high) {
            int mid = low + (high - low) / 2;

            if (arr[mid] == target) {
                ans = mid;
                low = mid + 1;
            } else if (arr[mid] < target) {
                low = mid + 1;
            } else {
                high = mid - 1;
            }
        }

        return ans;
    }

    // Optimal
    public static int[] optimal(int[] arr, int target) {
        return new int[] {
                firstOccurrence(arr, target),
                lastOccurrence(arr, target)
        };
    }

    public static void main(String[] args) {
        int[] arr = { 2, 4, 4, 4, 4, 6, 7 };
        int target = 4;

        System.out.println("Brute: " +
                Arrays.toString(brute(arr, target)));

        System.out.println("Optimal: " +
                Arrays.toString(optimal(arr, target)));
    }
}

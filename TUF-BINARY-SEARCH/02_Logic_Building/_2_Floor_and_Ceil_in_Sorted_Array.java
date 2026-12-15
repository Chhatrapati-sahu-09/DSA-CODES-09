
import java.util.Arrays;

public class _2_Floor_and_Ceil_in_Sorted_Array {

    // Brute Force
    public static int[] getFloorAndCeilBrute(int[] arr, int x) {
        int floor = -1;
        int ceil = -1;

        for (int num : arr) {
            if (num <= x) {
                floor = num;
            }

            if (num >= x && ceil == -1) {
                ceil = num;
            }
        }

        return new int[] { floor, ceil };
    }

    // Optimal - Binary Search
    public static int[] getFloorAndCeilOptimal(int[] arr, int x) {
        int low = 0;
        int high = arr.length - 1;

        int floor = -1;
        int ceil = -1;

        while (low <= high) {
            int mid = low + (high - low) / 2;

            if (arr[mid] == x) {
                return new int[] { x, x };
            } else if (arr[mid] < x) {
                floor = arr[mid];
                low = mid + 1;
            } else {
                ceil = arr[mid];
                high = mid - 1;
            }
        }

        return new int[] { floor, ceil };
    }

    public static void main(String[] args) {
        int[] arr = { 3, 4, 4, 7, 8, 10 };
        int x = 5;

        System.out.println("Brute: " +
                Arrays.toString(getFloorAndCeilBrute(arr, x)));

        System.out.println("Optimal: " +
                Arrays.toString(getFloorAndCeilOptimal(arr, x)));
    }
}

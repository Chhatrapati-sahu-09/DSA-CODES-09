
public class _1_Search_Insert_Position {

    public static int bruteSearchInsert(int[] arr, int target) {
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] >= target) {
                return i;
            }
        }

        return arr.length;
    }

    // Optimal solution using binary search.
    public static int searchInsert(int[] arr, int target) {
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

    public static void main(String[] args) {
        int[] arr = { 1, 3, 5, 6 };
        int target = 2;

        System.out.println("Brute force: " + bruteSearchInsert(arr, target));
        System.out.println("Optimal: " + searchInsert(arr, target));
    }
}

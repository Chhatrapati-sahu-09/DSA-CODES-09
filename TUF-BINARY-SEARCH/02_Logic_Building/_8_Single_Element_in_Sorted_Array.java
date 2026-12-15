
public class _8_Single_Element_in_Sorted_Array {

    // Brute Force
    public static int brute(int[] arr) {

        for (int i = 0; i < arr.length; i++) {

            int count = 0;

            for (int j = 0; j < arr.length; j++) {
                if (arr[i] == arr[j]) {
                    count++;
                }
            }

            if (count == 1) {
                return arr[i];
            }
        }

        return -1;
    }

    // Optimal - Binary Search
    public static int optimal(int[] arr) {

        int n = arr.length;

        if (n == 1) {
            return arr[0];
        }

        if (arr[0] != arr[1]) {
            return arr[0];
        }

        if (arr[n - 1] != arr[n - 2]) {
            return arr[n - 1];
        }

        int low = 1;
        int high = n - 2;

        while (low <= high) {

            int mid = low + (high - low) / 2;

            // Found the single element
            if (arr[mid] != arr[mid - 1] &&
                    arr[mid] != arr[mid + 1]) {
                return arr[mid];
            }

            // Even index should match next element
            if ((mid % 2 == 0 && arr[mid] == arr[mid + 1]) ||
                    (mid % 2 == 1 && arr[mid] == arr[mid - 1])) {

                low = mid + 1;
            } else {
                high = mid - 1;
            }
        }

        return -1;
    }

    public static void main(String[] args) {
        int[] arr = { 1, 1, 2, 3, 3, 4, 4, 5, 5 };

        System.out.println("Brute: " + brute(arr));
        System.out.println("Optimal: " + optimal(arr));
    }
}

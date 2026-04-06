import java.util.*;

public class Problem_6 {

    // Linear Search
    public static void linearSearch(int[] arr, int target) {
        int comparisons = 0;
        boolean found = false;

        for (int x : arr) {
            comparisons++;
            if (x == target) {
                found = true;
                break;
            }
        }

        System.out.println("Linear Found: " + found +
                ", Comparisons: " + comparisons);
    }

    // Binary floor & ceiling
    public static void binarySearch(int[] arr, int target) {
        int low = 0, high = arr.length - 1;
        int floor = -1, ceil = -1;

        while (low <= high) {
            int mid = (low + high) / 2;

            if (arr[mid] == target) {
                floor = ceil = arr[mid];
                break;
            } else if (arr[mid] < target) {
                floor = arr[mid];
                low = mid + 1;
            } else {
                ceil = arr[mid];
                high = mid - 1;
            }
        }

        System.out.println("Floor: " + floor + ", Ceiling: " + ceil);
    }

    public static void main(String[] args) {
        int[] arr = {10, 25, 50, 100};

        linearSearch(arr, 30);
        binarySearch(arr, 30);
    }
}
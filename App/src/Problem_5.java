import java.util.*;

public class Problem_5 {

    // Linear Search
    public static void linearSearch(String[] arr, String target) {
        int first = -1, last = -1, comparisons = 0;

        for (int i = 0; i < arr.length; i++) {
            comparisons++;
            if (arr[i].equals(target)) {
                if (first == -1) first = i;
                last = i;
            }
        }

        System.out.println("Linear → First: " + first + ", Last: " + last +
                ", Comparisons: " + comparisons);
    }

    // Binary Search + count
    public static void binarySearch(String[] arr, String target) {
        int low = 0, high = arr.length - 1, comparisons = 0;
        int found = -1;

        while (low <= high) {
            comparisons++;
            int mid = (low + high) / 2;

            if (arr[mid].equals(target)) {
                found = mid;
                break;
            } else if (arr[mid].compareTo(target) < 0)
                low = mid + 1;
            else
                high = mid - 1;
        }

        int count = 0;
        for (String s : arr)
            if (s.equals(target)) count++;

        System.out.println("Binary → Index: " + found +
                ", Count: " + count +
                ", Comparisons: " + comparisons);
    }

    public static void main(String[] args) {
        String[] arr = {"accA", "accB", "accB", "accC"};

        linearSearch(arr, "accB");
        binarySearch(arr, "accB");
    }
}
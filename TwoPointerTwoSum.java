import java.util.Arrays;

/**
 * Two Sum solution using a sorted copy and two pointers that move toward each other.
 * Time: O(n log n) | Space: O(n)
 *
 * @author Elizabeth Cook
 * @author Eric Newport
 * @version 2026-11-22
 */
public class TwoPointerTwoSum implements TwoSum {
    // Return two values from distinct positions, or null if none match.
    public int[] findPair(int[] numbers, int target) {
        // Sort a copy so the original array is not modified.
        int[] sorted = numbers.clone();
        Arrays.sort(sorted);

        // Start one pointer at the smallest value and one at the largest.
        int left = 0;
        int right = sorted.length - 1;

        // Stopping when the pointers meet means no element is paired with itself.
        while (left < right) {
            // Add as longs so two large ints can't overflow.
            long sum = (long) sorted[left] + sorted[right];
            // Returns the pair as soon as it adds up to the target.
            if (sum == target) {
                return new int[] {sorted[left], sorted[right]};
            }
            if (sum < target) {
                left++; // sum too small: move to a larger value
            } else {
                right--; // sum too large: move to a smaller value
            }
        }
        // The case where no pair of numbers adds up to the target.
        return null;
    }

    // Smoke test. Expected output: [3, 5]
    public static void main(String[] args) {
        int[] numbers = {8, 1, 5, 3};
        System.out.println(Arrays.toString(new TwoPointerTwoSum().findPair(numbers, 8)));
    }
}

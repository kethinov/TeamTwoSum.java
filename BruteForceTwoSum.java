/**
 * Two Sum solution using brute force: checks every pair with nested loops.
 * Time: O(n^2) | Space: O(1)
 *
 * @author Anthony Caldera
 * @author Aya Dei
 * @version 2026-12-14
 */
public class BruteForceTwoSum implements TwoSum {
    public int[] findPair(int[] nums, int target) {
        // Iterate through each number as the first number in the sum.
        for (int i = 0; i < nums.length; i++) {
            // Iterate through each number after nums[i] as the second number in the sum.
            // Starting at i + 1 means no element is paired with itself and no pair is checked twice.
            for (int j = i + 1; j < nums.length; j++) {
                // Returns the first pair of numbers that add up to the target.
                // Add as longs so two large ints can't overflow and wrap around to the target.
                long sum = (long) nums[i] + nums[j];
                if (sum == target) {
                    return new int[] {nums[i], nums[j]};
                }
            }
        }
        // The case where no pair of numbers adds up to the target.
        return null;
    }
}

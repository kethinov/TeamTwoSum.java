import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;

 /**
 * Two Sum solution using a single-pass hash map.
 * Time: O(n) | Space: O(n)
 *
 * @author Tyler Orsini
 * @author Sean Daugherty
 * @version 2026-12-14
 */

public class HashMapTwoSum implements TwoSum {

    // Implements TwoSum interface.

    public int[] findPair(int[] nums, int target) {
        return twoSum(nums, target);
    }

    // Returns two values from nums that sum to target, or null if none exist.
    // For each element, checks whether its complement (target - nums[i]) has already been seen. Storing after the lookup prevents an element from matching itself.
    // The complement is computed as a long so it can't overflow. If it is outside the int range, no int in the map can match it.

    public static int[] twoSum(int[] nums, int target) {
        Map<Integer, Integer> seen = new HashMap<>();

        for (int i = 0; i < nums.length; i++) {
            long complement = (long) target - nums[i]; // value needed to complete the pair
            if (complement >= Integer.MIN_VALUE && complement <= Integer.MAX_VALUE
                    && seen.containsKey((int) complement)) {
                return new int[] { (int) complement, nums[i] };
            }
            seen.put(nums[i], i); // store after lookup to avoid self-match
        }

        return null; // no valid pair found
    }

    // Smoke test. Expected output: [5, 3]

    public static void main(String[] args) {
        int[] result = twoSum(new int[] {8, 1, 5, 3}, 8);
        System.out.println(Arrays.toString(result));
    }

}

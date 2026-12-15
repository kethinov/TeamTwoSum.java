
# Team Two Sum

For our CSCI 3015 project, we’re comparing three ways to solve Two Sum: brute force, sorting with two pointers, and a hash map. This repository contains Java implementations of all three approaches and a shared test suite. Group B wrote the two-pointer approach.

## How it works

`TwoPointerTwoSum.findPair(numbers, target)` finds two values at different positions that add up to the target. It sorts a copy of the input array, then starts one pointer at each end. If the sum is too small, the left pointer moves right. If the sum is too large, the right pointer moves left. The method returns the matching values, or `null` if no pair exists.

## Run the example

From the folder containing `TwoPointerTwoSum.java`, run:

```bash
javac TwoPointerTwoSum.java
java TwoPointerTwoSum
```

The example uses `[8, 1, 5, 3]` with a target of `8`. After sorting, the method checks `1 + 8`, then `1 + 5`, and finally `3 + 5`. The program prints:

```text
[3, 5]
```

## Performance

Sorting takes O(n log n) time, and the two-pointer scan takes O(n) time, so the overall running time is O(n log n). The sorted copy uses O(n) extra space and keeps the original input array unchanged.

## Testing

The implementation passed seven preliminary checks, including duplicate values, negative numbers, and inputs with no matching pair. All three approaches now pass the team’s 21 shared test cases in `TwoSumTest.java`, including cases with `Integer.MAX_VALUE` and `Integer.MIN_VALUE` that check for integer overflow. The test suite also benchmarks each approach on inputs of up to 1,000,000 numbers. It times each size 15 times and reports the median, mean, standard deviation, and minimum, along with how much memory one call allocates. To run them against a solution:

```bash
javac *.java
java TwoSumTest TwoPointerTwoSum
```

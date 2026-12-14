"""
Given an array of integers nums and an integer k,
return the total number of subarrays whose sum equals to k.

A subarray is a contiguous non-empty sequence of elements within an array.

Example 1:
Input: nums = [1,1,1], k = 2
Output: 2

Example 2:
Input: nums = [1,2,3], k = 3
Output: 2
"""

class Solution {
    public int subarraySum(int[] nums, int k) {
        // create a counter for each number in nums
        Map<Integer, Integer> counter = new HashMap<>();
        counter.put(0, 1); // Initialize with sum 0 having one occurrence

        int sum = 0;
        int count = 0;

        for (int num : nums) {
            sum += num;

            // Check if there is a prefix sum that we can subtract to get k
            if (counter.containsKey(sum - k)) {
                count += counter.get(sum - k);
            }

            // Update the counter for the current sum
            counter.put(sum, counter.getOrDefault(sum, 0) + 1);
        }

        return count;
    }
}
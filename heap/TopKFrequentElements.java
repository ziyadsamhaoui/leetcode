"""
Given an integer array nums and an integer k, return the k most frequent elements.
You may return the answer in any order.

Example 1:

Input: nums = [1,1,1,2,2,3], k = 2
Output: [1,2]

Example 2:

Input: nums = [1], k = 1
Output: [1]

Example 3:

Input: nums = [1,2,1,2,1,2,3,1,3,2], k = 2
Output: [1,2]
"""

class Solution {
    public int[] topKFrequent(int[] nums, int k) {
        // create a counter for each number in nums
        Map<Integer, Integer> counter = new HashMap<>();

        for(int num : nums){
            counter.put(num, counter.getOrDefault(num, 0) + 1);
        }

        // sort the counter map using a list
        List<Map.Entry<Integer,Integer>> mapAsList = new ArrayList<>(counter.entrySet());
        mapAsList.sort(Map.Entry.<Integer,Integer>comparingByValue().reversed());

        // adding k elements from mapAsList to result
        int[] result = new int[k];
        for(int i=0; i < k ; i++){
            result[i] = mapAsList.get(i).getKey();
        }

        return result;
    }
}
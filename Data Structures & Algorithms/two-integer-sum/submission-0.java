class Solution {
    public int[] twoSum(int[] nums, int target) {
        Map<Integer, Integer> pairs = new HashMap<>();
        int [] result = new int[2];
        for (int i = 0; i <nums.length(); i++) {
            pairs.put(nums[i], i);
        }

        for (int i = 0; i < nums.length(); i++) {
            int diff = target - nums[i];
            if (pairs.containsKey(diff) && pairs.get(diff) != i) {
                return new int[](i, pairs.get(diff));
            }
        }
        return new int[0];
    }
}

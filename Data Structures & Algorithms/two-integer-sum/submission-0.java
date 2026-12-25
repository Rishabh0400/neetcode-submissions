class Solution {
    public int[] twoSum(int[] nums, int target) {
        HashMap<Integer, Integer> map = new HashMap<>();
        for (int i = 0; i < nums.length; i++) {
            map.put(nums[i], i);
        }
        for (Map.Entry<Integer, Integer> entry : map.entrySet()) {
            int complement = target - entry.getKey();
            if (map.containsKey(complement)) {
                return new int[]{entry.getValue(), map.get(complement)};
            }
        }
        return new int[]{};
    }
}

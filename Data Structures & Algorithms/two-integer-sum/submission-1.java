class Solution {
    public int[] twoSum(int[] nums, int target) {
        HashMap<Integer, Integer> has = new HashMap<>();
        for(int i = 0; i < nums.length; i++) {
            int diff = target - nums[i];
            if(has.containsKey(diff)){
                return new int[]{has.get(diff), i};
            }
            has.put(nums[i], i);
        }
        return new int[]{-1,-1};
    }
}

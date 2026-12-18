class Solution {
    public List<List<Integer>> threeSum(int[] nums) {
        List<List<Integer>> res = new ArrayList<>();
        Arrays.sort(nums);
        for(int j = nums.length-1; j > 0; j--) {
            if(nums[j] < 0) break;
            if(j < nums.length-1 && nums[j] == nums[j+1]) continue;
            int l = 0, r = j-1;
            while(l < r) {
                int sum = nums[l] + nums[r] + nums[j];
                if(sum>0){
                    r--;
                }
                else if(sum<0) {
                    l++;
                }
                else{
                    res.add(Arrays.asList(nums[l],nums[r],nums[j]));
                    l++;
                    r--;
                    while(l<r && nums[l-1]==nums[l]){l++;}
                }
            }
        }
        return res;
    }
}

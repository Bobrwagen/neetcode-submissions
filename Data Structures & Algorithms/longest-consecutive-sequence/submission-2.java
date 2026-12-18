class Solution {
    public int longestConsecutive(int[] nums) {
        HashSet<Integer> set = new HashSet<>();
        for(int n : nums){
            set.add(n);
        }
        int res = 0;
        for(int n: nums){
            if(set.contains(n-1)){
                continue;
            }
            int curr = 1;
            do{
                res = Math.max(res, curr);
            }
            while(set.contains(n+curr++));
        }
        return res;
    }
}

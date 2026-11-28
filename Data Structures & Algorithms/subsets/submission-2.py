class Solution:
    def subsets(self, nums: List[int]) -> List[List[int]]:
        n = len(nums)
        res = []
        curr = []
        def backTrack(ind):
            if ind == n:
                res.append(curr.copy())
                return
            curr.append(nums[ind])
            backTrack(ind+1)
            curr.pop()
            backTrack(ind+1)
        backTrack(0)
        return res

            
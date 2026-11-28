class Solution:
    def combinationSum(self, nums: List[int], target: int) -> List[List[int]]:
        vis = set()
        n = len(nums)
        res = []
        curr = []
        currSum = 0
        def dfs(ind):
            nonlocal currSum
            if ind >= n:
                return
            if currSum >= target:
                if tuple(curr) not in vis and currSum == target:
                    vis.add(tuple(curr))
                    res.append(curr.copy())
                return
            curr.append(nums[ind])
            currSum+= nums[ind]
            dfs(ind)
            curr.pop()
            currSum -= nums[ind]
            dfs(ind+1)
        dfs(0)
        return res
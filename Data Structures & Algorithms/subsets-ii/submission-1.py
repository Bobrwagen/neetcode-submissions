class Solution:
    def subsetsWithDup(self, nums: List[int]) -> List[List[int]]:
        vis = set()
        nums = sorted(nums)
        res = []
        curr = []
        def dfs(ind):
            if ind >= len(nums):
                ent = tuple(curr)
                if ent not in vis:
                    res.append(curr.copy())
                    vis.add(ent)
                return
            curr.append(nums[ind])
            dfs(ind+1)
            curr.pop()
            while ind + 1 < len(nums) and nums[ind] == nums[ind + 1]:
                ind += 1
            dfs(ind+1)
        dfs(0)
        return res

        
class Solution:
    def permute(self, nums: List[int]) -> List[List[int]]:
        res = []
        tabu = [False] * len(nums)
        curr = []
        n = len(nums)
        def dfs():
            if all(tabu):
                res.append(curr.copy())
            for i in range(n):
                if not tabu[i]:
                    curr.append(nums[i])
                    tabu[i] = True
                    dfs()
                    tabu[i] = False
                    curr.pop()
        dfs()
        return res
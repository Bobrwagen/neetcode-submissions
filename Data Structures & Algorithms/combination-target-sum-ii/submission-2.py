import heapq

class Solution:
    def combinationSum2(self, candidates: List[int], target: int) -> List[List[int]]:
        candidates.sort()
        res = []
        currSum = 0
        curr = []
        def dfs(ind):
            nonlocal currSum
            if currSum == target:
                res.append(curr.copy())
                return
            if ind >= len(candidates) or currSum > target:
                return
            curr.append(candidates[ind])
            currSum += candidates[ind]
            dfs(ind+1)
            curr.pop()
            currSum -= candidates[ind]
            
            nxt = ind + 1
            while nxt < len(candidates) and candidates[nxt] == candidates[ind]:
                nxt += 1
            dfs(nxt)
        dfs(0)
        return res
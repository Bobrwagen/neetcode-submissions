class Solution:
    def partition(self, s: str) -> List[List[str]]:
        def isPal(s):
            l = 0
            r = len(s) - 1
            while l <= r:
                if s[l] != s[r]:
                    return False
                l += 1
                r -= 1
            return True
        
        curr = []
        res = []
        n = len(s)
        items = [False] * len(s)
        def dfs(start):
            if start >= n:
                res.append(curr.copy())
                return
            for i in range(start, n):
                piece = s[start:i + 1]
                if isPal(piece):
                    curr.append(piece)
                    dfs(i + 1)
                    curr.pop()
        dfs(0)
        return res
                

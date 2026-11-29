class Solution:
    def maxAreaOfIsland(self, grid: List[List[int]]) -> int:
        vis = set()
        res = 0
        n = len(grid)
        m = len(grid[0])
        def dfs(l, r):
            if l < 0 or r < 0 or l >= n or r >= m or (l,r) in vis or grid[l][r] == 0:
                return 0
            vis.add((l, r))
            return 1 + dfs(l+1,r) + dfs(l-1,r) + dfs(l,r+1) + dfs(l,r-1)
        
        for i in range(n):
            for j in range(m):
                if (i, j) in vis:
                    continue
                if grid[i][j] == 1:
                    res = max(res, dfs(i,j))
        return res
class Solution:
    def numIslands(self, grid: List[List[str]]) -> int:
        vis = set()
        n = len(grid)
        m = len(grid[0])
        def dfs(l, r):
            if l < 0 or r < 0 or l >= n or r >= m or (l,r) in vis:
                return
            if grid[l][r] == '1':
                vis.add((l,r))
                dfs(l+1, r)
                dfs(l-1, r)
                dfs(l, r+1)
                dfs(l, r-1)

        res = 0
        for i in range(n):
            for j in range(m):
                if (i, j) in vis:
                    continue
                if grid[i][j] == '1':
                    res += 1
                    dfs(i, j)
        return res
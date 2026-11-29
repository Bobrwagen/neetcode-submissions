class Solution:
    def exist(self, board: List[List[str]], word: str) -> bool:
        ind = 0
        m = len(board)
        n = len(board[0])
        w = len(word)
        vis = set()
        def dfs(ind, l, r):
            if ind >= w:
                return True
            if l >= m or l < 0 or r >= n or r < 0 or (l, r) in vis:
                return False
            if board[l][r] == word[ind]:
                vis.add((l,r))
                res = dfs(ind+1, l-1, r) or dfs(ind+1, l+1, r) or dfs(ind+1, l, r-1) or dfs(ind+1, l, r+1)
                if not res:
                    vis.remove((l,r))
                return res
            else:
                return False
        for i in range(m):
            for j in range(n):
                if board[i][j] == word[0]:
                    vis.clear()
                    if dfs(0, i, j):
                        return True

        return False
        
            
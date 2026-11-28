class Solution:
    def generateParenthesis(self, n: int) -> List[str]:
        curr = []
        res = []
        def dfs(l , r):
            if l == 0:
                res.append(''.join(curr) + ')' * r)
                return
            curr.append('(')
            dfs(l-1, r)
            curr.pop()
            if r > l:
                curr.append(')')
                dfs(l, r-1)
                curr.pop()
            return
        dfs(n, n)
        return res

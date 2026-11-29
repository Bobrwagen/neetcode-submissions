class Solution:
    def letterCombinations(self, digits: str) -> List[str]:
        #init dict
        if not digits:
            return []
        res = []
        digitToChar = {
            "2": "abc",
            "3": "def",
            "4": "ghi",
            "5": "jkl",
            "6": "mno",
            "7": "qprs",
            "8": "tuv",
            "9": "wxyz",
        }
        n = len(digits)
        curr = []
        def dfs(ind):
            if ind >= n:
                res.append(''.join(curr))
                return
            for c in digitToChar[digits[ind]]:
                curr.append(c)
                dfs(ind+1)
                curr.pop()
        
        dfs(0)
        return res

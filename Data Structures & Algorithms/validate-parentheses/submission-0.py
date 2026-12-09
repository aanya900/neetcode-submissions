class Solution:
    def isValid(self, s: str) -> bool:
        stack=[]
        m={')':'(','}':'{',']':'['}

        for ch in s:
            if ch in m.values():
                stack.append(ch)
            elif ch in m.keys():
                if not stack or stack[-1]!=m[ch]:
                    return False
                stack.pop()
            else:
                return False
        return not stack
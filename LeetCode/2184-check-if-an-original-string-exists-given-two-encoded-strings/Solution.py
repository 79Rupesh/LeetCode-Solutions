from functools import lru_cache

class Solution:
    def possiblyEquals(self, s1: str, s2: str) -> bool:
        n, m = len(s1), len(s2)

        @lru_cache(None)
        def dfs(i: int, j: int, diff: int) -> bool:
            # Base case: dono strings khatam ho gayi hain
            if i == n and j == m:
                return diff == 0

            # Case 1: Dono barabar hain (diff == 0) aur dono letters hain
            if diff == 0:
                if i < n and j < m and s1[i].isalpha() and s2[j].isalpha():
                    return s1[i] == s2[j] and dfs(i + 1, j + 1, 0)

            # Case 2: s1 aage hai ya barabar hai -> s2 ko aage badhao
            if diff >= 0 and j < m:
                if s2[j].isdigit():
                    val = 0
                    for k in range(j, m):
                        if not s2[k].isdigit():
                            break
                        val = val * 10 + int(s2[k])
                        if dfs(i, k + 1, diff - val):
                            return True
                    return False
                elif diff > 0:
                    # s2[j] ek letter hai, use consume karke diff kam karo
                    return dfs(i, j + 1, diff - 1)

            # Case 3: s2 aage hai (ya s1 ke paas digit hai jab diff == 0) -> s1 ko aage badhao
            if diff <= 0 and i < n:
                if s1[i].isdigit():
                    val = 0
                    for k in range(i, n):
                        if not s1[k].isdigit():
                            break
                        val = val * 10 + int(s1[k])
                        if dfs(k + 1, j, diff + val):
                            return True
                    return False
                elif diff < 0:
                    # s1[i] ek letter hai, use consume karke diff badhao
                    return dfs(i + 1, j, diff + 1)

            return False

        return dfs(0, 0, 0)

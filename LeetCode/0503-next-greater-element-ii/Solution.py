from typing import List

class Solution:
    def nextGreaterElements(self, nums: List[int]) -> List[int]:
        n = len(nums)
        res = [-1] * n
        stack = []  # Monotonic decreasing stack storing indices
        
        for i in range(2 * n):
            curr = nums[i % n]
            
            # Resolve all indices whose value is strictly smaller than curr
            while stack and curr > nums[stack[-1]]:
                res[stack.pop()] = curr
                
            # Only push indices during the first pass
            if i < n:
                stack.append(i)
                
        return res

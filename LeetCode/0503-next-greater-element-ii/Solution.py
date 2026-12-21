from typing import List
class Solution:
    def nextGreaterElements(self, nums: List[int]) -> List[int]:
        n = len(nums)
        res = [-1] * n
        stack = []      
        for i in range(2 * n):
            curr = nums[i % n]            
            while stack and curr > nums[stack[-1]]:
                res[stack.pop()] = curr                
            if i < n:
                stack.append(i)
                
        return res

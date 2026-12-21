from typing import List

class Solution:
    def nextGreaterElement(self, nums1: List[int], nums2: List[int]) -> List[int]:
        stack = []          # Monotonic decreasing stack
        next_greater = {}   # Maps element -> its next greater element in nums2
        
        for num in nums2:
            # While current num is greater than stack top, it's the next greater element
            while stack and num > stack[-1]:
                next_greater[stack.pop()] = num
            stack.append(num)
            
        # Build the result for nums1 using the map (default to -1 if not found)
        return [next_greater.get(num, -1) for num in nums1]

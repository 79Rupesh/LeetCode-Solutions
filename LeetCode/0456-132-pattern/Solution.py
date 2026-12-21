from typing import List

class Solution:
    def find132pattern(self, nums: List[int]) -> bool:
        stack = []          # Monotonic decreasing stack storing candidates for '3'
        second = float('-inf')  # Best (largest) candidate for '2'
        
        # Traverse from right to left
        for num in reversed(nums):
            # If we find a '1' strictly smaller than our best '2', pattern exists!
            if num < second:
                return True
            
            # While current num can act as '3' for smaller elements on the right ('2')
            while stack and num > stack[-1]:
                second = stack.pop()
                
            # Push current num as a potential '3'
            stack.append(num)
            
        return False

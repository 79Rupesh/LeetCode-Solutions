import java.util.*;

class Solution {
    public int largestRectangleArea(int[] heights) {

        Deque<Integer> stack = new ArrayDeque<>();
        int n = heights.length;
        int maxArea = 0;

        for (int i = 0; i <= n; i++) {

            int current = (i == n) ? 0 : heights[i];

            while (!stack.isEmpty() &&
                   heights[stack.peek()] > current) {

                int height = heights[stack.pop()];

                int width = stack.isEmpty()
                            ? i : i - stack.peek() - 1;

                maxArea = Math.max(maxArea, height * width);
            }

            if (i < n) {
                stack.push(i);
            }
        }

        return maxArea;
    }
}
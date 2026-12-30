import java.util.Arrays;

class Solution {
    public int[] asteroidCollision(int[] asteroids) {
        int[] stack = new int[asteroids.length];
        int top = -1;

        for (int ast : asteroids) {
            boolean alive = true;

            // Collision only when stack top moves right (+) and incoming moves left (-)
            while (alive && top >= 0 && ast < 0 && stack[top] > 0) {
                int diff = stack[top] + ast;
                if (diff < 0) {
                    // Incoming asteroid destroys top of stack
                    top--;
                } else if (diff == 0) {
                    // Both asteroids destroy each other
                    top--;
                    alive = false;
                } else {
                    // Top of stack destroys incoming asteroid
                    alive = false;
                }
            }

            if (alive) {
                stack[++top] = ast;
            }
        }

        return Arrays.copyOf(stack, top + 1);
    }
}

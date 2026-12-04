import java.util.*;

class Solution {

    List<List<Integer>> result;
    List<Integer> current;

    public List<List<Integer>> subsetsWithDup(int[] nums) {

        result = new ArrayList<>();
        current = new ArrayList<>();

        // Step 1: Sort the array
        Arrays.sort(nums);

        // Step 2: Generate subsets
        backtrack(nums, 0);

        return result;
    }

    void backtrack(int[] nums, int start) {

        // Step 3: Save the current subset
        result.add(new ArrayList<>(current));

        for (int i = start; i < nums.length; i++) {

            // Skip duplicate elements at the same level
            if (i > start && nums[i] == nums[i - 1]) {
                continue;
            }

            // Choose the element
            current.add(nums[i]);

            // Explore next elements
            backtrack(nums, i + 1);

            // Backtrack
            current.remove(current.size() - 1);
        }
    }
}

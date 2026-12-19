class Solution {
    public List<List<Integer>> subsets(int[] nums) {
        List<List<Integer>> result = new ArrayList<>();
        List<Integer> current = new ArrayList<>();

        backtrack(0, nums, current, result);

        return result;
    }

    private void backtrack(int i, int[] nums,
                           List<Integer> current,
                           List<List<Integer>> result) {

        // Base case: processed every element
        if (i == nums.length) {
            result.add(new ArrayList<>(current));
            return;
        }

        // Choice 1: Exclude nums[i]
        backtrack(i + 1, nums, current, result);

        // Choice 2: Include nums[i]
        current.add(nums[i]);
        backtrack(i + 1, nums, current, result);

        // Backtrack: undo the inclusion
        current.remove(current.size() - 1);
    }
}


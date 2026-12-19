class Solution {
    public List<List<Integer>> combinationSum2(int[] nums, int target) {
        List<List<Integer>> res = new ArrayList<>();
        Arrays.sort(nums);
        backtrack(0, nums, target, new ArrayList<>(), res);
        return res;
    }

    private void backtrack(
        int i, int[] nums, int target, List<Integer> current, List<List<Integer>> result) {
        if (target == 0) {
            //System.out.println(current);
            result.add(new ArrayList<>(current));
            return;
        }

        if (target < 0 || i == nums.length) {
            return;
        }

        // Choice 1: Exclude nums[i].
        // Skip all equal values to avoid duplicate combinations.
        int next = i + 1;
        while (next < nums.length && nums[next] == nums[i]) {
            next++;
        }
        backtrack(next, nums, target, current, result);

        // Choice 2: Include nums[i]
        current.add(nums[i]);
        backtrack(i + 1, nums, target - nums[i], current, result);
        current.remove(current.size() - 1);
    }
}
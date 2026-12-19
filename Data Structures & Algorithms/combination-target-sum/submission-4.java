class Solution {
    public List<List<Integer>> combinationSum(int[] nums, int target) {
        List<List<Integer>> res = new ArrayList<>();
        Arrays.sort(nums);
        backtrack(0, nums, target, new ArrayList<>(), res);
        return res;
    }

    private void backtrack(
            int start, int[] nums, int target,
            List<Integer> current,
            List<List<Integer>> result) {

        if (target == 0) {
            result.add(new ArrayList<>(current));
            return;
        }

        for (int i = start; i < nums.length; i++) {
            if (nums[i] > target) break;

            current.add(nums[i]);
            backtrack(i, nums, target - nums[i], current, result);
            current.remove(current.size() - 1);
        }
    }
}
class Solution {

    public List<List<Integer>> combinationSum(int[] nums, int target) {
        List<List<Integer>> res = new ArrayList<>();
        HashMap<String, Boolean> h = new HashMap<>();
        backtrack(0, nums, target, new ArrayList<>(), res, h);
        return res;
    }

    private void backtrack(int i, int[] nums, int target, List<Integer> current, List<List<Integer>> result, HashMap<String, Boolean> h) {
        // Base case: if target is negative
        if (target<=0) {
            if(target==0) {
                String str = current.stream()
                    .map(String::valueOf)
                    .collect(Collectors.joining());
                if(!h.containsKey(str)) {
                    h.put(str, true);
                    result.add(new ArrayList<>(current));
                }
            }
            return;
        }
        if (i==nums.length) {
            return;
        }
        // Choice 1: Exclude nums[i]
        backtrack(i+1, nums, target, current, result, h);
        // Choice 2: Include nums[i]
        current.add(nums[i]);
        // Same element can be picked again
        backtrack(i, nums, target-nums[i], current, result, h);
        // Same element cannot be picked again
        backtrack(i+1, nums, target-nums[i], current, result, h);
        // Undo inclusion
        current.remove(current.size()-1);
    }

}

class Solution {
    public List<List<Integer>> threeSum(int[] nums) {
        List<List<Integer>> output = new ArrayList<>();
        Arrays.sort(nums);
        for (int i=0; i<nums.length; i++) {
            if (i > 0 && nums[i] == nums[i-1]) continue;
            int a = nums[i];
            twoSum(nums, -1*a, i, output);
        }
        return output;
    }

    public void twoSum(int[] numbers, int target, int ignoreIndex, List<List<Integer>> output) {
        int i=ignoreIndex+1, j=numbers.length-1;
        while(i<j) {
            if (numbers[i]+numbers[j] == target) {
                output.add(new ArrayList<>(Arrays.asList(numbers[ignoreIndex], numbers[i], numbers[j])));
                while (i < j && numbers[i] == numbers[i+1]) i++;
                while (i < j && numbers[j] == numbers[j-1]) j--;
                i++;
            } else if (numbers[i]+numbers[j] < target) {
                i++;
            } else if (numbers[i]+numbers[j] > target) {
                j--;
            }
        }
    }
}
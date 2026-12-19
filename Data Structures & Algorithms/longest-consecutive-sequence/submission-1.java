class Solution {
    public int longestConsecutive(int[] nums) {
        HashSet<Integer> set = new HashSet<>();
        int longestConsecutive = 0, len = 0, ele = 0;

        for(int i=0; i<nums.length; i++) {
            set.add(nums[i]);
        }

        for(int i=0; i<nums.length; i++) {
            ele = nums[i];
            // Identify start of sequence
            if (!set.contains(ele-1)) {
                len=1;
                while (set.contains(++ele)) {
                    len++;
                }
                if (longestConsecutive < len) {
                    longestConsecutive = len;
                }
            }
        }

        return longestConsecutive;
    }
}

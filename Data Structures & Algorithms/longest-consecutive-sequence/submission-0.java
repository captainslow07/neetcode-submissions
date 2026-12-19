class Solution {
    public int longestConsecutive(int[] nums) {
        HashSet<Integer> set = new HashSet<>();
        int longestConsecutive = 0, len = 0, ele = 0;

        for(int i=0; i<nums.length; i++) {
            len = 1;
            ele = nums[i];
            set.add(ele);
            while(set.contains(--ele)) {
                len++;
            }
            ele = nums[i];
            while (set.contains(++ele)) {
                len++;
            }
            if (len > longestConsecutive) {
                longestConsecutive = len;
            }
        }
        return longestConsecutive;
    }
}

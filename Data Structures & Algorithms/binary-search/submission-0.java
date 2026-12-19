class Solution {
    public int search(int[] nums, int target) {
        return searchRecurse(nums, target, 0, nums.length-1);
    }

    public int searchRecurse(int[] nums, int target, int left, int right) {
        int mid=(left+right)/2;
        if (left>right) {
            return -1;
        }
        if (nums[mid]==target) {
            return mid;
        } else if (nums[mid]>target) {
            return searchRecurse(nums, target, left, mid-1);
        } else {
            return searchRecurse(nums, target, mid+1, right);
        }
    }
}

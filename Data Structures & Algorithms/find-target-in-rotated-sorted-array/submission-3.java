class Solution {
    public int search(int[] nums, int target) {

        if (nums.length == 1) {
            return nums[0]==target?0:-1;
        }
        int pivot = findPivot(nums);
        if (target >= nums[pivot] && target <= nums[nums.length - 1]) {
            return searchEleHelper(nums, target, pivot, nums.length - 1);
        } else {
            return searchEleHelper(nums, target, 0, pivot - 1);
        }
    }

    private int searchEleHelper(int[] nums, int target, int left, int right) {
        while (left <= right) {
            int mid = left + (right - left) / 2;

            if (nums[mid] == target) return mid;
            if (nums[mid] < target) left = mid + 1;
            else right = mid - 1;
        }
        return -1;
    }

    private int findPivot(int[] nums) {
        if (nums.length == 1 || nums[0] < nums[nums.length - 1]) {
            return 0;
        }
        return findPivotHelper(nums, 0, nums.length - 1);
    }

    private int findPivotHelper(int[] nums, int left, int right) {
        if (left == right) {
            return left;
        }

        int mid = left + (right - left) / 2;

        if (nums[mid] > nums[right]) {
            // Minimum is in the right half.
            return findPivotHelper(nums, mid + 1, right);
        } else {
            // Minimum is in the left half (including mid).
            return findPivotHelper(nums, left, mid);
        }
    }
}

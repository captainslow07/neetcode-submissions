class Solution {
    public int search(int[] nums, int target) {

        if (nums.length == 1) {
            return nums[0]==target?0:-1;
        }
        int pivot = findPivot(nums);
        int leftLookup = searchEleHelper(nums, target, 0, pivot-1);
        int rightLookup = searchEleHelper(nums, target, pivot, nums.length-1);
        if (leftLookup!=-1) {
            return leftLookup;
        } else if (rightLookup!=-1) {
            return rightLookup;
        }
        return -1;
    }

    private int searchEleHelper(int[] nums, int target, int left, int right) {
        int mid=left+((right-left)/2);
        if (nums[mid]==target){
            return mid;
        }
        if (left>=right) {
            return -1;
        }
        if(nums[mid]>target) {
            // Search left
            return searchEleHelper(nums, target, left, mid-1);
        } else {
            // Search right
            return searchEleHelper(nums, target, mid+1, right);
        }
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

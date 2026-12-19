class Solution {
    public boolean searchMatrix(int[][] matrix, int target) {
        int[] flat=Arrays.stream(matrix).flatMapToInt(Arrays::stream).toArray();
        return searchRecurse(flat, target, 0, flat.length-1)==-1?false:true;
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
